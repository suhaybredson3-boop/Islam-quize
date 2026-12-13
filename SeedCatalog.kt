package com.example.data

import com.example.model.IslamicCategory
import com.example.model.IslamicLesson

object SeedCatalog {
    val categories: List<IslamicCategory> = listOf(
        IslamicCategory(
            id = "quran", code = "A", orderIndex = 1L,
            titleEn = "The Holy Quran",
            titleAr = "القرآن الكريم",
            titleSo = "Quraanka Kariimka ah",
            descriptionEn = "114 Surahs, Makki & Madani revelation, Juz structure, stories, memorization & Tafsir sciences.",
            descriptionAr = "السور الـ١١٤، المكي والمدني، الوحي، القصص القرآني، الأجزاء وعلوم القرآن.",
            descriptionSo = "114 Suuradood, Makki & Madani, waxyiga, sheekooyinka, juzka iyo cilmiga Quraanka."
        ),
        IslamicCategory(
            id = "prophet", code = "B", orderIndex = 2L,
            titleEn = "Prophet Muhammad ﷺ",
            titleAr = "النبي محمد ﷺ",
            titleSo = "Nabi Muxamed ﷺ",
            descriptionEn = "Birth, family, revelation, Hijrah, character, companions, major events & final days.",
            descriptionAr = "المولد والنشأة، آل البيت، البعثة، الهجرة، الغزوات، الشمائل والأيام الأخيرة.",
            descriptionSo = "Dhalashada, qoyska, nabinimada, hijrada, dhaqanka wanaagsan iyo maalmaha dambe."
        ),
        IslamicCategory(
            id = "prophets", code = "C", orderIndex = 3L,
            titleEn = "The Prophets",
            titleAr = "الأنبياء والرسل",
            titleSo = "Nabiyada & Rasuullada",
            descriptionEn = "The 25 Prophets named in the Quran, their nations, miracles, and timeless lessons.",
            descriptionAr = "الأنبياء المذكورون في القرآن، قصصهم، معجزاتهم، أقوامهم والدروس المستفادة.",
            descriptionSo = "25-ka Nabi ee Quraanka lagu xusay, qisooyinkooda, mucjisooyinka iyo casharrada."
        ),
        IslamicCategory(
            id = "pillars", code = "D", orderIndex = 4L,
            titleEn = "Five Pillars of Islam",
            titleAr = "أركان الإسلام الخمسة",
            titleSo = "Shanta Tiir ee Islaamka",
            descriptionEn = "Shahada, Salah, Zakah, Sawm, and Hajj as established in the Sunnah.",
            descriptionAr = "الشهادتان، الصلاة، الزكاة، الصوم، وحج البيت لمن استطاع إليه سبيلاً.",
            descriptionSo = "Shahaadada, Salaadda, Zakada, Soonka iyo Xajka sida ku cad Sunnada."
        ),
        IslamicCategory(
            id = "aqeedah", code = "E", orderIndex = 5L,
            titleEn = "Iman & Aqeedah",
            titleAr = "الإيمان والعقيدة",
            titleSo = "Iimaanka & Caqiidada",
            descriptionEn = "The Six Pillars of Faith: Allah, Angels, Books, Messengers, Last Day, and Qadr.",
            descriptionAr = "أركان الإيمان الستة: الإيمان بالله وملائكته وكتبه ورسله واليوم الآخر والقدر.",
            descriptionSo = "Lixda Tiir ee Iimaanka: Alle, Malaa'igta, Kutubta, Rasuullada, Aakhiro iyo Qadarka."
        ),
        IslamicCategory(
            id = "hadith", code = "F", orderIndex = 6L,
            titleEn = "Hadith Sciences",
            titleAr = "علوم الحديث",
            titleSo = "Cilmiga Xadiiska",
            descriptionEn = "Sahih al-Bukhari, Sahih Muslim, major collections, Isnad, Matn, and grading.",
            descriptionAr = "صحيح البخاري ومسلم، كتب السنن، مصطلح الحديث، التصحيح والتضعيف.",
            descriptionSo = "Saxiixul Bukhaari, Saxiix Muslim, kutubta xadiiska iyo kala saarista darajooyinka."
        ),
        IslamicCategory(
            id = "fiqh", code = "G", orderIndex = 7L,
            titleEn = "Fiqh & Worship",
            titleAr = "الفقه والعبادات",
            titleSo = "Fiqhiga & Cibaadada",
            descriptionEn = "Purification, Wudu, Ghusl, Salah, Fasting, Zakah, Hajj, Halal/Haram & family.",
            descriptionAr = "الطهارة، الوضوء، الغسل، الصلاة، الصيام، الزكاة، الحج، المعاملات والأسرة.",
            descriptionSo = "Daahirnimada, Waysada, Qubayska, Salaadda, Soonka, Xalaasha & Xaaraanta."
        ),
        IslamicCategory(
            id = "seerah", code = "H", orderIndex = 8L,
            titleEn = "Seerah & History",
            titleAr = "السيرة والتاريخ الإسلامي",
            titleSo = "Siirada & Taariikhda",
            descriptionEn = "Early Muslims, Hijrah, Khulafa al-Rashidun, and Islamic civilizations.",
            descriptionAr = "الهجرة، الصحابة الأوائل، الخلفاء الراشدون والحضارة الإسلامية.",
            descriptionSo = "Hijrada, Muslimiintii hore, Khulafada Raashidiinta iyo ilbaxnimada Islaamka."
        ),
        IslamicCategory(
            id = "sahabah", code = "I", orderIndex = 9L,
            titleEn = "The Sahabah",
            titleAr = "الصحابة الكرام",
            titleSo = "Saxaabada",
            descriptionEn = "Abu Bakr, Umar, Uthman, Ali, the Ten Promised Paradise & noble Companions.",
            descriptionAr = "أبو بكر، عمر، عثمان، علي، العشرة المبشرون بالجنة وسائر الصحابة رضي الله عنهم.",
            descriptionSo = "Abu Bakar, Cumar, Cusmaan, Cali, Tobanka Jannada loogu bishaareeyay iyo saxaabada."
        ),
        IslamicCategory(
            id = "manners", code = "J", orderIndex = 10L,
            titleEn = "Islamic Manners",
            titleAr = "الآداب والأخلاق",
            titleSo = "Akhlaaqda & Adkaarta",
            descriptionEn = "Morning & evening Adhkar, Duas, honesty, parents, neighbors & daily etiquette.",
            descriptionAr = "أذكار الصباح والمساء، الأدعية، الصدق، بر الوالدين، حقوق الجار والآداب.",
            descriptionSo = "Adkaarta subaxda & galabta, ducooyinka, runta, baarrinimada waalidka & deriska."
        ),
        IslamicCategory(
            id = "topics", code = "K", orderIndex = 11L,
            titleEn = "Other Islamic Topics",
            titleAr = "موضوعات إسلامية متنوعة",
            titleSo = "Mawduucyo Kale oo Islaami ah",
            descriptionEn = "Ramadan, Laylat al-Qadr, Jumu'ah, Eid, Hijri calendar, Jannah & Signs of the Hour.",
            descriptionAr = "رمضان، ليلة القدر، الجمعة، العيد، التقويم الهجري، الجنة والنار وأشراط الساعة.",
            descriptionSo = "Ramadaan, Laylatul Qadri, Jimcaha, Ciidda, taariikhda Hijriga iyo Aakhiro."
        )
    )

