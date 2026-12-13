package com.example.data

import com.example.model.QuizQuestion

object SeedQuestionsPart2 {
    val questions: List<QuizQuestion> = listOf(
        // G. FIQH (5)
        QuizQuestion(
            id = "q_fiqh_1", categoryId = "fiqh", level = "beginner", recommendedLessonId = "les_fiqh_1",
            questionEn = "How many core acts of Wudu are explicitly mentioned in Surah Al-Ma'idah 5:6?",
            questionAr = "كم عدد فرائض الوضوء المنصوص عليها في آية المائدة (٥:٦)؟",
            questionSo = "Imisa fal oo waajib ku ah waysada ayaa si cad ugu jira Suuradda Al-Maa'idah 5:6?",
            optionsEn = listOf("Four acts", "Two acts", "Seven acts", "Ten acts"),
            optionsAr = listOf("أربعة فرائض", "فرضان", "سبعة فرائض", "عشرة فرائض"),
            optionsSo = listOf("Afar fal", "Laba fal", "Toddoba fal", "Toban fal"),
            correctIndices = listOf(0L),
            explanationEn = "Surah 5:6 mentions washing the face, washing arms to elbows, wiping the head, and washing feet to ankles; scholars also discuss Niyyah and sequence respectfully across madhhabs.",
            explanationAr = "نصت آية المائدة على غسل الوجه واليدين إلى المرفقين ومسح الرأس وغسل الرجلين إلى الكعبين، وتناولت المذاهب النية والترتيب بأدلة معتبرة.",
            explanationSo = "Aayadda 5:6 waxay xustay dhaqidda wejiga, gacmaha ilaa xusulka, masaxidda madaxa iyo cagaha ilaa anqowga; madaahibtuna si cilmi ah ayay uga hadlaan niyadda iyo tartiibka.",
            sourceReference = "Surah Al-Ma'idah 5:6",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_fiqh_2", categoryId = "fiqh", level = "beginner", recommendedLessonId = "les_fiqh_1",
            questionEn = "What is the lawful alternative when water is unavailable or cannot be used for purification?",
            questionAr = "ما البديل المشروع للطهارة عند فقد الماء أو العجز عن استعماله؟",
            questionSo = "Waa maxay beddelka sharciga ah marka biyo la waayo ama aan la isticmaali karin?",
            optionsEn = listOf("Skipping prayer", "Tayammum (dry ablution with clean earth)", "Wiping clothes", "Waiting three days"),
            optionsAr = listOf("ترك الصلاة", "التيمم بالصعيد الطيب", "مسح الثياب", "الانتظار ثلاثة أيام"),
            optionsSo = listOf("Ka tagista salaadda", "Tayammum (ciid nadiif ah)", "Masaxidda dharka", "Sugidda saddex maalmood"),
            correctIndices = listOf(1L),
            explanationEn = "Allah prescribed Tayammum with clean earth as an ease and mercy when water is absent or harmful to health.",
            explanationAr = "شرع الله التيمم بالصعيد الطيب تيسيراً ورحمة عند عدم الماء أو العجز عن استعماله.",
            explanationSo = "Alle wuxuu jideeyay Tayammumka ciid daahir ah si uu u fududeeyo marka biyo la waayo ama dhib jiro.",
            sourceReference = "Surah Al-Ma'idah 5:6; Sahih al-Bukhari 335",
            authenticityGrade = "Quran & Sahih"
        ),
        QuizQuestion(
            id = "q_fiqh_3", categoryId = "fiqh", level = "intermediate", recommendedLessonId = "les_fiqh_2",
            questionEn = "What is the default Islamic legal principle for worldly contracts and commercial transactions?",
            questionAr = "ما الأصل الشرعي في المعاملات والعقود المالية؟",
            questionSo = "Maxaa asal u ah heshiisyada iyo ganacsiga adduunyada ee Fiqhiga Islaamka?",
            optionsEn = listOf(
                "Permissibility unless prohibited by clear evidence",
                "Prohibition unless explicitly commanded",
                "Only barter is permitted",
                "Contracts need no mutual consent"
            ),
            optionsAr = listOf(
                "الإباحة ما لم يرد دليل على التحريم",
                "التحريم حتى يرد نص بالإباحة",
                "المقايضة فقط هي الجائزة",
                "لا يشترط التراضي في العقود"
            ),
            optionsSo = listOf(
                "Bannaanida ilaa daliil xaaraantimeynaya yimaado",
                "Xaaraannimo ilaa la amro",
                "Ganacsi is-dhaafsi kaliya ayaa bannaan",
                "Raalli ahaansho looma baahna"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Unlike acts of worship (which require textual prescription), commercial transactions are permissible by default unless involving Riba, fraud, or prohibited harm.",
            explanationAr = "الأصل في العبادات التوقيف، أما الأصل في المعاملات والعقود فالإباحة ما لم تشتمل على محرم كالربا والغرر والغش.",
            explanationSo = "Si ka duwan cibaadada, asalka ganacsiga waa bannaanida ilaa uu ka koobmo ribo, khiyaamo ama xaaraan cad.",
            sourceReference = "Al-Qawa'id al-Fiqhiyyah; Surah Al-Baqarah 2:275",
            authenticityGrade = "Established Fiqh Maxim"
        ),
        QuizQuestion(
            id = "q_fiqh_4", categoryId = "fiqh", level = "intermediate", recommendedLessonId = "les_fiqh_1",
            questionEn = "How do the four recognized Sunni schools view reciting Al-Fatihah behind the Imam in audible prayers?",
            questionAr = "ما موقف المذاهب الأربعة من قراءة الفاتحة خلف الإمام في الصلاة الجهرية؟",
            questionSo = "Sidee ayay afarta madhabood ee Sunnadu u arkaan akhrinta Faatixada ee imaamka gadaashiisa salaadda codka leh?",
            optionsEn = listOf(
                "Only one school exists in Islam",
                "Scholars differ respectfully: Shafi'i requires it for the follower, while Hanafi & Maliki/Hanbali views rely on the Imam's recitation in audible prayers",
                "Al-Fatihah is never read in prayer",
                "It invalidates Wudu"
            ),
            optionsAr = listOf(
                "لا يوجد إلا قول واحد في المسألة",
                "هناك خلاف فقهي معتبر: أوجبها الشافعية على المأموم، بينما يرى الحنفية وقول المالكية والحنابلة كفاية قراءة الإمام في الجهرية",
                "لا تقرأ الفاتحة في الصلاة",
                "تبطل الوضوء"
            ),
            optionsSo = listOf(
                "Hal aragti keliya ayaa jirta",
                "Khilaaf cilmi ah oo xushmad leh ayaa jira: Shaaficiyadu way waajibisaa, halka Xanafiyadu iyo aragtiyo kale ay ku filnaato akhriska imaamka ee salaadda codka leh",
                "Faatixada lama akhriyo salaadda",
                "Waysada ayay jebisaa"
            ),
            correctIndices = listOf(1L),
            explanationEn = "Recognized Sunni schools differ respectfully based on reconciling Hadith texts (Sahih al-Bukhari 756 vs Surah 7:204 & Sahih Muslim 404).",
            explanationAr = "مسألة خلافية فقهية مشهورة بين المذاهب المعتبرة، ولكل مذهب أدلته من الكتاب والسنة ويحترم المسلم هذا التنوع الفقهي.",
            explanationSo = "Arrintani waa khilaaf fiqhi ah oo la aqoonsan yahay oo u dhexeeya madaahibta, mid kastana wuxuu leeyahay daliilkiisa.",
            sourceReference = "Al-Mughni (Ibn Qudamah); Al-Majmu' (Al-Nawawi)",
            authenticityGrade = "Recognized Scholarly Difference"
        ),
        QuizQuestion(
            id = "q_fiqh_5", categoryId = "fiqh", level = "advanced", recommendedLessonId = "les_fiqh_2",
            questionEn = "Which of the following is explicitly forbidden in Islamic commercial law?",
            questionAr = "أي مما يلي محرم بنص قطعي في المعاملات الإسلامية؟",
            questionSo = "Kuwee ayaa si cad uga reeban ganacsiga Islaamka?",
            optionsEn = listOf("Riba (Usury / Interest)", "Mudarabah partnership", "Murabahah disclosure sale", "Qard Hasan (interest-free loan)"),
            optionsAr = listOf("الربا", "المضاربة", "بيع المرابحة", "القرض الحسن"),
            optionsSo = listOf("Ribada", "Shirkadda Mudaaraba", "Iibka Muraabaxa", "Qardul Xasan (deyn bilaa dulsaar ah)"),
            correctIndices = listOf(0L),
            explanationEn = "Riba is explicitly prohibited in Surah Al-Baqarah 2:275-279, whereas Mudarabah, honest Murabahah, and interest-free loans (Qard Hasan) are lawful.",
            explanationAr = "حرّم القرآن الكريم الربا تحريماً قاطعاً، بينما أباح المضاربة والمرابحة الصادقة والقرض الحسن.",
            explanationSo = "Ribadu waa xaaraan cad (Al-Baqarah 2:275), halka Mudaaraba, Muraabaxa daacad ah iyo Qardul Xasan ay bannaan yihiin.",
            sourceReference = "Surah Al-Baqarah 2:275-279; Sahih Muslim 1598",
            authenticityGrade = "Quran & Sahih"
        ),

        // H. SEERAH & ISLAMIC HISTORY (5)
        QuizQuestion(
            id = "q_seerah_1", categoryId = "seerah", level = "beginner", recommendedLessonId = "les_seerah_1",
            questionEn = "To which land did the Prophet ﷺ send the first group of persecuted Muslims for refuge?",
            questionAr = "إلى أي أرض أذن النبي ﷺ بأول هجرة للمسلمين طلباً للأمان؟",
            questionSo = "Dhulkee ayuu Nabigu ﷺ u diray kooxdii ugu horreysay ee Muslimiinta ah inay u hijroodaan?",
            optionsEn = listOf("Abyssinia (Al-Habashah)", "Persia", "Andalusia", "Yemen"),
            optionsAr = listOf("أرض الحبشة", "بلاد فارس", "الأندلس", "اليمن"),
            optionsSo = listOf("Xabasha (Al-Xabashah)", "Faaris", "Andalus", "Yemen"),
            correctIndices = listOf(0L),
            explanationEn = "He directed them to Abyssinia, describing its ruler Al-Najashi (Negus) as a just king under whom no one is wronged.",
            explanationAr = "هاجر المسلمون الأوائل إلى الحبشة حيث الملك العادل النجاشي الذي لا يُظلم عنده أحد.",
            explanationSo = "Muslimiintii hore waxay u hijroodeen Xabasha oo uu ka talinayay Boqor Najaashi oo caddaalad lahaa.",
            sourceReference = "Ibn Hisham; Musnad Ahmad 1740",
            authenticityGrade = "Established Seerah History"
        ),
        QuizQuestion(
            id = "q_seerah_2", categoryId = "seerah", level = "beginner", recommendedLessonId = "les_seerah_2",
            questionEn = "Who was the first Caliph after Prophet Muhammad ﷺ?",
            questionAr = "من هو أول الخلفاء الراشدين بعد النبي محمد ﷺ؟",
            questionSo = "Yaa ahaa Khaliifkii ugu horreeyay Nabi Muxamed ﷺ kadib?",
            optionsEn = listOf("Umar ibn al-Khattab", "Abu Bakr al-Siddiq", "Uthman ibn Affan", "Ali ibn Abi Talib"),
            optionsAr = listOf("عمر بن الخطاب", "أبو بكر الصديق", "عثمان بن عفان", "علي بن أبي طالب"),
            optionsSo = listOf("Cumar bin Al-Khattaab", "Abu Bakar Al-Siddiiq", "Cusmaan bin Caffaan", "Cali bin Abii Daalib"),
            correctIndices = listOf(1L),
            explanationEn = "Abu Bakr al-Siddiq (RA) was unanimously pledged allegiance at Saqifah Bani Sa'idah in 11 AH.",
            explanationAr = "بويع أبو بكر الصديق رضي الله عنه بالخلافة في سقيفة بني ساعدة سنة ١١ هـ.",
            explanationSo = "Abu Bakar Al-Siddiiq (RC) ayaa loo doortay Khaliifkii koowaad sanadkii 11 H.",
            sourceReference = "Sahih al-Bukhari 3668",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_seerah_3", categoryId = "seerah", level = "intermediate", recommendedLessonId = "les_seerah_2",
            questionEn = "Which Caliph standardized and distributed official copies of the Quranic Mushaf across provinces?",
            questionAr = "من الخليفة الذي جمع الناس على مصحف إمام واحد ووزع نسخه على الأمصار؟",
            questionSo = "Khaliifkee mideeyay nuqullada Musxafka Quraanka una diray gobollada Islaamka?",
            optionsEn = listOf("Abu Bakr (RA)", "Umar (RA)", "Uthman ibn Affan (RA)", "Mu'awiyah (RA)"),
            optionsAr = listOf("أبو بكر رضي الله عنه", "عمر رضي الله عنه", "عثمان بن عفان رضي الله عنه", "معاوية رضي الله عنه"),
            optionsSo = listOf("Abu Bakar (RC)", "Cumar (RC)", "Cusmaan bin Caffaan (RC)", "Mucaawiye (RC)"),
            correctIndices = listOf(2L),
            explanationEn = "Upon Hudhayfah ibn al-Yaman's counsel, Uthman (RA) formed a committee led by Zayd ibn Thabit (RA) to copy and unify the Mushaf.",
            explanationAr = "استجاب عثمان بن عفان رضي الله عنه لمشورة حذيفة، فكلف زيد بن ثابت ولجنته بنسخ المصاحف وتوحيدها.",
            explanationSo = "Cusmaan bin Caffaan (RC) ayaa u xilsaaray Zayd bin Thaabit iyo guddi kale inay mideeyaan nuqullada Quraanka.",
            sourceReference = "Sahih al-Bukhari 4987",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_seerah_4", categoryId = "seerah", level = "intermediate", recommendedLessonId = "les_seerah_2",
            questionEn = "Which pivotal event did Umar ibn al-Khattab (RA) choose as the starting point of the Hijri calendar?",
            questionAr = "ما الحدث الذي جعله عمر بن الخطاب رضي الله عنه بدايةً للتقويم الهجري؟",
            questionSo = "Dhacdo tee ayuu Cumar bin Al-Khattaab (RC) u doortay bilowga taariikhda Hijriga?",
            optionsEn = listOf("Battle of Badr", "The Hijrah to Madinah", "Opening of Makkah", "First Revelation"),
            optionsAr = listOf("غزوة بدر", "الهجرة إلى المدينة", "فتح مكة", "نزول الوحي"),
            optionsSo = listOf("Dagaalkii Badr", "Hijradii Madiina", "Furashadii Makka", "Soo degiddii waxyiga"),
            correctIndices = listOf(1L),
            explanationEn = "Umar (RA) consulted the Companions and chose the Hijrah because it separated truth from falsehood and established the Islamic community.",
            explanationAr = "اختار عمر رضي الله عنه بمشورة الصحابة الهجرة النبوية بداية للتقويم لأنها فرّقت بين الحق والباطل.",
            explanationSo = "Cumar (RC) wuxuu la tashaday saxaabada wuxuuna doortay Hijrada oo kala saartay xaqa iyo baadilka.",
            sourceReference = "Sahih al-Bukhari 3934; Al-Bidayah wal-Nihayah",
            authenticityGrade = "Sahih Historical Report"
        ),
        QuizQuestion(
            id = "q_seerah_5", categoryId = "seerah", level = "advanced", recommendedLessonId = "les_seerah_1",
            questionEn = "Which Surah did Ja'far ibn Abi Talib (RA) recite before King Al-Najashi in Abyssinia?",
            questionAr = "ما السورة التي قرأها جعفر بن أبي طالب رضي الله عنه أمام النجاشي في الحبشة؟",
            questionSo = "Suuraddee ayuu Jacfar bin Abii Daalib (RC) ku akhriyay Boqor Najaashi hortiisa?",
            optionsEn = listOf("Surah Yusuf", "Surah Maryam", "Surah Taha", "Surah Yasin"),
            optionsAr = listOf("سورة يوسف", "سورة مريم", "سورة طه", "سورة يس"),
            optionsSo = listOf("Suuradda Yuusuf", "Suuradda Maryam", "Suuradda Daa-Haa", "Suuradda Yaasiin"),
            correctIndices = listOf(1L),
            explanationEn = "Ja'far (RA) recited the opening of Surah Maryam, moving King Al-Najashi and his bishops to tears upon hearing the Quranic honor of Isa and Maryam (AS).",
            explanationAr = "قرأ جعفر بن أبي طالب صدر سورة مريم فبكى النجاشي وأساقفته ورفض تسليم المسلمين.",
            explanationSo = "Jacfar (RC) wuxuu akhriyay bilowga Suuradda Maryam, Boqor Najaashina wuu la ilmeeyay.",
            sourceReference = "Musnad Ahmad 1740 (Hasan)",
            authenticityGrade = "Hasan Seerah Report"
        ),

        // I. SAHABAH (5)
        QuizQuestion(
            id = "q_sahabah_1", categoryId = "sahabah", level = "beginner", recommendedLessonId = "les_sahabah_1",
            questionEn = "Which Companion was given the title 'Al-Faruq' (Distinguisher between truth and falsehood)?",
            questionAr = "من الصحابي الذي لُقب بالفاروق؟",
            questionSo = "Saxaabigee lagu naaneysay 'Al-Faaruuq'?",
            optionsEn = listOf("Abu Bakr (RA)", "Umar ibn al-Khattab (RA)", "Khalid ibn al-Walid (RA)", "Sa'd ibn Abi Waqqas (RA)"),
            optionsAr = listOf("أبو بكر الصديق", "عمر بن الخطاب", "خالد بن الوليد", "سعد بن أبي وقاص"),
            optionsSo = listOf("Abu Bakar (RC)", "Cumar bin Al-Khattaab (RC)", "Khaalid bin Al-Waliid (RC)", "Sacad bin Abii Waqaas (RC)"),
            correctIndices = listOf(1L),
            explanationEn = "Umar ibn al-Khattab (RA) became known as Al-Faruq because his acceptance of Islam strengthened open worship and distinguished truth from falsehood.",
            explanationAr = "عمر بن الخطاب رضي الله عنه لُقب بالفاروق لأن الله فرّق به بين الحق والباطل وأعزّ به الإسلام.",
            explanationSo = "Cumar bin Al-Khattaab (RC) waxaa loo bixiyay Al-Faaruuq maadaama Islaamkiisu xoojiyay xaqa.",
            sourceReference = "Tabaqat Ibn Sa'd; Sahih al-Bukhari 3684",
            authenticityGrade = "Established Historical Report"
        ),
        QuizQuestion(
            id = "q_sahabah_2", categoryId = "sahabah", level = "beginner", recommendedLessonId = "les_sahabah_1",
            questionEn = "Who was the first Muezzin (caller to prayer) appointed by Prophet Muhammad ﷺ?",
            questionAr = "من أول مؤذن في الإسلام اختاره النبي ﷺ؟",
            questionSo = "Yaa ahaa mu'addinkii ugu horreeyay ee Islaamka ee Nabigu ﷺ doortay?",
            optionsEn = listOf("Salman al-Farisi (RA)", "Bilal ibn Rabah (RA)", "Ammar ibn Yasir (RA)", "Abdullah ibn Mas'ud (RA)"),
            optionsAr = listOf("سلمان الفارسي", "بلال بن رباح", "عمار بن ياسر", "عبد الله بن مسعود"),
            optionsSo = listOf("Salmaan Al-Faarisi (RC)", "Bilaal bin Rabaax (RC)", "Cammaar bin Yaasir (RC)", "Cabdullaahi bin Mascuud (RC)"),
            correctIndices = listOf(1L),
            explanationEn = "Bilal ibn Rabah (RA), freed by Abu Bakr (RA), was chosen by the Prophet ﷺ for his resonant voice and steadfast faith.",
            explanationAr = "بلال بن رباح رضي الله عنه هو أول مؤذن في الإسلام ومؤذن رسول الله ﷺ.",
            explanationSo = "Bilaal bin Rabaax (RC) wuxuu ahaa mu'addinkii ugu horreeyay ee Nabiga ﷺ.",
            sourceReference = "Sahih al-Bukhari 604; Sunan Abi Dawud 499",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_sahabah_3", categoryId = "sahabah", level = "intermediate", recommendedLessonId = "les_sahabah_2",
            questionEn = "Which of these Companions are among the Ten Promised Paradise (Al-Asharah al-Mubashsharah)? (Select all that apply)",
            questionAr = "أي من الصحابة الكرام من العشرة المبشرين بالجنة؟ (يمكن اختيار أكثر من إجابة)",
            questionSo = "Saxaabadee ka mid ah Tobanka Jannada loogu bishaareeyay? (Waxaad dooran kartaa in ka badan hal)",
            optionsEn = listOf("Abd al-Rahman ibn Awf (RA)", "Abu Ubaydah ibn al-Jarrah (RA)", "Sa'd ibn Abi Waqqas (RA)", "Abu Hurayrah (RA)"),
            optionsAr = listOf("عبد الرحمن بن عوف", "أبو عبيدة بن الجراح", "سعد بن أبي وقاص", "أبو هريرة"),
            optionsSo = listOf("Cabdiraxmaan bin Cawf (RC)", "Abuu Cubeydah bin Al-Jarraax (RC)", "Sacad bin Abii Waqaas (RC)", "Abuu Hurayrah (RC)"),
            correctIndices = listOf(0L, 1L, 2L),
            multiSelect = true,
            explanationEn = "Abd al-Rahman ibn Awf, Abu Ubaydah ibn al-Jarrah, and Sa'd ibn Abi Waqqas (RA) are among the Ten named in Jami' al-Tirmidhi 3747; Abu Hurayrah (RA) is a later noble Companion and top Hadith narrator.",
            explanationAr = "عبد الرحمن بن عوف وأبو عبيدة وسعد بن أبي وقاص من العشرة المبشرين بالجنة، وأبو هريرة من أكابر رواة الحديث لكنه ليس من العشرة المذكورين في الحديث.",
            explanationSo = "Cabdiraxmaan bin Cawf, Abuu Cubeydah iyo Sacad bin Abii Waqaas waxay ka mid yihiin Tobanka (Tirmidi 3747); Abuu Hurayrah (RC) wuxuu ahaa saxaabiga ugu werinta badan Xadiiska.",
            sourceReference = "Jami' al-Tirmidhi 3747; Sunan Abi Dawud 4649",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_sahabah_4", categoryId = "sahabah", level = "intermediate", recommendedLessonId = "les_sahabah_2",
            questionEn = "Which Mother of the Believers narrated over 2,200 Hadiths and taught many senior Companions?",
            questionAr = "من أم المؤمنين التي روت أكثر من ٢٢٠٠ حديث وكانت مرجعاً لكبار الصحابة في الفقه؟",
            questionSo = "Hooyadee Mu'miniinta ka mid ah ayaa werisay in ka badan 2,200 Xadiis oo culimadu ka baran jirtay?",
            optionsEn = listOf("A'ishah bint Abi Bakr (RA)", "Zaynab bint Jahsh (RA)", "Sawdah bint Zam'ah (RA)", "Juwayriyyah bint al-Harith (RA)"),
            optionsAr = listOf("عائشة بنت أبي بكر رضي الله عنها", "زينب بنت جحش", "سودة بنت زمعة", "جويرية بنت الحارث"),
            optionsSo = listOf("Caa'isha bint Abii Bakar (RC)", "Zaynab bint Jaxsh (RC)", "Sawdah bint Zamcah (RC)", "Juwayriyah bint Al-Xaarith (RC)"),
            correctIndices = listOf(0L),
            explanationEn = "A'ishah (RA) narrated 2,210 Hadiths in classical compilations and was consulted on intricate legal and prophetic matters.",
            explanationAr = "عائشة الصديقة بنت الصديق رضي الله عنها من المكثرين في رواية الحديث ومن كبار فقهاء الصحابة.",
            explanationSo = "Caa'isha (RC) waxay werisay 2,210 Xadiis waxayna ahayd mid ka mid ah culimada ugu waaweyn saxaabada.",
            sourceReference = "Musnad Baqi ibn Makhlad; Siyar A'lam al-Nubala",
            authenticityGrade = "Established Historical Fact"
        ),
        QuizQuestion(
            id = "q_sahabah_5", categoryId = "sahabah", level = "advanced", recommendedLessonId = "les_sahabah_2",
            questionEn = "Who was titled 'Amin hadhihi al-Ummah' (The Trustworthy One of this Ummah) by Prophet Muhammad ﷺ?",
            questionAr = "من الصحابي الذي لقبه النبي ﷺ بـ (أمين هذه الأمة)؟",
            questionSo = "Saxaabigee ayuu Nabigu ﷺ ugu yeeray 'Aaminka Ummaddan'?",
            optionsEn = listOf("Mu'adh ibn Jabal (RA)", "Abu Ubaydah ibn al-Jarrah (RA)", "Hudhayfah ibn al-Yaman (RA)", "Talhah ibn Ubaydillah (RA)"),
            optionsAr = listOf("معاذ بن جبل", "أبو عبيدة بن الجراح", "حذيفة بن اليمان", "طلحة بن عبيد الله"),
            optionsSo = listOf("Mucaad bin Jabal (RC)", "Abuu Cubeydah bin Al-Jarraax (RC)", "Xudayfah bin Al-Yamaan (RC)", "Dalxah bin Cubeydillaah (RC)"),
            correctIndices = listOf(1L),
            explanationEn = "In Sahih al-Bukhari 4380, the Prophet ﷺ said: 'Every nation has a trustworthy guardian, and the trustworthy guardian of this Ummah is Abu Ubaydah ibn al-Jarrah.'",
            explanationAr = "في صحيح البخاري (٤٣٨٠) قال ﷺ: (إن لكل أمة أميناً، وإن أميننا أيتها الأمة أبو عبيدة بن الجراح).",
            explanationSo = "Saxiixul Bukhaari (4380), Nabigu ﷺ wuxuu yiri: Ummad kasta waxay leedahay aamin, aaminkeenuna waa Abuu Cubeydah bin Al-Jarraax.",
            sourceReference = "Sahih al-Bukhari 4380 / Sahih Muslim 2419",
            authenticityGrade = "Muttafaqun Alayh (Agreed Upon)"
        ),

        // J. ISLAMIC MANNERS & DAILY LIFE (5)
        QuizQuestion(
            id = "q_manners_1", categoryId = "manners", level = "beginner", recommendedLessonId = "les_manners_1",
            questionEn = "According to Surah Al-Isra 17:23, what is the minimum word of disrespect forbidden toward parents?",
            questionAr = "ما أقل كلمة تذمّر نهى الله عن قولها للوالدين في سورة الإسراء (١٧:٢٣)؟",
            questionSo = "Eraygee ugu yar ee xushmad darro ah ayay Suuradda Al-Israa 17:23 ka reebtay in waalidka lagu yiraahdo?",
            optionsEn = listOf("Uff (a sigh of annoyance)", "Goodbye", "Wait", "Why"),
            optionsAr = listOf("كلمة (أُفٍّ)", "وداعاً", "انتظر", "لماذا"),
            optionsSo = listOf("Ereyga 'Uf'", "Nabadgelyo", "Sug", "Maxaa yeelay"),
            correctIndices = listOf(0L),
            explanationEn = "Allah says: 'Do not say to them [so much as] Uff, and do not repel them, but speak to them a noble word.'",
            explanationAr = "قال الله تعالى: (فَلَا تَقُل لَّهُمَا أُفٍّ وَلَا تَنْهَرْهُمَا وَقُل لَّهُمَا قَوْلًا كَرِيمًا).",
            explanationSo = "Alle wuxuu yiri: Ha ku oran labadooda 'Uf', hana canaanan, waxaadna kula hadashaa hadal sharaf leh.",
            sourceReference = "Surah Al-Isra 17:23",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_manners_2", categoryId = "manners", level = "beginner", recommendedLessonId = "les_manners_1",
            questionEn = "In Sahih al-Bukhari 6018, honoring one's neighbor is linked directly to:",
            questionAr = "في صحيح البخاري (٦٠١٨) ربط النبي ﷺ إكرام الجار بـ:",
            questionSo = "Saxiixul Bukhaari (6018) wuxuu xushmaynta deriska ku xiray:",
            optionsEn = listOf(
                "Belief in Allah and the Last Day",
                "Being wealthy",
                "Living in the same city only",
                "Sharing the same profession"
            ),
            optionsAr = listOf(
                "الإيمان بالله واليوم الآخر",
                "الغنى والمال",
                "السكن في مدينة واحدة فقط",
                "العمل في مهنة واحدة"
            ),
            optionsSo = listOf(
                "Rumaynta Alle iyo Maalinta Aakhiro",
                "Hanti badnaanta",
                "Ku noolaanshaha hal magaalo",
                "Isku shaqo ahaanshaha"
            ),
            correctIndices = listOf(0L),
            explanationEn = "The Prophet ﷺ said: 'Whoever believes in Allah and the Last Day, let him honor his neighbor.'",
            explanationAr = "قال ﷺ: (مَنْ كَانَ يُؤْمِنُ بِاللَّهِ وَالْيَوْمِ الآخِرِ فَلْيُكْرِمْ جَارَهُ).",
            explanationSo = "Nabigu ﷺ wuxuu yiri: Qofkii rumeysan Alle iyo Maalinta Aakhiro ha sharfo deriskiisa.",
            sourceReference = "Sahih al-Bukhari 6018 / Sahih Muslim 47",
            authenticityGrade = "Muttafaqun Alayh (Agreed Upon)"
        ),
        QuizQuestion(
            id = "q_manners_3", categoryId = "manners", level = "intermediate", recommendedLessonId = "les_manners_2",
            questionEn = "Which prophetic supplication is called 'Sayyid al-Istighfar' (Master Supplication for Forgiveness)?",
            questionAr = "ما الذكر المعروف بـ (سيد الاستغفار) في صحيح البخاري؟",
            questionSo = "Ducadee loo yaqaannaa 'Sayidul Istighfaar' (Boqorka Dembi-dhaaf Weydiisashada)?",
            optionsEn = listOf(
                "Allahumma Anta Rabbi la ilaha illa Anta, khalaqtani wa ana 'abduka…",
                "Subhanallahi wa bihamdihi",
                "Bismillah tawakkaltu 'alallah",
                "Rabbana la tuzigh qulubana"
            ),
            optionsAr = listOf(
                "اللهم أنت ربي لا إله إلا أنت، خلقتني وأنا عبدك…",
                "سبحان الله وبحمده",
                "بسم الله توكلت على الله",
                "ربنا لا تزغ قلوبنا"
            ),
            optionsSo = listOf(
                "Allaahumma Anta Rabbii laa ilaaha illaa Anta, khalaqtanii wa ana cabduka…",
                "Subxaanallaahi wa bixamdihii",
                "Bismillaahi tawakkaltu calallaah",
                "Rabbanaa laa tuzigh quluubanaa"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Reciting Sayyid al-Istighfar with certainty in the morning and evening carries immense promise of Allah's forgiveness (Bukhari 6306).",
            explanationAr = "سيد الاستغفار في البخاري (٦٣٠٦) يبدأ بـ (اللهم أنت ربي لا إله إلا أنت، خلقتني وأنا عبدك) ويُقال صباحاً ومساءً بيقين.",
            explanationSo = "Ducada Sayidul Istighfaar ee Bukhaari (6306) waxaa la akhriyaa subaxda iyo galabta iyadoo qalbiga laga rumeysan yahay.",
            sourceReference = "Sahih al-Bukhari 6306",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_manners_4", categoryId = "manners", level = "intermediate", recommendedLessonId = "les_manners_1",
            questionEn = "What will weigh heaviest on the believer's scale on the Day of Judgment according to authentic Hadith?",
            questionAr = "ما أثقل شيء يُوضع في ميزان المؤمن يوم القيامة كما صح عن النبي ﷺ؟",
            questionSo = "Maxaa ugu culus miisaanka mu'minka Maalinta Qiyaame sida ku cad Xadiiska sugan?",
            optionsEn = listOf("Good character (Husn al-Khuluq)", "Worldly wealth", "Fame", "Lineage"),
            optionsAr = listOf("حسن الخلق", "كثرة المال", "الشهرة", "النسب"),
            optionsSo = listOf("Dhaqan wanaagsan (Xusnul Khuluq)", "Hanti badan", "Caan ahaansho", "Abtirsiin"),
            correctIndices = listOf(0L),
            explanationEn = "The Prophet ﷺ stated: 'Nothing is heavier on the Scale of the believer on the Day of Resurrection than good character.'",
            explanationAr = "قال ﷺ: (ما من شيء أثقل في ميزان المؤمن يوم القيامة من حُسن الخُلق).",
            explanationSo = "Nabigu ﷺ wuxuu yiri: Ma jiro wax ka culus miisaanka mu'minka maalinta Qiyaamaha dhaqan wanaagga.",
            sourceReference = "Jami' al-Tirmidhi 2002; Sunan Abi Dawud 4799 (Sahih)",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_manners_5", categoryId = "manners", level = "advanced", recommendedLessonId = "les_manners_2",
            questionEn = "What Sunnah did Prophet Muhammad ﷺ teach if someone forgets to say 'Bismillah' before starting a meal?",
            questionAr = "ما السنة لمن نسي التسمية في أول طعامه ثم تذكر في أثنائه؟",
            questionSo = "Muxuu Nabigu ﷺ baray qofka hilmaama Bismillaah bilowga cuntada oo xasuusta dhexda?",
            optionsEn = listOf(
                "Say 'Bismillahi awwalahu wa akhirahu'",
                "Stop eating immediately",
                "Repeat Wudu",
                "Wait until the next meal"
            ),
            optionsAr = listOf(
                "يقول: بسم الله أوله وآخره",
                "يتوقف عن الأكل فوراً",
                "يعيد الوضوء",
                "ينتظر الوجبة التالية"
            ),
            optionsSo = listOf(
                "Inuu yiraahdo: Bismillaahi awwalahu wa aakhirahu",
                "Inuu joojiyo cunista isla markiiba",
                "Inuu waysaysto mar kale",
                "Inuu sugo cuntada xigta"
            ),
            correctIndices = listOf(0L),
            explanationEn = "He taught saying: 'Bismillahi awwalahu wa akhirahu' (In the Name of Allah at its beginning and its end).",
            explanationAr = "علّم النبي ﷺ من نسي أن يقول: (بسم الله أوله وآخره).",
            explanationSo = "Nabigu ﷺ wuxuu baray qofkii hilmaama inuu yiraahdo: Bismillaahi awwalahu wa aakhirahu.",
            sourceReference = "Sunan Abi Dawud 3767; Jami' al-Tirmidhi 1858 (Sahih)",
            authenticityGrade = "Sahih (Authentic)"
        ),

        // K. OTHER ISLAMIC TOPICS (5)
        QuizQuestion(
            id = "q_topics_1", categoryId = "topics", level = "beginner", recommendedLessonId = "les_topics_1",
            questionEn = "What is the first month of the Islamic Hijri calendar?",
            questionAr = "ما هو الشهر الأول في التقويم الهجري؟",
            questionSo = "Waa tee bisha koowaad ee taariikhda Hijriga?",
            optionsEn = listOf("Ramadan", "Muharram", "Safar", "Dhul-Hijjah"),
            optionsAr = listOf("رمضان", "المحرم", "صفر", "ذو الحجة"),
            optionsSo = listOf("Ramadaan", "Muxarram", "Safar", "Dul-Xijjah"),
            correctIndices = listOf(1L),
            explanationEn = "Muharram is the first month of the 12-month Hijri lunar calendar, and Dhul-Hijjah is the twelfth.",
            explanationAr = "المحرم هو أول شهور السنة الهجرية الاثني عشر، وآخرها ذو الحجة.",
            explanationSo = "Muxarram waa bisha 1-aad ee sanadka Hijriga, Dul-Xijjahna waa bisha 12-aad.",
            sourceReference = "Surah Al-Tawbah 9:36; Sahih al-Bukhari 3197",
            authenticityGrade = "Quran & Sahih"
        ),
        QuizQuestion(
            id = "q_topics_2", categoryId = "topics", level = "beginner", recommendedLessonId = "les_topics_1",
            questionEn = "During which nights is Laylat al-Qadr especially sought according to Sahih al-Bukhari?",
            questionAr = "في أي ليالٍ تُتحرى ليلة القدر وفق الحديث الصحيح؟",
            questionSo = "Habeennadee si gaar ah looga raadiyaa Laylatul Qadri sida ku cad Saxiixul Bukhaari?",
            optionsEn = listOf(
                "First ten nights of Muharram",
                "Odd nights of the last ten nights of Ramadan",
                "Middle of Shawwal",
                "First night of Rajab"
            ),
            optionsAr = listOf(
                "العشر الأول من المحرم",
                "الليالي الوترية من العشر الأواخر من رمضان",
                "منتصف شوال",
                "أول ليلة من رجب"
            ),
            optionsSo = listOf(
                "Tobanka hore ee Muxarram",
                "Habeennada tirada kinsi ah ee tobanka dambe ee Ramadaan",
                "Bartamaha Shawaal",
                "Habeenka koowaad ee Rajab"
            ),
            correctIndices = listOf(1L),
            explanationEn = "The Prophet ﷺ instructed: 'Seek Laylat al-Qadr in the odd nights of the last ten nights of Ramadan.'",
            explanationAr = "قال ﷺ: (تَحَرَّوْا لَيْلَةَ الْقَدْرِ فِي الْوِتْرِ مِنَ الْعَشْرِ الأَوَاخِرِ مِنْ رَمَضَانَ).",
            explanationSo = "Nabigu ﷺ wuxuu yiri: Ka raadiya Laylatul Qadri habeennada kinsi ah ee tobanka dambe ee Ramadaan.",
            sourceReference = "Sahih al-Bukhari 2017",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_topics_3", categoryId = "topics", level = "intermediate", recommendedLessonId = "les_topics_1",
            questionEn = "Which Surah is recommended to recite on Friday (Jumu'ah) according to recognized Hadith?",
            questionAr = "ما السورة المستحب قراءتها يوم الجمعة كما ورد في السنة؟",
            questionSo = "Suuraddee ayay Sunnadu ku dhiirrigelisay in la akhriyo maalinta Jimcaha?",
            optionsEn = listOf("Surah Al-Kahf", "Surah Al-Fil", "Surah Al-Masad", "Surah Quraish"),
            optionsAr = listOf("سورة الكهف", "سورة الفيل", "سورة المسد", "سورة قريش"),
            optionsSo = listOf("Suuradda Al-Kahf", "Suuradda Al-Fiil", "Suuradda Al-Masad", "Suuradda Quraysh"),
            correctIndices = listOf(0L),
            explanationEn = "Reciting Surah Al-Kahf on Friday illuminates the believer with light between the two Fridays (al-Hakim / al-Bayhaqi; graded Sahih by al-Albani).",
            explanationAr = "ورد الترغيب في قراءة سورة الكهف يوم الجمعة في مستدرك الحاكم والبيهقي (وصححه جمع من المحدثين موقوفاً ومرفوعاً).",
            explanationSo = "Akhrinta Suuradda Al-Kahf maalinta Jimcaha waa sunno sugan oo nuur u noqota mu'minka.",
            sourceReference = "Al-Mustadrak (al-Hakim 3392) / Sunan al-Kubra (al-Bayhaqi 5996)",
            authenticityGrade = "Sahih by Scholarly Grading"
        ),
        QuizQuestion(
            id = "q_topics_4", categoryId = "topics", level = "intermediate", recommendedLessonId = "les_topics_1",
            questionEn = "What are the two annual Eids prescribed in Islam?",
            questionAr = "ما العيدان السنويان المشروعان في الإسلام؟",
            questionSo = "Labadee Ciidood oo sannadle ah ayaa ku jira diinta Islaamka?",
            optionsEn = listOf(
                "Eid al-Fitr and Eid al-Adha",
                "Eid al-Isra and Eid al-Muharram",
                "Ashura and Rajab",
                "Eid al-Qadr and Jumu'ah"
            ),
            optionsAr = listOf(
                "عيد الفطر وعيد الأضحى",
                "عيد الإسراء وعيد المحرم",
                "عاشوراء ورجب",
                "عيد القدر والجمعة"
            ),
            optionsSo = listOf(
                "Ciidul Fitr iyo Ciidul Adxaa",
                "Ciidul Israa iyo Muxarram",
                "Caashuuraa iyo Rajab",
                "Ciidul Qadri iyo Jimco"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Prophet Muhammad ﷺ informed the people of Madinah that Allah replaced their two days of celebration with two better days: Eid al-Adha and Eid al-Fitr.",
            explanationAr = "أخبر النبي ﷺ أهل المدينة أن الله أبدلهم بعيديهم خيرًا منهما: يوم الأضحى ويوم الفطر.",
            explanationSo = "Nabigu ﷺ wuxuu sheegay in Alle ku beddelay laba maalmood oo ka kheyr badan: Ciidul Adxaa iyo Ciidul Fitr.",
            sourceReference = "Sunan Abi Dawud 1134; Sunan al-Nasa'i 1556 (Sahih)",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_topics_5", categoryId = "topics", level = "advanced", recommendedLessonId = "les_topics_2",
            questionEn = "Who knows the exact date and hour of the Day of Judgment?",
            questionAr = "من الذي يعلم الموعد الدقيق لقيام الساعة؟",
            questionSo = "Yaa og waqtiga iyo saacadda rasmiga ah ee Qiyaamaha?",
            optionsEn = listOf(
                "Allah alone",
                "Angel Jibril",
                "Prophet Muhammad ﷺ",
                "Astronomers"
            ),
            optionsAr = listOf(
                "الله وحده لا شريك له",
                "جبريل عليه السلام",
                "النبي محمد ﷺ",
                "علماء الفلك"
            ),
            optionsSo = listOf(
                "Alle keliya",
                "Malag Jibriil",
                "Nabi Muxamed ﷺ",
                "Cilmiga xiddigiska"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Both the Quran (31:34, 7:187) and Sahih Muslim 8 clarify that knowledge of the exact Hour belongs exclusively to Allah—neither angels nor prophets were given its date.",
            explanationAr = "استأثر الله وحده بعلم وقت الساعة: (إِنَّ اللَّهَ عِندَهُ عِلْمُ السَّاعَةِ)، وفي حديث جبريل: (ما المسؤول عنها بأعلم من السائل).",
            explanationSo = "Quraanka (31:34) iyo Xadiiska Jibriil waxay caddeeyeen in waqtiga Qiyaamaha Alle keliya og yahay.",
            sourceReference = "Surah Luqman 31:34; Sahih Muslim 8",
            authenticityGrade = "Quran & Sahih"
        )
    )
}
