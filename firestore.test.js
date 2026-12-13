const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_123";
const BOB_UID = "bob_456";
const ADMIN_UID = "admin_789";
const ADMIN_EMAIL = "suhaybredson3@gmail.com";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

function pastTime(offsetMs = 2000) {
  return new Date(Date.now() - offsetMs);
}

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated users cannot read or write any collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  await assertFails(unauthDb.collection("categories").where("published", "==", true).get());
  await assertFails(unauthDb.collection("questions").where("published", "==", true).get());
  await assertFails(unauthDb.collection("users").doc(ALICE_UID).get());
});

test("User profile isolation and strict schema validation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = pastTime();

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).set({
      userId: ALICE_UID,
      displayName: "Amina Hassan",
      preferredLanguage: "so",
      darkMode: "system",
      totalQuizzesCompleted: 0,
      totalCorrectAnswers: 0,
      totalQuestionsAnswered: 0,
      currentStreak: 0,
      createdAt: now,
      updatedAt: now,
    })
  );

  // Partial update succeeds
  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).update({
      preferredLanguage: "ar",
      updatedAt: pastTime(500),
    })
  );

  // Cross-user read & write rejected
  await assertFails(bobDb.collection("users").doc(ALICE_UID).get());
  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).update({
      displayName: "Hijacked",
      updatedAt: pastTime(500),
    })
  );

  // Ghost field / @DocumentId field rejected
  await assertFails(
    aliceDb.collection("users").doc(ALICE_UID).set({
      id: ALICE_UID,
      userId: ALICE_UID,
      displayName: "Amina",
      preferredLanguage: "en",
      darkMode: "light",
      totalQuizzesCompleted: 0,
      totalCorrectAnswers: 0,
      totalQuestionsAnswered: 0,
      currentStreak: 0,
      createdAt: now,
      updatedAt: now,
    })
  );
});

test("User subcollections (quizResults, bookmarks, lessonProgress) enforce owner isolation", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const now = pastTime();

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizResults").doc("res_1").set({
      userId: ALICE_UID,
      mode: "quick",
      categoryId: "quran",
      level: "beginner",
      totalQuestions: 10,
      correctCount: 9,
      incorrectCount: 1,
      percentage: 90,
      timeUsedSeconds: 185,
      language: "en",
      createdAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("quizResults").get()
  );

  await assertFails(
    bobDb.collection("users").doc(ALICE_UID).collection("quizResults").get()
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("lessonProgress").doc("les_1").set({
      userId: ALICE_UID,
      lessonId: "les_1",
      categoryId: "quran",
      completed: false,
      downloadedOffline: true,
      updatedAt: now,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("lessonProgress").doc("les_1").update({
      completed: true,
      downloadedOffline: true,
      updatedAt: pastTime(500),
    })
  );
});

test("Official Islamic questions cannot be modified by ordinary users, only verified admin", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID, {
    email: "ordinary@example.com",
    email_verified: true,
  }).firestore();
  const spoofedAdminDb = testEnv.authenticatedContext("spoof_uid", {
    email: ADMIN_EMAIL,
    email_verified: false,
  }).firestore();
  const verifiedAdminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();
  const now = pastTime();

  const questionPayload = {
    categoryId: "prophet",
    level: "beginner",
    recommendedLessonId: "les_prophet_birth",
    questionEn: "When was Prophet Muhammad (peace be upon him) born?",
    questionAr: "متى ولد النبي محمد ﷺ؟",
    questionSo: "Goorma ayuu dhashay Nabi Muxamed ﷺ?",
    optionsEn: ["The Year of the Elephant", "600 CE", "700 CE", "700 AH"],
    optionsAr: ["عام الفيل", "600 م", "700 م", "700 هـ"],
    optionsSo: ["Sanadkii Maroodiga", "600 CE", "700 CE", "700 AH"],
    correctIndices: [0],
    multiSelect: false,
    explanationEn: "Well-known reports place his birth in the Year of the Elephant.",
    explanationAr: "المشهور أنه ﷺ ولد في عام الفيل.",
    explanationSo: "Waxaa caan ah inuu dhashay Sanadkii Maroodiga.",
    sourceReference: "Al-Sirah al-Nabawiyyah (Ibn Hisham)",
    authenticityGrade: "Established Historical Report",
    dailyFeatured: true,
    published: true,
    verifiedBy: "Islamic Editorial Board",
    createdAt: now,
    updatedAt: now,
  };

  // Ordinary user and unverified email spoof must fail
  await assertFails(aliceDb.collection("questions").doc("q_1").set(questionPayload));
  await assertFails(spoofedAdminDb.collection("questions").doc("q_1").set(questionPayload));

  // Verified admin succeeds
  await assertSucceeds(verifiedAdminDb.collection("questions").doc("q_1").set(questionPayload));

  // Ordinary user can list published questions, cannot list unfiltered, cannot update
  await assertSucceeds(aliceDb.collection("questions").where("published", "==", true).get());
  await assertFails(aliceDb.collection("questions").get());
  await assertFails(
    aliceDb.collection("questions").doc("q_1").update({
      correctIndices: [1],
      updatedAt: pastTime(500),
    })
  );
});

test("Content reports can be submitted by users and reviewed only by admin", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const adminDb = testEnv.authenticatedContext(ADMIN_UID, {
    email: ADMIN_EMAIL,
    email_verified: true,
  }).firestore();
  const now = pastTime();

  await assertSucceeds(
    aliceDb.collection("contentReports").doc("rep_1").set({
      reporterId: ALICE_UID,
      reporterName: "Amina",
      targetType: "question",
      targetId: "q_1",
      targetTitle: "Birth of the Prophet",
      reason: "Please clarify exact scholarly note on date.",
      status: "pending",
      createdAt: now,
      updatedAt: now,
    })
  );

  // Reporter can query own reports; cannot approve/resolve own report
  await assertSucceeds(
    aliceDb.collection("contentReports").where("reporterId", "==", ALICE_UID).get()
  );
  await assertFails(
    aliceDb.collection("contentReports").doc("rep_1").update({
      status: "resolved",
      updatedAt: pastTime(500),
    })
  );
  await assertFails(bobDb.collection("contentReports").doc("rep_1").get());

  // Admin can resolve report with reviewerNote
  await assertSucceeds(
    adminDb.collection("contentReports").doc("rep_1").update({
      status: "resolved",
      reviewerNote: "Updated explanation with scholarly note.",
      updatedAt: pastTime(500),
    })
  );
});