    val lessons: List<IslamicLesson> = listOf(
        IslamicLesson(
            id = "les_quran_1", categoryId = "quran", level = "beginner", orderIndex = 1L,
            titleEn = "Structure of the Holy Quran: 114 Surahs & 30 Juz",
            titleAr = "بنية القرآن الكريم: ١١٤ سورة و٣٠ جزءاً",
            titleSo = "Qaab-dhismeedka Quraanka: 114 Suuradood & 30 Juz",
            summaryEn = "Overview of the Surahs, Makki vs Madani classification, and Juz divisions for recitation.",
            summaryAr = "نظرة عامة على سور القرآن وتصنيفها المكي والمدني وتقسيم الأجزاء لتيسير التلاوة.",
            summarySo = "Guudmar ku saabsan suuradaha, kala saarista Makki iyo Madani, iyo qaybsiga 30-ka juz.",
            bodyEn = "The Holy Quran consists of 114 Surahs (chapters) divided into 30 Juz (parts) to facilitate monthly recitation. Scholars classify Surahs by period of revelation: Makki Surahs were revealed before the Hijrah to Madinah and emphasize Tawhid, the Hereafter, and stories of past nations; Madani Surahs were revealed after the Hijrah and elaborate on community law, family ethics, and social duties. The longest Surah is Al-Baqarah (286 verses) and the shortest is Al-Kawthar (3 verses).",
            bodyAr = "يتألف القرآن الكريم من ١١٤ سورة مقسمة إلى ٣٠ جزءاً لتيسير الختم الشهري. يصنف العلماء السور بحسب زمن النزول: فالسور المكية نزلت قبل الهجرة وتركز على التوحيد واليوم الآخر وقصص الأنبياء، بينما نزلت السور المدنية بعد الهجرة وتفصل الأحكام الشرعية وبناء المجتمع. أطول سورة هي البقرة (٢٨٦ آية) وأقصرها الكوثر (٣ آيات).",
            bodySo = "Quraanka Kariimka ahi wuxuu ka kooban yahay 114 Suuradood oo loo qaybiyay 30 Juz si ay u fududaato akhrinta bishii mar. Culimadu waxay suuradaha u qaybiyaan Makki (kuwa soo degay Hijrada ka hor ee xoogga saara Tawxiidka iyo Aakhiro) iyo Madani (kuwa soo degay Hijrada kadib ee faahfaahiya axkaamta iyo bulshada). Suuradda ugu dheer waa Al-Baqarah (286 aayadood), tan ugu gaabanna waa Al-Kawthar (3 aayadood).",
            quranReference = "Surah Al-Hijr 15:9",
            quranArabic = "إِنَّا نَحْنُ نَزَّلْنَا الذِّكْرَ وَإِنَّا لَهُ لَحَافِظُونَ",
            hadithReference = "Sahih al-Bukhari 5027",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "خَيْرُكُمْ مَنْ تَعَلَّمَ الْقُرْآنَ وَعَلَّمَهُ",
            keyFactsEn = listOf(
                "114 Surahs organized into 30 Juz.",
                "Makki vs Madani classification depends on whether revelation occurred before or after Hijrah.",
                "Preserved in both oral memorization and written Mushaf from the prophetic era."
            ),
            keyFactsAr = listOf(
                "يتكون القرآن من ١١٤ سورة و٣٠ جزءاً.",
                "الضابط الراجح للمكي والمدني هو ما نزل قبل الهجرة وما نزل بعدها.",
                "حُفظ القرآن في الصدور والسطور منذ العهد النبوي."
            ),
            keyFactsSo = listOf(
                "114 Suuradood iyo 30 Juz.",
                "Kala saarista Makki iyo Madani waxay ku xiran tahay ka hor ama ka dib Hijrada.",
                "Waxaa lagu xafiday laabta iyo qoraalka tan iyo waagii Nabiga ﷺ."
            )
        ),
        IslamicLesson(
            id = "les_quran_2", categoryId = "quran", level = "intermediate", orderIndex = 2L,
            titleEn = "Revelation of the Quran & Sciences of Tafsir",
            titleAr = "نزول القرآن وعلوم التفسير",
            titleSo = "Soo Degidda Quraanka & Cilmiga Tafsiirka",
            summaryEn = "How the first verses were revealed in Cave Hira and the trusted methodology of Quranic interpretation.",
            summaryAr = "بداية الوحي في غار حراء ومناهج التفسير المعتبرة عند العلماء.",
            summarySo = "Bilowgii waxyiga ee Godka Xiraa iyo hababka saxda ah ee tafsiirka Quraanka.",
            bodyEn = "The Quran began descending through Angel Jibril (peace be upon him) to Prophet Muhammad ﷺ in Cave Hira with the opening verses of Surah Al-Alaq ('Read in the name of your Lord who created'). Over roughly 23 years, verses addressed real questions, nurtured faith, and established guidance. Authentic Tafsir prioritizes explaining the Quran by the Quran itself, then by authentic Sunnah, then by the understanding of the Companions and classical Arabic linguistics.",
            bodyAr = "بدأ نزول القرآن بواسطة جبريل عليه السلام على النبي محمد ﷺ في غار حراء بأوائل سورة العلق (اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ)، وتواصل نزوله منجماً قرابة ٢٣ عاماً. يقوم التفسير الصحيح على تفسير القرآن بالقرآن، ثم بالسنة الصحيحة، ثم بأقوال الصحابة واللغة العربية.",
            bodySo = "Quraanku wuxuu ku bilaabmay waxyigii Jibriil (CS) uu Nabiga ﷺ ugu keenay Godka Xiraa aayadaha hore ee Suuradda Al-Calaq. Muddo ku dhow 23 sano ayuu si tartiib ah u soo degayay. Tafsiirka saxda ah wuxuu ku saleysan yahay Quraanka oo Quraanka lagu fasiro, kadib Sunnada sugan, kadibna fahamka Saxaabada iyo afka Carabiga.",
            quranReference = "Surah Al-Alaq 96:1-5",
            quranArabic = "اقْرَأْ بِاسْمِ رَبِّكَ الَّذِي خَلَقَ ۝ خَلَقَ الْإِنسَانَ مِنْ عَلَقٍ",
            hadithReference = "Sahih al-Bukhari 3",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "فَجَاءَهُ الْمَلَكُ فَقَالَ: اقْرَأْ، قَالَ: مَا أَنَا بِقَارِئٍ",
            keyFactsEn = listOf(
                "First revelation occurred in Cave Hira (Surah Al-Alaq 96:1-5).",
                "Revealed gradually over approximately 23 years.",
                "Sound Tafsir relies on Quran, Sunnah, Companions, and Arabic language."
            ),
            keyFactsAr = listOf(
                "أول ما نزل من القرآن أوائل سورة العلق في غار حراء.",
                "نزل القرآن منجماً خلال نحو ٢٣ سنة.",
                "أصح طرق التفسير: القرآن بالقرآن، ثم بالسنة، ثم بأقوال الصحابة."
            ),
            keyFactsSo = listOf(
                "Waxyigii ugu horreeyay wuxuu ka dhacay Godka Xiraa (Al-Calaq 96:1-5).",
                "Wuxuu soo degayay muddo ku dhow 23 sano.",
                "Tafsiirka sugan wuxuu raacaa Quraanka, Sunnada, Saxaabada iyo luqadda Carabiga."
            )
        ),
        IslamicLesson(
            id = "les_prophet_1", categoryId = "prophet", level = "beginner", orderIndex = 1L,
            titleEn = "Birth, Lineage & Early Life of Prophet Muhammad ﷺ",
            titleAr = "مولد النبي محمد ﷺ ونسبه ونشأته",
            titleSo = "Dhalashada, Abtirsiinta & Barbaarinta Nabi Muxamed ﷺ",
            summaryEn = "His noble lineage, birth in Makkah in the Year of the Elephant, and reputation as Al-Amin.",
            summaryAr = "نسبه الشريف ومولده في مكة عام الفيل ولقبه بالصادق الأمين.",
            summarySo = "Abtirsiintiisa sharafta leh, dhalashadiisa Makka ee Sanadkii Maroodiga iyo magaca Al-Amiin.",
            bodyEn = "Muhammad ibn Abdullah ibn Abd al-Muttalib ﷺ was born in Makkah in the Year of the Elephant (commonly dated around 570–571 CE; scholars note minor differences regarding the exact day of Rabi' al-Awwal). His father Abdullah passed away before his birth, and his mother Aminah passed away when he was a young child. Raised first by his grandfather Abd al-Muttalib and then his uncle Abu Talib, he was universally known in Makkah as Al-Sadiq al-Amin (the Truthful, the Trustworthy).",
            bodyAr = "وُلد محمد بن عبد الله بن عبد المطلب ﷺ في مكة المكرمة عام الفيل (الموافق نحو ٥٧٠–٥٧١م مع تفاوتٍ معروف بين المؤرخين في تحديد اليوم من ربيع الأول). توفي والده عبد الله قبل ولادته، وتوفيت أمه آمنة وهو طفل، فكفله جده عبد المطلب ثم عمه أبو طالب، وعُرف قبل البعثة بالصادق الأمين.",
            bodySo = "Muxamed bin Cabdullaahi bin Cabdul-Muddalib ﷺ wuxuu ku dhashay Makka Sanadkii Maroodiga (ku dhowaad 570–571 CE; culimada taariikhdu way ku kala duwan yihiin maalinta rasmiga ah ee bisha Rabiicul Awal). Aabihii Cabdullaahi wuxuu geeriyooday intuusan dhalan ka hor, hooyadiis Aaminana markuu yaraa. Waxaa xannaaneeyay awoowgiis iyo adeerkii Abuu Daalib, wuxuuna ku caan baxay Runlowga Aaminka ah (Al-Saadiq Al-Amiin).",
            quranReference = "Surah Al-Qalam 68:4",
            quranArabic = "وَإِنَّكَ لَعَلَىٰ خُلُقٍ عَظِيمٍ",
            hadithReference = "Sahih Muslim 2276",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "إِنَّ اللَّهَ اصْطَفَى كِنَانَةَ مِنْ وَلَدِ إِسْمَاعِيلَ، وَاصْطَفَى قُرَيْشًا مِنْ كِنَانَةَ",
            keyFactsEn = listOf(
                "Born in Makkah in the Year of the Elephant (approx. 570–571 CE).",
                "Known as Al-Sadiq al-Amin long before prophethood.",
                "Married Khadijah bint Khuwaylid (RA), his first supporter."
            ),
            keyFactsAr = listOf(
                "ولد ﷺ في مكة عام الفيل (نحو ٥٧٠–٥٧١م مع اختلاف الروايات في اليوم).",
                "لقب بالصادق الأمين قبل النبوة.",
                "تزوج خديجة بنت خويلد رضي الله عنها وكانت أول من آمن به."
            ),
            keyFactsSo = listOf(
                "Wuxuu ku dhashay Makka Sanadkii Maroodiga (ku dhowaad 570–571 CE).",
                "Waxaa loogu yeeri jiray Al-Saadiq Al-Amiin nabinimada ka hor.",
                "Wuxuu guursaday Khadiija bint Khuwaylid (RC)."
            )
        ),
        IslamicLesson(
            id = "les_prophet_2", categoryId = "prophet", level = "intermediate", orderIndex = 2L,
            titleEn = "Hijrah, Character, Major Events & Farewell Pilgrimage",
            titleAr = "الهجرة والشمائل النبوية وحجة الوداع",
            titleSo = "Hijrada, Dhaqanka Nabiga ﷺ & Xajkii Sagootinta",
            summaryEn = "The migration to Madinah, establishment of brotherhood, key milestones, and final sermon.",
            summaryAr = "الهجرة إلى المدينة والمؤاخاة وخطبة حجة الوداع ووفاته ﷺ.",
            summarySo = "U hijrooshada Madiina, walaalowga Muslimiinta, iyo khudbaddii Xajka Sagootinta.",
            bodyEn = "After 13 years of patient calling in Makkah, the Prophet ﷺ migrated to Madinah (622 CE, marking Year 1 of the Hijri calendar) accompanied by Abu Bakr al-Siddiq (RA). In Madinah, he built the Prophet's Mosque, united the Muhajirun and Ansar in brotherhood, and established the Charter of Madinah. Later events included Badr, Uhud, the Trench, the Treaty of Hudaybiyyah, and the peaceful Opening of Makkah. During the Farewell Pilgrimage (10 AH), he reminded humanity of equality, sanctity of life and property, and holding fast to the Quran and Sunnah.",
            bodyAr = "بعد ثلاثة عشر عاماً من الدعوة في مكة هاجر النبي ﷺ إلى المدينة المنورة برفقة أبي بكر الصديق رضي الله عنه (٦٢٢م، بداية التقويم الهجري)، فبنى المسجد النبوي وآخى بين المهاجرين والأنصار. وشهدت المرحلة المدنية غزوة بدر وأحد والخندق وصلح الحديبية وفتح مكة. وفي حجة الوداع (١٠ هـ) ألقى خطبته الجامعة في المساواة وحرمة الدماء والأموال والتمسك بكتاب الله وسنته.",
            bodySo = "Kadib 13 sano oo dacwo ah oo Makka ka socotay, Nabigu ﷺ wuxuu u hijrooday Madiina isaga oo uu weheliyo Abu Bakar (RC), halkaas oo uu ka dhisay Masjidka Nabiga, iskuna walaaleeyay Muhaajiriinta iyo Ansaarta. Dhacdooyinkii waaweynaa waxaa ka mid ahaa Badr, Uxud, Axzaab, Heshiiskii Xudaybiyah iyo Furashadii Makka. Xajkii Sagootinta (10 H) wuxuu adkeeyay sinnaanta aadanaha iyo ku dhegnaanta Quraanka iyo Sunnada.",
            quranReference = "Surah Al-Anbiya 21:107",
            quranArabic = "وَمَا أَرْسَلْنَاكَ إِلَّا رَحْمَةً لِّلْعَالَمِينَ",
            hadithReference = "Sahih Muslim 1218 (Farewell Pilgrimage)",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "فَإِنَّ دِمَاءَكُمْ وَأَمْوَالَكُمْ وَأَعْرَاضَكُمْ عَلَيْكُمْ حَرَامٌ",
            keyFactsEn = listOf(
                "Hijrah in 622 CE marks the start of the Islamic Hijri calendar.",
                "Opening of Makkah (8 AH) was marked by general pardon and mercy.",
                "Passed away in Madinah in 11 AH at age 63."
            ),
            keyFactsAr = listOf(
                "الهجرة عام ٦٢٢م هي بداية التقويم الهجري.",
                "اتسم فتح مكة (٨ هـ) بالعفو العام والرحمة.",
                "توفي ﷺ في المدينة سنة ١١ هـ عن ثلاث وستين سنة."
            ),
            keyFactsSo = listOf(
                "Hijrada (622 CE) waa bilowga taariikhda Hijriga.",
                "Furashadii Makka (8 H) waxay caan ku ahayd cafis guud iyo naxariis.",
                "Wuxuu ku geeriyooday Madiina sanadkii 11 H isagoo 63 jir ah."
            )
        ),
        IslamicLesson(
            id = "les_prophets_1", categoryId = "prophets", level = "beginner", orderIndex = 1L,
            titleEn = "The 25 Prophets Named in the Quran & Ulu al-'Azm",
            titleAr = "الأنبياء الخمسة والعشرون في القرآن وأولو العزم",
            titleSo = "25-ka Nabi ee Quraanka Lagu Xusay & Ulu al-Cazmi",
            summaryEn = "Every prophet taught Tawhid; five are recognized as Messengers of firm resolve.",
            summaryAr = "دعا جميع الأنبياء إلى التوحيد، واختُص خمسة بلقب أولي العزم من الرسل.",
            summarySo = "Dhammaan nabiyadu waxay dadka ugu yeereen Tawxiidka; shan ka mid ah waa Ulu al-Cazmi.",
            bodyEn = "The Holy Quran mentions 25 Prophets and Messengers by name, beginning with Adam (AS) and concluding with Muhammad ﷺ. While Allah sent messengers to every nation, Muslims are obligated to believe in all 25 named prophets and all unnamed prophets sent by Allah. Five messengers are especially honored by scholars as Ulu al-'Azm (Messengers of Firm Resolve): Nuh, Ibrahim, Musa, Isa, and Muhammad (peace be upon them all).",
            bodyAr = "ذكر القرآن الكريم ٢٥ نبياً ورسولاً بالاسم، بدءاً بآدم عليه السلام وختاماً بمحمد ﷺ، مع الإيمان بأن الله أرسل رسلاً لم يُقصصوا علينا. ويُعرف خمسة منهم بأولي العزم من الرسل: نوح وإبراهيم وموسى وعيسى ومحمد عليهم الصلاة والسلام، وقد جمعتهم آيتا الأحزاب والشورى.",
            bodySo = "Quraanku wuxuu magacooda ku sheegay 25 Nabi iyo Rasuul, laga bilaabo Aadam (CS) ilaa Muxamed ﷺ, iyadoo la rumeysanayo in ay jireen rasuullo kale oo aan la inoo sheegin. Shanta Rasuul ee Ulu al-Cazmi (go'aan adag) waa: Nuux, Ibraahim, Muuse, Ciise iyo Muxamed (Nabadgelyo korkooda ha ahaato).",
            quranReference = "Surah Al-Ahqaf 46:35 & Surah Al-Shura 42:13",
            quranArabic = "فَاصْبِرْ كَمَا صَبَرَ أُولُو الْعَزْمِ مِنَ الرُّسُلِ",
            hadithReference = "Sahih al-Bukhari 3443",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "الأَنْبِيَاءُ إِخْوَةٌ لِعَلَّاتٍ، أُمَّهَاتُهُمْ شَتَّى وَدِينُهُمْ وَاحِدٌ",
            keyFactsEn = listOf(
                "25 Prophets are named in the Quran.",
                "Ulu al-'Azm: Nuh, Ibrahim, Musa, Isa, and Muhammad (peace be upon them).",
                "All prophets preached the worship of Allah alone (Tawhid)."
            ),
            keyFactsAr = listOf(
                "عشرون وخمسة أنبياء مذكورون بالاسم في القرآن.",
                "أولو العزم: نوح وإبراهيم وموسى وعيسى ومحمد عليهم السلام.",
                "دعوة جميع الأنبياء واحدة وهي توحيد الله."
            ),
            keyFactsSo = listOf(
                "25 Nabi ayaa Quraanka magacooda lagu sheegay.",
                "Shanta Ulu al-Cazmi: Nuux, Ibraahim, Muuse, Ciise, Muxamed.",
                "Dhammaan nabiyadu waxay ku baaqeen cibaadada Alle keliya."
            )
        ),
        IslamicLesson(
            id = "les_prophets_2", categoryId = "prophets", level = "intermediate", orderIndex = 2L,
            titleEn = "Stories & Miracles: Ibrahim, Musa, Yusuf & Isa (AS)",
            titleAr = "قصص ومعجزات إبراهيم وموسى ويوسف وعيسى عليهم السلام",
            titleSo = "Qisooyinka & Mucjisooyinka Ibraahim, Muuse, Yuusuf & Ciise (CS)",
            summaryEn = "Lessons of trust in Allah, patience in trial, and steadfastness before tyranny.",
            summaryAr = "دروس التوكل والصبر والثبات من قصص أنبياء الله في القرآن.",
            summarySo = "Casharro ku saabsan talo-saarashada Alle, samirka iyo ku adkaysiga xaqa.",
            bodyEn = "Quranic prophet narratives offer moral anchors rather than mere history. Prophet Ibrahim (AS) showed complete trust when cast into fire and Allah commanded the fire to be coolness and peace. Prophet Yusuf (AS) exemplified chastity, patience in prison, and forgiving his brothers. Prophet Musa (AS) confronted Pharaoh with the staff and parted sea by Allah's permission. Prophet Isa (AS) spoke from the cradle and healed the blind and leper by Allah's leave, clarifying he was Allah's servant and messenger.",
            bodyAr = "تقدم قصص الأنبياء في القرآن هداية وتربية: فإبراهيم عليه السلام توكل على الله فجعل الله النار برداً وسلاماً عليه، ويوسف عليه السلام ضرب أروع الأمثلة في العفة والصبر والعفو، وموسى عليه السلام أيده الله بالعصا وانفلاق البحر أمام فرعون، وعيسى عليه السلام تكلم في المهد وأبرأ الأكمه والأبرص بإذن الله مقرّاً بعبوديته لله.",
            bodySo = "Qisooyinka nabiyadu waxay xambaarsan yihiin hanuun: Nabi Ibraahim (CS) Alle ayuu talo saartay markii dabka lagu riday, Alle ayaana ka dhigay qabow iyo nabad. Nabi Yuusuf (CS) wuxuu tusaale u ahaa dhawrsanaanta, samirka iyo cafiska. Nabi Muuse (CS) waxaa lagu xoojiyay usha iyo kala jeexista badda. Nabi Ciise (CS) wuxuu ku hadlay dhabta hooyadiis, isagoo idanka Alle ku daweeyay indhoolayaasha.",
            quranReference = "Surah Yusuf 12:111",
            quranArabic = "لَقَدْ كَانَ فِي قَصَصِهِمْ عِبْرَةٌ لِّأُولِي الْأَلْبَابِ",
            hadithReference = "Sahih al-Bukhari 3394",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "لَوْ لَبِثْتُ فِي السِّجْنِ مَا لَبِثَ يُوسُفُ ثُمَّ أَتَانِي الدَّاعِي لَأَجَبْتُهُ",
            keyFactsEn = listOf(
                "Miracles occur solely by Allah's permission as signs of truthfulness.",
                "Surah Yusuf is the only Surah narrating a single prophet's story continuously.",
                "Patience, forgiveness, and Tawakkul are central themes."
            ),
            keyFactsAr = listOf(
                "المعجزات تقع بإذن الله وحده تأييداً للرسل.",
                "سورة يوسف تتفرد بسرد قصة نبي واحد متكاملة.",
                "الصبر والعفو والتوكل محاور رئيسية في قصص الأنبياء."
            ),
            keyFactsSo = listOf(
                "Mucjisooyinku waxay ku dhacaan idanka Alle oo keliya.",
                "Suuradda Yuusuf waxay si buuxda uga sheekeysaa hal nabi qisadiis.",
                "Samirka, cafiska iyo talo-saarashada Alle waa udub-dhexaadka qisooyinka."
            )
        ),
        IslamicLesson(
            id = "les_pillars_1", categoryId = "pillars", level = "beginner", orderIndex = 1L,
            titleEn = "The Five Pillars of Islam: Hadith of Jibril & Ibn Umar",
            titleAr = "أركان الإسلام الخمسة: حديث جبريل وابن عمر",
            titleSo = "Shanta Tiir ee Islaamka: Xadiiska Jibriil & Ibnu Cumar",
            summaryEn = "Understanding Shahada, Salah, Zakah, Sawm, and Hajj as the structural foundation of a Muslim's practice.",
            summaryAr = "بيان الشهادتين والصلاة والزكاة والصوم والحج بوصفها بناء الإسلام العملي.",
            summarySo = "Fahamka Shahaadada, Salaadda, Zakada, Soonka iyo Xajka ee aasaaska diinta.",
            bodyEn = "In the famous narration of Abdullah ibn Umar (RA), Prophet Muhammad ﷺ stated that Islam is built upon five pillars: testifying that none has the right to be worshipped except Allah and that Muhammad is the Messenger of Allah; establishing the five daily prayers; paying Zakah (obligatory charity); fasting the month of Ramadan; and performing Hajj to the Sacred House in Makkah for whoever has the means.",
            bodyAr = "في حديث عبد الله بن عمر رضي الله عنهما قال رسول الله ﷺ: بُني الإسلام على خمس: شهادة أن لا إله إلا الله وأن محمداً رسول الله، وإقام الصلاة، وإيتاء الزكاة، وصوم رمضان، وحج البيت من استطاع إليه سبيلاً. تمثل هذه الأركان الخمسة أساس عبادة المسلم العملية.",
            bodySo = "Xadiiska Cabdullaahi bin Cumar (RC), Rasuulka Alle ﷺ wuxuu yiri: Islaamku wuxuu ku dhisan yahay shan: Qiridda inaan Ilaah xaq lagu caabudo jirin Alle mooyee, Muxamedna yahay Rasuulkii Alle; oogidda Salaadda; bixinta Zakada; soonka bisha Ramadaan; iyo xajinta Beytka Alle qofkii awooda.",
            quranReference = "Surah Al-Baqarah 2:43 & 3:97",
            quranArabic = "وَأَقِيمُوا الصَّلَاةَ وَآتُوا الزَّكَاةَ وَارْكَعُوا مَعَ الرَّاكِعِينَ",
            hadithReference = "Sahih al-Bukhari 8 / Sahih Muslim 16",
            hadithGrade = "Muttafaqun Alayh (Agreed Upon)",
            hadithArabic = "بُنِيَ الإِسْلامُ عَلَى خَمْسٍ: شَهَادَةِ أَنْ لا إِلَهَ إِلَّا اللَّهُ وَأَنَّ مُحَمَّدًا رَسُولُ اللَّهِ...",
            keyFactsEn = listOf(
                "Shahada is the gateway into Islam and anchor of sincerity.",
                "Five daily prayers connect the believer directly to Allah.",
                "Zakah purifies wealth and supports eight Quranic categories of recipients."
            ),
            keyFactsAr = listOf(
                "الشهادتان هما مفتاح الدخول في الإسلام.",
                "الصلوات الخمس صلة يومية مباشرة بين العبد وربه.",
                "الزكاة تطهر المال وتصرف في مصارفها الثمانية."
            ),
            keyFactsSo = listOf(
                "Shahaadadu waa albaabka laga galo Islaamka.",
                "Shanta salaadood waxay addoonka ku xiraan Rabbigiis maalin walba.",
                "Zakadu waxay daahirisa hantida waxayna caawisaa dadka mudan."
            )
        ),
        IslamicLesson(
            id = "les_pillars_2", categoryId = "pillars", level = "intermediate", orderIndex = 2L,
            titleEn = "Zakah, Sawm & Hajj: Purpose, Conditions & Etiquette",
            titleAr = "الزكاة والصيام والحج: المقاصد والشروط والآداب",
            titleSo = "Zakada, Soonka & Xajka: Ujeeddooyinka & Shuruudaha",
            summaryEn = "Nisab and Hawl in Zakah, spiritual discipline of Ramadan fasting, and the rites of Hajj.",
            summaryAr = "نصاب الزكاة وحولها، وأحكام الصيام ومقاصده، ومناسك الحج وشروطه.",
            summarySo = "Nisaabka iyo sanadka Zakada, asluubta soonka Ramadaan iyo acmaasha Xajka.",
            bodyEn = "Zakah becomes obligatory when eligible wealth reaches the Nisab threshold and remains for one lunar year (Hawl), commonly at 2.5% on monetary savings and trade goods. Fasting Ramadan from dawn (Fajr) to sunset (Maghrib) cultivates Taqwa (God-consciousness) and empathy for the needy. Hajj is obligatory once in a lifetime for an adult Muslim who possesses physical health and financial means without harming dependents.",
            bodyAr = "تجب الزكاة عند بلوغ النصاب وحولان الحول القمري بنسبة ٢.٥٪ في النقود وعروض التجارة. وصيام رمضان من طلوع الفجر الصادق إلى غروب الشمس يربي التقوى والرحمة. والحج واجب مرة واحدة في العمر على المسلم البالغ المستطيع بدنياً ومالياً.",
            bodySo = "Zakadu waxay waajibtaa marka xooluhu gaaraan Nisaab oo uu ka soo wareego hal sano oo Hijri ah (caadi ahaan 2.5% lacagta iyo ganacsiga). Soonka Ramadaanka laga bilaabo waaberiga ilaa qorrax dhaca wuxuu kordhiyaa Taqwadu. Xajkuna wuxuu waajib yahay hal mar nolosha qofkii awooda.",
            quranReference = "Surah Al-Baqarah 2:183",
            quranArabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا كُتِبَ عَلَيْكُمُ الصِّيَامُ كَمَا كُتِبَ عَلَى الَّذِينَ مِن قَبْلِكُمْ لَعَلَّكُمْ تَتَّقُونَ",
            hadithReference = "Sahih al-Bukhari 1521",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "مَنْ حَجَّ لِلَّهِ فَلَمْ يَرْفُثْ وَلَمْ يَفْسُقْ رَجَعَ كَيَوْمِ وَلَدَتْهُ أُمُّهُ",
            keyFactsEn = listOf(
                "Standard monetary Zakah rate is 2.5% after one lunar year above Nisab.",
                "Ramadan fasting runs from true dawn (Fajr) until sunset (Maghrib).",
                "Standing at Arafah is the central pillar of Hajj."
            ),
            keyFactsAr = listOf(
                "نسبة زكاة النقود وعروض التجارة ٢.٥٪ بعد بلوغ النصاب ومرور الحول.",
                "يمتد الصيام من الفجر الصادق إلى غروب الشمس.",
                "الوقوف بعرفة هو ركن الحج الأعظم."
            ),
            keyFactsSo = listOf(
                "Zakada lacagtu waa 2.5% marka ay gaarto Nisaab oo sanad ka soo wareego.",
                "Soonku wuxuu socdaa waaberiga (Fajr) ilaa qorrax dhaca (Maghrib).",
                "Istaagga Carafaat waa tiirka ugu weyn ee Xajka."
            )
        ),
        IslamicLesson(
            id = "les_aqeedah_1", categoryId = "aqeedah", level = "beginner", orderIndex = 1L,
            titleEn = "The Six Pillars of Iman (Faith)",
            titleAr = "أركان الإيمان الستة",
            titleSo = "Lixda Tiir ee Iimaanka",
            summaryEn = "Belief in Allah, His Angels, His Books, His Messengers, the Last Day, and Divine Decree.",
            summaryAr = "الإيمان بالله وملائكته وكتبه ورسله واليوم الآخر والقدر خيره وشره.",
            summarySo = "Rumaynta Alle, Malaa'igtiisa, Kutubtiisa, Rasuulladiisa, Maalinta Qiyaame & Qadarka.",
            bodyEn = "In the Hadith of Jibril, Prophet Muhammad ﷺ defined Iman as believing in: (1) Allah—His existence, Lordship, sole right to worship, and beautiful Names and Attributes; (2) His Angels—created from light who obey Him without sin; (3) His revealed Books—including the Tawrat, Zabur, Injil, and the preserved Holy Quran; (4) His Messengers; (5) the Last Day (Resurrection, Reckoning, Paradise and Hell); and (6) Divine Decree (Al-Qadr), both its sweet and bitter trials, while affirming human moral responsibility.",
            bodyAr = "في حديث جبريل عليه السلام عرّف النبي ﷺ الإيمان بأنه أن تؤمن: (١) بالله وربوبيته وألوهيته وأسمائه وصفاته، (٢) وملائكته المخلوقين من نور الذين لا يعصونه، (٣) وكتبه المنزلة ومنها التوراة والزبور والإنجيل والقرآن المهيمن المحفوظ، (٤) ورسله، (٥) واليوم الآخر وما فيه من بعث وحساب وجنة ونار، (٦) والقدر خيره وشره مع إثبات مشيئة العبد ومسؤوليته.",
            bodySo = "Xadiiskii Jibriil (CS), Nabigu ﷺ wuxuu ku qeexay Iimaanka inaad rumeyso: (1) Alle (Rubuubiyaddiisa, Uluuhiyaddiisa iyo Magacyadiisa); (2) Malaa'igtiisa laga abuuray nuur; (3) Kutubtiisa sida Tawraad, Sabuur, Injiil iyo Quraanka la ilaaliyay; (4) Rasuulladiisa; (5) Maalinta Aakhiro; iyo (6) Qadarka wanaaggiisa iyo xumaantiisa.",
            quranReference = "Surah Al-Baqarah 2:285",
            quranArabic = "آمَنَ الرَّسُولُ بِمَا أُنزِلَ إِلَيْهِ مِن رَّبِّهِ وَالْمُؤْمِنُونَ ۚ كُلٌّ آمَنَ بِاللَّهِ وَمَلَائِكَتِهِ وَكُتُبِهِ وَرُسُلِهِ",
            hadithReference = "Sahih Muslim 8 (Hadith of Jibril)",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "أَنْ تُؤْمِنَ بِاللَّهِ وَمَلَائِكَتِهِ وَكُتُبِهِ وَرُسُلِهِ وَالْيَوْمِ الآخِرِ وَتُؤْمِنَ بِالْقَدَرِ خَيْرِهِ وَشَرِّهِ",
            keyFactsEn = listOf(
                "Tawhid encompasses Lordship (Rububiyyah), Worship (Uluhiyyah), and Names & Attributes.",
                "The Quran confirms earlier revelations while serving as the final preserved criterion.",
                "Belief in Qadr motivates effort, gratitude in ease, and patience in hardship."
            ),
            keyFactsAr = listOf(
                "التوحيد يشمل الربوبية والألوهية والأسماء والصفات.",
                "القرآن مصدق لما بين يديه ومهيمن عليه ومحفوظ من التحريف.",
                "الإيمان بالقدر يورث الشكر عند النعماء والصبر عند البلاء مع الأخذ بالأسباب."
            ),
            keyFactsSo = listOf(
                "Tawxiidku wuxuu koobaa Rubuubiyada, Uluuhiyada, iyo Magacyada & Sifooyinka Alle.",
                "Quraanku waa kitaabka ugu dambeeya ee laga ilaaliyay wax ka beddel.",
                "Rumaynta Qadarku waxay dhiirrigelisaa dadaalka, mahadnaqa iyo samirka."
            )
        ),
        IslamicLesson(
            id = "les_aqeedah_2", categoryId = "aqeedah", level = "advanced", orderIndex = 2L,
            titleEn = "Angels & The Four Levels of Divine Decree (Al-Qadr)",
            titleAr = "الملائكة ومراتب القضاء والقدر الأربع",
            titleSo = "Malaa'igta & Afarta Heer ee Qadarka Alle",
            summaryEn = "Roles of Jibril, Mika'il, Israfil, and the four stages of Al-Qadr recognized in Sunni creed.",
            summaryAr = "وظائف الملائكة الكرام ومراتب الإيمان بالقدر: العلم والكتابة والمشيئة والخلق.",
            summarySo = "Shaqooyinka Malaa'igta waaweyn iyo afarta heer ee Qadarka: Cilmiga, Qoraalka, Doonista & Abuurista.",
            bodyEn = "Angels are honored servants created from light: Jibril delivers revelation, Mika'il is entrusted with rain and sustenance, Israfil blows the Trumpet, and Malak al-Mawt takes souls at their appointed term. Regarding Al-Qadr, scholars summarize four stages: (1) Al-'Ilm (Allah's eternal all-encompassing knowledge), (2) Al-Kitabah (recording everything in Al-Lawh al-Mahfuz), (3) Al-Mashiyah (nothing occurs except by Allah's will), and (4) Al-Khalq (Allah is the Creator of all things and deeds, while humans possess real choice and accountability).",
            bodyAr = "الملائكة عباد مكرمون خلقوا من نور: جبريل للوحي، وميكائيل للقطر والرزق، وإسرافيل للنفخ في الصور، وملك الموت لقبض الأرواح. وللإيمان بالقدر أربع مراتب: العلم الشامل، والكتابة في اللوح المحفوظ، والمشيئة النافذة، والخلق؛ فالله خالق كل شيء وللعبد إرادة واختيار يُحاسب عليهما.",
            bodySo = "Malaa'igtu waa addoomo sharaf leh oo laga abuuray nuur: Jibriil wuxuu qaabilsan yahay waxyiga, Miikaa'iil roobka iyo risqiga, Israafiil afuufidda Suurka, Malakul Mowtna qabashada nafta. Afarta heer ee Qadarku waa: Cilmiga Alle oo dhan, Qoraalka Looxul Maxfuudka, Doonista Alle, iyo Abuurista wax walba.",
            quranReference = "Surah Al-Qamar 54:49 & Surah Al-Anbiya 21:26-27",
            quranArabic = "إِنَّا كُلَّ شَيْءٍ خَلَقْنَاهُ بِقَدَرٍ",
            hadithReference = "Sahih Muslim 2653",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "كَتَبَ اللَّهُ مَقَادِيرَ الْخَلَائِقِ قَبْلَ أَنْ يَخْلُقَ السَّمَاوَاتِ وَالْأَرْضَ بِخَمْسِينَ أَلْفَ سَنَةٍ",
            keyFactsEn = listOf(
                "Four stages of Qadr: Knowledge, Writing, Will, and Creation.",
                "Human free choice exists within Allah's overarching will, establishing accountability.",
                "Angels do not eat, sleep, or disobey Allah."
            ),
            keyFactsAr = listOf(
                "مراتب القدر الأربع: العلم، الكتابة، المشيئة، الخلق.",
                "للعبد اختيار وإرادة تترتب عليها المسؤولية والحساب.",
                "الملائكة لا يعصون الله ما أمرهم ويفعلون ما يؤمرون."
            ),
            keyFactsSo = listOf(
                "Afarta heer ee Qadarka: Cilmi, Qoraal, Doonis iyo Abuuris.",
                "Aadanuhu wuxuu leeyahay ikhtiyaar uu ku xisaabtamayo.",
                "Malaa'igtu ma caasiyaan Alle, waxayna fuliyaan amarkiisa."
            )
        )
    )
}
