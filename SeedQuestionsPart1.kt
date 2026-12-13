package com.example.data

import com.example.model.QuizQuestion

object SeedQuestionsPart1 {
    val questions: List<QuizQuestion> = listOf(
        // A. THE HOLY QURAN (5)
        QuizQuestion(
            id = "q_quran_1", categoryId = "quran", level = "beginner", recommendedLessonId = "les_quran_1",
            questionEn = "How many Surahs (chapters) are in the Holy Quran?",
            questionAr = "كم عدد سور القرآن الكريم؟",
            questionSo = "Imisa suuradood ayaa ku jira Quraanka Kariimka ah?",
            optionsEn = listOf("114 Surahs", "110 Surahs", "99 Surahs", "120 Surahs"),
            optionsAr = listOf("١١٤ سورة", "١١٠ سور", "٩٩ سورة", "١٢٠ سورة"),
            optionsSo = listOf("114 Suuradood", "110 Suuradood", "99 Suuradood", "120 Suuradood"),
            correctIndices = listOf(0L),
            explanationEn = "The Holy Quran contains 114 Surahs, beginning with Al-Fatihah and concluding with Al-Nas.",
            explanationAr = "يتكون القرآن الكريم من ١١٤ سورة، تبدأ بسورة الفاتحة وتنتهي بسورة الناس.",
            explanationSo = "Quraanka Kariimka ahi wuxuu ka kooban yahay 114 Suuradood, oo ka bilaabma Al-Faatixa kuna dhammaada Al-Naas.",
            sourceReference = "Uthmani Mushaf Consensus (Surah 1 to Surah 114)",
            authenticityGrade = "Mutawatir / Established Consensus"
        ),
        QuizQuestion(
            id = "q_quran_2", categoryId = "quran", level = "beginner", recommendedLessonId = "les_quran_2",
            questionEn = "Which Surah contains the very first verses revealed to Prophet Muhammad ﷺ?",
            questionAr = "ما أول سورة نزل مطلعها على النبي محمد ﷺ؟",
            questionSo = "Suuraddee ayay ku jiraan aayadihii ugu horreeyay ee ku soo degay Nabi Muxamed ﷺ?",
            optionsEn = listOf("Surah Al-Fatihah", "Surah Al-Alaq", "Surah Al-Baqarah", "Surah Al-Ikhlas"),
            optionsAr = listOf("سورة الفاتحة", "سورة العلق", "سورة البقرة", "سورة الإخلاص"),
            optionsSo = listOf("Suuradda Al-Faatixa", "Suuradda Al-Calaq", "Suuradda Al-Baqarah", "Suuradda Al-Ikhlaas"),
            correctIndices = listOf(1L),
            explanationEn = "The first five verses of Surah Al-Alaq (96:1-5) were revealed in Cave Hira.",
            explanationAr = "أول ما نزل من القرآن الكريم الآيات الخمس الأولى من سورة العلق (٩٦: ١-٥) في غار حراء.",
            explanationSo = "Shanta aayadood ee ugu horreeya Suuradda Al-Calaq (96:1-5) ayaa lagu soo dejiyay Godka Xiraa.",
            sourceReference = "Sahih al-Bukhari 3; Surah Al-Alaq 96:1-5",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_quran_3", categoryId = "quran", level = "intermediate", recommendedLessonId = "les_quran_1",
            questionEn = "What is the standard scholarly criterion distinguishing Makki from Madani Surahs?",
            questionAr = "ما الضابط الراجح عند العلماء للتمييز بين المكي والمدني من السور؟",
            questionSo = "Maxay culimadu u adeegsadaan kala saarista suuradaha Makki iyo Madani?",
            optionsEn = listOf(
                "Whether revealed before or after the Hijrah",
                "Length of the Surah only",
                "Whether it starts with Muqatta'at letters",
                "Order in the Mushaf"
            ),
            optionsAr = listOf(
                "ما نزل قبل الهجرة مكي وما نزل بعدها مدني",
                "طول السورة وقصرها فقط",
                "وجود الحروف المقطعة في أولها",
                "ترتيبها في المصحف"
            ),
            optionsSo = listOf(
                "Inay soo degtay Hijrada ka hor ama kadib",
                "Dhererka suuradda oo keliya",
                "Xarfaha furitaanka ah",
                "Sida ay Musxafka ugu xigaan"
            ),
            correctIndices = listOf(0L),
            explanationEn = "The majority scholarly definition classifies revelation before Hijrah as Makki and after Hijrah as Madani, regardless of place.",
            explanationAr = "الضابط المعتمد عند جمهور علماء القرآن هو الزمن: ما نزل قبل الهجرة مكي ولو نزل بغير مكة، وما نزل بعد الهجرة مدني.",
            explanationSo = "Qeexidda ugu caansan ee culimadu waa waqtiga: waxa soo degay Hijrada ka hor waa Makki, waxa kadibna waa Madani.",
            sourceReference = "Al-Itqan fi Ulum al-Quran (Al-Suyuti)",
            authenticityGrade = "Recognized Quranic Sciences"
        ),
        QuizQuestion(
            id = "q_quran_4", categoryId = "quran", level = "intermediate", recommendedLessonId = "les_quran_1",
            questionEn = "Which is the longest Surah in the Holy Quran?",
            questionAr = "ما أطول سورة في القرآن الكريم؟",
            questionSo = "Waa tee suuradda ugu dheer Quraanka Kariimka ah?",
            optionsEn = listOf("Surah Al-Imran", "Surah Al-Nisa", "Surah Al-Baqarah", "Surah Al-A'raf"),
            optionsAr = listOf("سورة آل عمران", "سورة النساء", "سورة البقرة", "سورة الأعراف"),
            optionsSo = listOf("Suuradda Aal-Cimraan", "Suuradda Al-Nisaa", "Suuradda Al-Baqarah", "Suuradda Al-Acraaf"),
            correctIndices = listOf(2L),
            explanationEn = "Surah Al-Baqarah (Chapter 2) is the longest Surah, containing 286 verses.",
            explanationAr = "سورة البقرة هي أطول سورة في القرآن الكريم وتبلغ ٢٨٦ آية.",
            explanationSo = "Suuradda Al-Baqarah waa tan ugu dheer Quraanka waxayna ka kooban tahay 286 aayadood.",
            sourceReference = "Surah Al-Baqarah 2:1-286",
            authenticityGrade = "Established Consensus"
        ),
        QuizQuestion(
            id = "q_quran_5", categoryId = "quran", level = "advanced", recommendedLessonId = "les_quran_2",
            questionEn = "Which single Surah is uniquely known for narrating one prophet's complete story continuously?",
            questionAr = "ما السورة التي انفردت بسرد قصة نبي واحد متكاملة من بدايتها إلى نهايتها؟",
            questionSo = "Suuraddee si gaar ah uga sheekaysa hal nabi qisadiisa oo dhammaystiran?",
            optionsEn = listOf("Surah Ibrahim", "Surah Yusuf", "Surah Yunus", "Surah Hud"),
            optionsAr = listOf("سورة إبراهيم", "سورة يوسف", "سورة يونس", "سورة هود"),
            optionsSo = listOf("Suuradda Ibraahim", "Suuradda Yuusuf", "Suuradda Yuunus", "Suuradda Huud"),
            correctIndices = listOf(1L),
            explanationEn = "Surah Yusuf (Chapter 12) uniquely narrates the life of Prophet Yusuf (AS) in one continuous chapter.",
            explanationAr = "سورة يوسف (السورة ١٢) تتفرد بسرد قصة نبي الله يوسف عليه السلام متتابعة في سورة واحدة.",
            explanationSo = "Suuradda Yuusuf (12) waxay si gaar ah isugu xirtaa qisada Nabi Yuusuf (CS) oo dhan.",
            sourceReference = "Surah Yusuf 12:1-111",
            authenticityGrade = "Quranic Text"
        ),

        // B. PROPHET MUHAMMAD ﷺ (5)
        QuizQuestion(
            id = "q_prophet_1", categoryId = "prophet", level = "beginner", recommendedLessonId = "les_prophet_1",
            questionEn = "When was Prophet Muhammad ﷺ born according to the well-known historical report?",
            questionAr = "متى وُلد النبي محمد ﷺ وفق المشهور في السيرة؟",
            questionSo = "Goorma ayuu dhashay Nabi Muxamed ﷺ sida ku caanka ah siirada?",
            optionsEn = listOf("The Year of the Elephant", "600 CE", "700 CE", "700 AH"),
            optionsAr = listOf("عام الفيل", "٦٠٠ م", "٧٠٠ م", "٧٠٠ هـ"),
            optionsSo = listOf("Sanadkii Maroodiga", "600 CE", "700 CE", "700 AH"),
            correctIndices = listOf(0L),
            explanationEn = "The well-known report states he was born in the Year of the Elephant (approx. 570–571 CE); historians note minor differences on the exact day of Rabi' al-Awwal.",
            explanationAr = "المشهور أنه ﷺ ولد عام الفيل (نحو ٥٧٠–٥٧١م)، مع وجود تفاوت معروف لدى المؤرخين في تحديد اليوم الدقيق من ربيع الأول.",
            explanationSo = "Waxaa caan ah inuu dhashay Sanadkii Maroodiga (ku dhowaad 570–571 CE), iyadoo culimadu ku kala aragti duwan yihiin maalinta rasmiga ah.",
            sourceReference = "Al-Sirah al-Nabawiyyah (Ibn Hisham); Sahih Muslim 1162 (Monday)",
            authenticityGrade = "Established Historical Report",
            dailyFeatured = true
        ),
        QuizQuestion(
            id = "q_prophet_2", categoryId = "prophet", level = "beginner", recommendedLessonId = "les_prophet_1",
            questionEn = "Who was the first wife of Prophet Muhammad ﷺ and the first person to believe in his prophethood?",
            questionAr = "من أول زوجة للنبي محمد ﷺ وأول من آمن به؟",
            questionSo = "Yay ahayd xaaskii ugu horreysay ee Nabi Muxamed ﷺ iyo qofkii ugu horreeyay ee rumeeya?",
            optionsEn = listOf("A'ishah bint Abi Bakr", "Khadijah bint Khuwaylid", "Hafsah bint Umar", "Umm Salamah"),
            optionsAr = listOf("عائشة بنت أبي بكر", "خديجة بنت خويلد", "حفصة بنت عمر", "أم سلمة"),
            optionsSo = listOf("Caa'isha bint Abii Bakar", "Khadiija bint Khuwaylid", "Xafsa bint Cumar", "Umu Salama"),
            correctIndices = listOf(1L),
            explanationEn = "Khadijah bint Khuwaylid (RA) comforted the Prophet ﷺ after the first revelation and immediately believed in him.",
            explanationAr = "خديجة بنت خويلد رضي الله عنها هي أول زوجاته وأول من آمن به وصدّقه وآزره بمالها ونفسها.",
            explanationSo = "Khadiija bint Khuwaylid (RC) waxay ahayd xaaskii koowaad ee Nabiga ﷺ iyo qofkii ugu horreeyay ee rumeeya waxyiga.",
            sourceReference = "Sahih al-Bukhari 3, 3818",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_prophet_3", categoryId = "prophet", level = "intermediate", recommendedLessonId = "les_prophet_2",
            questionEn = "Who accompanied Prophet Muhammad ﷺ during the Hijrah in Cave Thawr?",
            questionAr = "من رافق النبي ﷺ في الهجرة إلى المدينة وفي غار ثور؟",
            questionSo = "Yaa la socday Nabi Muxamed ﷺ xilligii Hijrada iyo Godka Thawr?",
            optionsEn = listOf("Umar ibn al-Khattab", "Abu Bakr al-Siddiq", "Ali ibn Abi Talib", "Uthman ibn Affan"),
            optionsAr = listOf("عمر بن الخطاب", "أبو بكر الصديق", "علي بن أبي طالب", "عثمان بن عفان"),
            optionsSo = listOf("Cumar bin Al-Khattaab", "Abu Bakar Al-Siddiiq", "Cali bin Abii Daalib", "Cusmaan bin Caffaan"),
            correctIndices = listOf(1L),
            explanationEn = "Abu Bakr al-Siddiq (RA) accompanied the Prophet ﷺ in Cave Thawr, as referenced in Surah Al-Tawbah 9:40.",
            explanationAr = "رافق أبو بكر الصديق رضي الله عنه النبي ﷺ في غار ثور وفي طريق الهجرة، وخلّد القرآن ذلك في سورة التوبة (٩:٤٠).",
            explanationSo = "Abu Bakar Al-Siddiiq (RC) ayaa la socday Nabiga ﷺ Godka Thawr, sida ku xusan Suuradda Al-Tawbah 9:40.",
            sourceReference = "Surah Al-Tawbah 9:40; Sahih al-Bukhari 3653",
            authenticityGrade = "Quran & Sahih"
        ),
        QuizQuestion(
            id = "q_prophet_4", categoryId = "prophet", level = "intermediate", recommendedLessonId = "les_prophet_2",
            questionEn = "What title was Prophet Muhammad ﷺ known by in Makkah before prophethood?",
            questionAr = "بماذا اشتهر النبي محمد ﷺ بين أهل مكة قبل البعثة؟",
            questionSo = "Magacee ayuu Nabi Muxamed ﷺ caan ku ahaa Makka nabinimada ka hor?",
            optionsEn = listOf("Al-Sadiq al-Amin", "Sayf Allah", "Dhul-Nurayn", "Al-Faruq"),
            optionsAr = listOf("الصادق الأمين", "سيف الله", "ذو النورين", "الفاروق"),
            optionsSo = listOf("Al-Saadiq Al-Amiin", "Sayfullaah", "Dul-Nuurayn", "Al-Faaruuq"),
            correctIndices = listOf(0L),
            explanationEn = "Quraysh called him Al-Sadiq al-Amin (The Truthful, The Trustworthy) because of his integrity.",
            explanationAr = "عُرف ﷺ بين قريش بالصادق الأمين لصدقه وأمانته واستقامته قبل البعثة.",
            explanationSo = "Quraysh waxay ugu yeeri jirtay Al-Saadiq Al-Amiin (Runlowga Aaminka ah).",
            sourceReference = "Sahih al-Bukhari 4770; Ibn Hisham",
            authenticityGrade = "Sahih / Established Seerah"
        ),
        QuizQuestion(
            id = "q_prophet_5", categoryId = "prophet", level = "advanced", recommendedLessonId = "les_prophet_2",
            questionEn = "In which year of the Hijri calendar did the peaceful Opening of Makkah take place?",
            questionAr = "في أي سنة هجرية وقع فتح مكة؟",
            questionSo = "Sanadkee Hijri ah ayay dhacday Furashadii Makka?",
            optionsEn = listOf("2 AH", "5 AH", "8 AH", "10 AH"),
            optionsAr = listOf("٢ هـ", "٥ هـ", "٨ هـ", "١٠ هـ"),
            optionsSo = listOf("2 H", "5 H", "8 H", "10 H"),
            correctIndices = listOf(2L),
            explanationEn = "The Opening of Makkah took place in Ramadan, 8 AH, and the Prophet ﷺ pardoned the people of Makkah.",
            explanationAr = "وقع فتح مكة في شهر رمضان من السنة الثامنة للهجرة (٨ هـ) وشهد عفواً عاماً.",
            explanationSo = "Furashadii Makka waxay dhacday bishii Ramadaan sanadkii 8-aad ee Hijriga.",
            sourceReference = "Sahih al-Bukhari 4276; Al-Rahiq al-Makhtum",
            authenticityGrade = "Sahih (Authentic)"
        ),

        // C. THE PROPHETS (5)
        QuizQuestion(
            id = "q_prophets_1", categoryId = "prophets", level = "beginner", recommendedLessonId = "les_prophets_1",
            questionEn = "How many Prophets and Messengers are mentioned by name in the Holy Quran?",
            questionAr = "كم عدد الأنبياء والرسل المذكورين بأسمائهم في القرآن الكريم؟",
            questionSo = "Imisa Nabi iyo Rasuul ayaa magacooda lagu sheegay Quraanka Kariimka ah?",
            optionsEn = listOf("12 Prophets", "25 Prophets", "40 Prophets", "99 Prophets"),
            optionsAr = listOf("١٢ نبياً", "٢٥ نبياً", "٤٠ نبياً", "٩٩ نبياً"),
            optionsSo = listOf("12 Nabi", "25 Nabi", "40 Nabi", "99 Nabi"),
            correctIndices = listOf(1L),
            explanationEn = "25 Prophets are named in the Quran, though Allah sent many other prophets whose names were not narrated to us (40:78).",
            explanationAr = "ذُكر ٢٥ نبياً ورسولاً بالاسم في القرآن، مع الإيمان بأن الله أرسل رسلاً آخرين لم يُقصوا علينا (غافر ٤٠: ٧٨).",
            explanationSo = "25 Nabi ayaa magacooda lagu xusay Quraanka, inkastoo ay jiraan rasuullo kale oo aan la sheegin (Qaaafir 40:78).",
            sourceReference = "Surah Al-An'am 6:83-86 & Surah Ghafir 40:78",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_prophets_2", categoryId = "prophets", level = "beginner", recommendedLessonId = "les_prophets_1",
            questionEn = "Who are the five Ulu al-'Azm (Messengers of Firm Resolve)?",
            questionAr = "من هم أولو العزم من الرسل الخمسة؟",
            questionSo = "Kuwee weeye shanta Rasuul ee Ulu al-Cazmi?",
            optionsEn = listOf(
                "Nuh, Ibrahim, Musa, Isa, and Muhammad",
                "Adam, Idris, Hud, Salih, and Shu'ayb",
                "Yusuf, Dawud, Sulayman, Yunus, and Ayyub",
                "Ishaq, Ya'qub, Harun, Zakariyya, and Yahya"
            ),
            optionsAr = listOf(
                "نوح وإبراهيم وموسى وعيسى ومحمد عليهم السلام",
                "آدم وإدريس وهود وصالح وشعيب",
                "يوسف وداود وسليمان ويونس وأيوب",
                "إسحاق ويعقوب وهارون وزكريا ويحيى"
            ),
            optionsSo = listOf(
                "Nuux, Ibraahim, Muuse, Ciise, iyo Muxamed (CS)",
                "Aadam, Idriis, Huud, Saalix, iyo Shucayb",
                "Yuusuf, Daa'uud, Suleymaan, Yuunus, iyo Ayuub",
                "Isxaaq, Yacquub, Haaruun, Sakariya, iyo Yaxye"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Scholars agree the five Ulu al-'Azm are Nuh, Ibrahim, Musa, Isa, and Muhammad (peace be upon them), named in Surahs 33:7 and 42:13.",
            explanationAr = "اتفق المفسرون على أن أولي العزم خمسة: نوح وإبراهيم وموسى وعيسى ومحمد عليهم الصلاة والسلام، كما ورد في سورتي الأحزاب والشورى.",
            explanationSo = "Culimadu waxay isku raaceen in shanta Ulu al-Cazmi yihiin Nuux, Ibraahim, Muuse, Ciise iyo Muxamed (CS).",
            sourceReference = "Surah Al-Ahzab 33:7; Surah Al-Shura 42:13; Tafsir Ibn Kathir",
            authenticityGrade = "Quran & Tafsir Consensus"
        ),
        QuizQuestion(
            id = "q_prophets_3", categoryId = "prophets", level = "intermediate", recommendedLessonId = "les_prophets_2",
            questionEn = "Which Prophet was tested with the fire that Allah commanded to become coolness and peace?",
            questionAr = "من النبي الذي أُلقي في النار فأمرها الله أن تكون برداً وسلاماً عليه؟",
            questionSo = "Nabiigee lagu riday dabka ee Alle ku amray inuu u noqdo qabow iyo nabad?",
            optionsEn = listOf("Prophet Ibrahim (AS)", "Prophet Hud (AS)", "Prophet Salih (AS)", "Prophet Yunus (AS)"),
            optionsAr = listOf("إبراهيم عليه السلام", "هود عليه السلام", "صالح عليه السلام", "يونس عليه السلام"),
            optionsSo = listOf("Nabi Ibraahim (CS)", "Nabi Huud (CS)", "Nabi Saalix (CS)", "Nabi Yuunus (CS)"),
            correctIndices = listOf(0L),
            explanationEn = "When his people threw Prophet Ibrahim (AS) into fire, Allah said: 'O fire, be coolness and safety upon Ibrahim' (21:69).",
            explanationAr = "لما ألقى قومه إبراهيم عليه السلام في النار قال الله تعالى: (قُلْنَا يَا نَارُ كُونِي بَرْدًا وَسَلَامًا عَلَىٰ إِبْرَاهِيمَ).",
            explanationSo = "Markii qoomkiisu dabka ku rideen Nabi Ibraahim (CS), Alle wuxuu yiri: Dabow qabow iyo nabad u noqo Ibraahim.",
            sourceReference = "Surah Al-Anbiya 21:68-69",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_prophets_4", categoryId = "prophets", level = "intermediate", recommendedLessonId = "les_prophets_2",
            questionEn = "Which Prophet is titled Kalimullah because Allah spoke to him directly?",
            questionAr = "من النبي الملقب بكليم الله لأن الله كلمه تكليماً؟",
            questionSo = "Nabiigee loogu yeeraa Kaliimullaah maadaama Alle si toos ah ula hadlay?",
            optionsEn = listOf("Prophet Dawud (AS)", "Prophet Musa (AS)", "Prophet Sulayman (AS)", "Prophet Isa (AS)"),
            optionsAr = listOf("داود عليه السلام", "موسى عليه السلام", "سليمان عليه السلام", "عيسى عليه السلام"),
            optionsSo = listOf("Nabi Daa'uud (CS)", "Nabi Muuse (CS)", "Nabi Suleymaan (CS)", "Nabi Ciise (CS)"),
            correctIndices = listOf(1L),
            explanationEn = "Surah Al-Nisa 4:164 states clearly: 'And Allah spoke to Musa with [direct] speech.'",
            explanationAr = "قال الله تعالى في سورة النساء (٤: ١٦٤): (وَكَلَّمَ اللَّهُ مُوسَىٰ تَكْلِيمًا).",
            explanationSo = "Suuradda Al-Nisaa 4:164 waxay si cad u sheegtay in Alle la hadlay Nabi Muuse (CS).",
            sourceReference = "Surah Al-Nisa 4:164",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_prophets_5", categoryId = "prophets", level = "advanced", recommendedLessonId = "les_prophets_2",
            questionEn = "What was the famous supplication of Prophet Yunus (AS) from inside the whale?",
            questionAr = "ما الدعاء الذي نادى به يونس عليه السلام ربه في بطن الحوت؟",
            questionSo = "Maxay ahayd ducadii Nabi Yuunus (CS) ee uu ku duceystay caloosha nibiriga?",
            optionsEn = listOf(
                "La ilaha illa Anta subhanaka inni kuntu min al-zalimin",
                "Rabbana atina fid-dunya hasanah",
                "Rabbi ishrah li sadri",
                "Hasbunallahu wa ni'mal wakil"
            ),
            optionsAr = listOf(
                "لا إله إلا أنت سبحانك إني كنت من الظالمين",
                "ربنا آتنا في الدنيا حسنة",
                "رب اشرح لي صدري",
                "حسبنا الله ونعم الوكيل"
            ),
            optionsSo = listOf(
                "Laa ilaaha illaa Anta subxaanaka innii kuntu minal-daalimiin",
                "Rabbanaa aatinaa fid-dunyaa xasanah",
                "Rabbi ishrax lii sadrii",
                "Xasbunallaahu wa nicmal wakiil"
            ),
            correctIndices = listOf(0L),
            explanationEn = "He called out in the layers of darkness acknowledging Allah's perfection and seeking forgiveness (21:87).",
            explanationAr = "نادى في الظلمات: (لَّا إِلَٰهَ إِلَّا أَنتَ سُبْحَانَكَ إِنِّي كُنتُ مِنَ الظَّالِمِينَ) فاستجاب الله له ونجاه.",
            explanationSo = "Wuxuu ku dhawaaqay: Laa ilaaha illaa Anta subxaanaka innii kuntu minal-daalimiin (Al-Anbiya 21:87).",
            sourceReference = "Surah Al-Anbiya 21:87; Jami' al-Tirmidhi 3505 (Sahih)",
            authenticityGrade = "Quran & Sahih"
        ),

        // D. FIVE PILLARS OF ISLAM (5)
        QuizQuestion(
            id = "q_pillars_1", categoryId = "pillars", level = "beginner", recommendedLessonId = "les_pillars_1",
            questionEn = "Which is the first and foundational Pillar of Islam?",
            questionAr = "ما الركن الأول والأساس من أركان الإسلام؟",
            questionSo = "Waa kee tiirka koowaad ee ugu horreeya shanta tiir ee Islaamka?",
            optionsEn = listOf("Salah (Prayer)", "Shahada (Testimony of Faith)", "Zakah (Charity)", "Sawm (Fasting)"),
            optionsAr = listOf("إقام الصلاة", "الشهادتان", "إيتاء الزكاة", "صوم رمضان"),
            optionsSo = listOf("Salaadda", "Shahaadada", "Zakada", "Soonka"),
            correctIndices = listOf(1L),
            explanationEn = "The Shahada—testifying that none is worthy of worship except Allah and Muhammad ﷺ is His Messenger—comes first.",
            explanationAr = "أول أركان الإسلام شهادة أن لا إله إلا الله وأن محمداً رسول الله.",
            explanationSo = "Shahaadada (qiridda tawxiidka iyo risaalada Nabiga ﷺ) waa tiirka koowaad.",
            sourceReference = "Sahih al-Bukhari 8 / Sahih Muslim 16",
            authenticityGrade = "Muttafaqun Alayh (Agreed Upon)"
        ),
        QuizQuestion(
            id = "q_pillars_2", categoryId = "pillars", level = "beginner", recommendedLessonId = "les_pillars_1",
            questionEn = "How many obligatory daily prayers (Salah) are prescribed for Muslims?",
            questionAr = "كم عدد الصلوات المفروضة على المسلم في اليوم والليلة؟",
            questionSo = "Imisa salaadood oo waajib ah ayuu Muslimku tukadaa maalin iyo habeen kasta?",
            optionsEn = listOf("Three prayers", "Five prayers", "Seven prayers", "Two prayers"),
            optionsAr = listOf("ثلاث صلوات", "خمس صلوات", "سبع صلوات", "صلاتان"),
            optionsSo = listOf("Saddex salaadood", "Shan salaadood", "Toddoba salaadood", "Laba salaadood"),
            correctIndices = listOf(1L),
            explanationEn = "Five daily prayers—Fajr, Dhuhr, Asr, Maghrib, and Isha—were prescribed during Al-Isra wal-Mi'raj.",
            explanationAr = "الصلوات المفروضة خمس في اليوم والليلة: الفجر والظهر والعصر والمغرب والعشاء.",
            explanationSo = "Shanta salaadood ee waajibka ah waa Fajr, Duhur, Casar, Maqrib iyo Cishaa.",
            sourceReference = "Sahih al-Bukhari 349 / Sahih Muslim 162",
            authenticityGrade = "Muttafaqun Alayh (Agreed Upon)"
        ),
        QuizQuestion(
            id = "q_pillars_3", categoryId = "pillars", level = "intermediate", recommendedLessonId = "les_pillars_2",
            questionEn = "What is the standard Zakah rate on monetary savings held above Nisab for one lunar year?",
            questionAr = "ما نسبة الزكاة الواجبة في النقود وعروض التجارة إذا بلغت النصاب وحال عليها الحول؟",
            questionSo = "Waa imisa boqolkiiba Zakada lacagta gaartay Nisaab ee sanad ka soo wareegay?",
            optionsEn = listOf("1.5%", "2.5%", "5%", "10%"),
            optionsAr = listOf("١.٥٪", "٢.٥٪", "٥٪", "١٠٪"),
            optionsSo = listOf("1.5%", "2.5%", "5%", "10%"),
            correctIndices = listOf(1L),
            explanationEn = "Monetary wealth and trade inventory above Nisab for a full lunar year are subject to 2.5% (one-fortieth) Zakah.",
            explanationAr = "تجب في النقود وعروض التجارة ربع العشر أي ٢.٥٪ بعد بلوغ النصاب وحولان الحول.",
            explanationSo = "Lacagta iyo badeecadda ganacsiga waxaa laga bixiyaa 2.5% (rubuc-cushur) marka ay gaaraan Nisaab oo sanad ka soo wareego.",
            sourceReference = "Sahih al-Bukhari 1454; Sunan Abi Dawud 1573 (Sahih)",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_pillars_4", categoryId = "pillars", level = "intermediate", recommendedLessonId = "les_pillars_2",
            questionEn = "When is Hajj obligatory upon a Muslim?",
            questionAr = "على من يجب الحج في الإسلام؟",
            questionSo = "Goorma ayuu Xajku waajib ku noqdaa qofka Muslimka ah?",
            optionsEn = listOf(
                "Every year regardless of wealth",
                "Once in a lifetime for whoever has financial and physical ability",
                "Only after age 60",
                "Only for residents of Makkah"
            ),
            optionsAr = listOf(
                "كل عام للجميع",
                "مرة واحدة في العمر للمستطيع بدنياً ومالياً",
                "بعد سن الستين فقط",
                "على أهل مكة فقط"
            ),
            optionsSo = listOf(
                "Sanad walba qof kasta",
                "Hal mar nolosha qofkii awood dhaqaale iyo caafimaad leh",
                "60 sano kadib oo keliya",
                "Dadka Makka deggan oo keliya"
            ),
            correctIndices = listOf(1L),
            explanationEn = "Surah Al-Imran 3:97 specifies Hajj for whoever is able to find a way, and Sahih Muslim 1337 clarifies it is once in a lifetime.",
            explanationAr = "قال تعالى: (وَلِلَّهِ عَلَى النَّاسِ حِجُّ الْبَيْتِ مَنِ اسْتَطَاعَ إِلَيْهِ سَبِيلًا) وهو واجب مرة واحدة في العمر.",
            explanationSo = "Quraanku (3:97) wuxuu ku xiray awoodda, Xadiiska Muslim (1337) wuxuuna caddeeyay inuu waajib yahay hal mar nolosha.",
            sourceReference = "Surah Al-Imran 3:97; Sahih Muslim 1337",
            authenticityGrade = "Quran & Sahih"
        ),
        QuizQuestion(
            id = "q_pillars_5", categoryId = "pillars", level = "advanced", recommendedLessonId = "les_pillars_2",
            questionEn = "Which rite did Prophet Muhammad ﷺ call the essence of Hajj ('Al-Hajj Arafah')?",
            questionAr = "ما النسك الذي قال عنه النبي ﷺ: الحج عرفة؟",
            questionSo = "Cibaadadee Xajka ka mid ah ayuu Nabigu ﷺ ku sheegay inay tahay laf-dhabarka Xajka?",
            optionsEn = listOf("Drinking Zamzam", "Standing at Arafah on 9 Dhul-Hijjah", "Shaving the head", "Tawaf al-Qudum"),
            optionsAr = listOf("شرب ماء زمزم", "الوقوف بعرفة يوم التاسع من ذي الحجة", "الحلق أو التقصير", "طواف القدوم"),
            optionsSo = listOf("Cabidda Zamzamka", "Istaagga Carafaat 9-ka Dul-Xijjah", "Xiiridda madaxa", "Dawaafka Quduumka"),
            correctIndices = listOf(1L),
            explanationEn = "Missing the standing at Arafah invalidates Hajj for that year because the Prophet ﷺ declared: 'Hajj is Arafah.'",
            explanationAr = "الوقوف بعرفة ركن الحج الأعظم الذي لا يصح الحج بفواته لقوله ﷺ: (الحج عرفة).",
            explanationSo = "Istaagga Carafaat waa tiirka ugu weyn ee Xajka; haddii la waayo Xajku ma ansaxmo.",
            sourceReference = "Jami' al-Tirmidhi 889; Sunan al-Nasa'i 3016 (Sahih)",
            authenticityGrade = "Sahih (Authentic)"
        ),

        // E. IMAN & AQEEDAH (5)
        QuizQuestion(
            id = "q_aqeedah_1", categoryId = "aqeedah", level = "beginner", recommendedLessonId = "les_aqeedah_1",
            questionEn = "How many Pillars of Iman (Faith) did Prophet Muhammad ﷺ teach in the Hadith of Jibril?",
            questionAr = "كم عدد أركان الإيمان الواردة في حديث جبريل عليه السلام؟",
            questionSo = "Imisa tiir ayuu ka kooban yahay Iimaanku sida ku cad Xadiiskii Jibriil?",
            optionsEn = listOf("Four", "Five", "Six", "Seven"),
            optionsAr = listOf("أربعة", "خمسة", "ستة", "سبعة"),
            optionsSo = listOf("Afar", "Shan", "Lix", "Toddoba"),
            correctIndices = listOf(2L),
            explanationEn = "The six pillars are belief in Allah, His Angels, His Books, His Messengers, the Last Day, and Divine Decree (Qadr).",
            explanationAr = "أركان الإيمان ستة: الإيمان بالله وملائكته وكتبه ورسله واليوم الآخر والقدر خيره وشره.",
            explanationSo = "Lixda tiir waa: Alle, Malaa'igta, Kutubta, Rasuullada, Maalinta Aakhiro iyo Qadarka.",
            sourceReference = "Sahih Muslim 8",
            authenticityGrade = "Sahih (Authentic)"
        ),
        QuizQuestion(
            id = "q_aqeedah_2", categoryId = "aqeedah", level = "beginner", recommendedLessonId = "les_aqeedah_2",
            questionEn = "Which Angel was entrusted with delivering divine revelation (Wahy) to the Prophets?",
            questionAr = "من الملك الموكل بتبليغ الوحي إلى الأنبياء؟",
            questionSo = "Malagee loo xilsaaray gaarsiinta waxyiga Nabiyada?",
            optionsEn = listOf("Mika'il (AS)", "Jibril (AS)", "Israfil (AS)", "Malik (AS)"),
            optionsAr = listOf("ميكائيل عليه السلام", "جبريل عليه السلام", "إسرافيل عليه السلام", "مالك عليه السلام"),
            optionsSo = listOf("Miikaa'iil (CS)", "Jibriil (CS)", "Israafiil (CS)", "Maalik (CS)"),
            correctIndices = listOf(1L),
            explanationEn = "Angel Jibril (Ruh al-Qudus / Al-Ruh al-Amin) brought Allah's revelation to the Prophets.",
            explanationAr = "جبريل عليه السلام (الروح الأمين) هو الملك الموكل بالوحي من الله إلى أنبيائه.",
            explanationSo = "Malag Jibriil (CS) ayaa waxyiga ka keeni jiray xagga Alle una geyn jiray Nabiyada.",
            sourceReference = "Surah Al-Baqarah 2:97; Surah Al-Shu'ara 26:193",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_aqeedah_3", categoryId = "aqeedah", level = "intermediate", recommendedLessonId = "les_aqeedah_1",
            questionEn = "Which revealed scriptures are explicitly named in the Quran? (Select all that apply)",
            questionAr = "ما الكتب السماوية المنصوص على اسمها في القرآن؟ (يمكن اختيار أكثر من إجابة)",
            questionSo = "Kutubtee magacooda si cad loogu sheegay Quraanka? (Waxaad dooran kartaa in ka badan hal)",
            optionsEn = listOf("Tawrat", "Zabur", "Injil", "Muwatta"),
            optionsAr = listOf("التوراة", "الزبور", "الإنجيل", "الموطأ"),
            optionsSo = listOf("Tawraad", "Sabuur", "Injiil", "Muwadda"),
            correctIndices = listOf(0L, 1L, 2L),
            multiSelect = true,
            explanationEn = "Tawrat (to Musa), Zabur (to Dawud), and Injil (to Isa) are explicitly named in the Quran alongside the Scrolls of Ibrahim and Musa, and the Quran itself. Muwatta is Imam Malik's Hadith compilation.",
            explanationAr = "التوراة والزبور والإنجيل من الكتب السماوية المذكورة في القرآن الكريم، أما الموطأ فهو كتاب حديث للإمام مالك.",
            explanationSo = "Tawraad, Sabuur iyo Injiil waa kutub samaawi ah oo Quraanka ku xusan; Muwadda waa kitaab xadiis oo uu qoray Imaam Maalik.",
            sourceReference = "Surah Al-Nisa 4:163; Surah Al-Ma'idah 5:44-48",
            authenticityGrade = "Quranic Text"
        ),
        QuizQuestion(
            id = "q_aqeedah_4", categoryId = "aqeedah", level = "intermediate", recommendedLessonId = "les_aqeedah_2",
            questionEn = "What is the correct Islamic view regarding human responsibility and Divine Decree (Al-Qadr)?",
            questionAr = "ما العقيدة الصحيحة في الجمع بين الإيمان بالقدر ومسؤولية الإنسان؟",
            questionSo = "Maxay tahay caqiidada saxda ah ee ku saabsan Qadarka iyo masuuliyadda aadanaha?",
            optionsEn = listOf(
                "Humans have zero choice and cannot be held accountable",
                "Allah has eternal knowledge and will, while humans have genuine choice and accountability",
                "Allah does not know future human deeds until they happen",
                "Effort is unnecessary if everything is written"
            ),
            optionsAr = listOf(
                "الإنسان مجبور لا اختيار له مطلقاً",
                "لله العلم والمشيئة الكاملة، وللعبد إرادة واختيار يُحاسب عليهما",
                "الله لا يعلم الأفعال إلا بعد وقوعها",
                "لا حاجة للأخذ بالأسباب"
            ),
            optionsSo = listOf(
                "Aadanuhu ma laha wax doorasho ah haba yaraatee",
                "Alle wuxuu leeyahay cilmi iyo doonis dhammaystiran, aadanuhuna wuxuu leeyahay ikhtiyaar uu ku xisaabtamo",
                "Alle ma oga waxa iman doona ilaa ay dhacaan",
                "Dadaal looma baahna maadaama wax walba qoran yihiin"
            ),
            correctIndices = listOf(1L),
            explanationEn = "Mainstream Sunni creed affirms both Allah's all-encompassing Qadr and real human free choice and responsibility, as taught in Surah 81:28-29 and Sahih Muslim 2647.",
            explanationAr = "أهل السنة يثبتون علم الله وقدره الشامل، مع إثبات مشيئة العبد واختياره ومسؤوليته، والأمر بالأخذ بالأسباب.",
            explanationSo = "Caqiidada saxda ahi waxay rumeysan tahay Qadarka Alle iyo in addoonku leeyahay doonis iyo ikhtiyaar loo xisaabin doono.",
            sourceReference = "Surah Al-Takwir 81:28-29; Sahih Muslim 2647",
            authenticityGrade = "Quran & Sahih"
        ),
        QuizQuestion(
            id = "q_aqeedah_5", categoryId = "aqeedah", level = "advanced", recommendedLessonId = "les_aqeedah_2",
            questionEn = "How long before creating the heavens and the earth did Allah decree the measures of creation?",
            questionAr = "قبل خلق السماوات والأرض بكم سنة كتب الله مقادير الخلائق؟",
            questionSo = "Intee sano ka hor abuurista samooyinka iyo dhulka ayuu Alle qoray qadarka uunka?",
            optionsEn = listOf("1,000 years", "10,000 years", "50,000 years", "100,000 years"),
            optionsAr = listOf("ألف سنة", "عشرة آلاف سنة", "خمسين ألف سنة", "مئة ألف سنة"),
            optionsSo = listOf("1,000 sano", "10,000 sano", "50,000 sano", "100,000 sano"),
            correctIndices = listOf(2L),
            explanationEn = "In Sahih Muslim 2653, the Prophet ﷺ said Allah wrote the decrees of creation 50,000 years before creating the heavens and the earth.",
            explanationAr = "في صحيح مسلم (٢٦٥٣) قال ﷺ: (كَتَبَ اللَّهُ مَقَادِيرَ الْخَلَائِقِ قَبْلَ أَنْ يَخْلُقَ السَّمَاوَاتِ وَالْأَرْضَ بِخَمْسِينَ أَلْفَ سَنَةٍ).",
            explanationSo = "Saxiix Muslim (2653) Nabigu ﷺ wuxuu sheegay in Alle qoray qadarka 50,000 sano ka hor abuurista samooyinka iyo dhulka.",
            sourceReference = "Sahih Muslim 2653",
            authenticityGrade = "Sahih (Authentic)"
        ),

        // F. HADITH (5)
        QuizQuestion(
            id = "q_hadith_1", categoryId = "hadith", level = "beginner", recommendedLessonId = "les_hadith_1",
            questionEn = "Which two Hadith books are universally regarded by Sunni scholars as the most authentic after the Quran?",
            questionAr = "ما أصح كتابين عند علماء السنة بعد كتاب الله تعالى؟",
            questionSo = "Labadee kitaab ee Xadiiska ah ayaa ugu saxiixsan Quraanka kadib?",
            optionsEn = listOf(
                "Sahih al-Bukhari and Sahih Muslim",
                "Sunan Ibn Majah and Musnad Ahmad",
                "Al-Mu'jam al-Kabir and Sunan al-Daraqutni",
                "Riyad al-Salihin and Bulugh al-Maram"
            ),
            optionsAr = listOf(
                "صحيح البخاري وصحيح مسلم",
                "سنن ابن ماجه ومسند أحمد",
                "المعجم الكبير وسنن الدارقطني",
                "رياض الصالحين وبلوغ المرام"
            ),
            optionsSo = listOf(
                "Saxiixul Bukhaari iyo Saxiix Muslim",
                "Sunan Ibnu Maajah iyo Musnad Axmed",
                "Al-Mucjam Al-Kabiir iyo Daaraqutni",
                "Riyaadus Saalixiin iyo Buluughul Maraam"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Sahih al-Bukhari and Sahih Muslim are known as Al-Sahihan (The Two Sahihs) for their stringent authentication standards.",
            explanationAr = "صحيح البخاري وصحيح مسلم هما الصحيحان، وأجمع العلماء على تلقي ما اتفقا عليه بالقبول.",
            explanationSo = "Saxiixul Bukhaari iyo Saxiix Muslim waxaa loo yaqaan Saxiixayn waana kuwa ugu darajo sarreeya.",
            sourceReference = "Muqaddimah Ibn al-Salah",
            authenticityGrade = "Scholarly Consensus"
        ),
        QuizQuestion(
            id = "q_hadith_2", categoryId = "hadith", level = "beginner", recommendedLessonId = "les_hadith_1",
            questionEn = "What do the terms Isnad and Matn refer to in Hadith sciences?",
            questionAr = "إلامَ يشير مصطلحا (السند) و(المتن) في علم الحديث؟",
            questionSo = "Maxay ka dhigan yihiin ereyada Isnaad iyo Matn ee cilmiga Xadiiska?",
            optionsEn = listOf(
                "Isnad is the chain of narrators; Matn is the text of the Hadith",
                "Isnad is the chapter title; Matn is the book cover",
                "Isnad is a weak Hadith; Matn is a strong Hadith",
                "Isnad is Tafsir; Matn is Fiqh"
            ),
            optionsAr = listOf(
                "السند سلسلة الرواة، والمتن نص الحديث",
                "السند عنوان الباب، والمتن الغلاف",
                "السند حديث ضعيف، والمتن حديث صحيح",
                "السند تفسير، والمتن فقه"
            ),
            optionsSo = listOf(
                "Isnaadku waa silsiladda weriyayaasha; Matn-kuna waa qoraalka xadiiska",
                "Isnaadku waa cinwaanka; Matn-kuna waa jaldiga",
                "Isnaadku waa xadiis daciif ah; Matn-kuna waa saxiix",
                "Isnaadku waa tafsiir; Matn-kuna waa fiqhi"
            ),
            correctIndices = listOf(0L),
            explanationEn = "Every Hadith has an Isnad (chain of transmission back to the Prophet ﷺ) and a Matn (the reported wording/content).",
            explanationAr = "السند هو سلسلة الرجال الموصلة للمتن، والمتن هو ما ينتهي إليه السند من الكلام.",
            explanationSo = "Xadiis kasta wuxuu ka kooban yahay silsiladda weriyayaasha (Isnaad) iyo hadalka la weriyay (Matn).",
            sourceReference = "Nukhbat al-Fikar (Ibn Hajar al-Asqalani)",
            authenticityGrade = "Standard Hadith Terminology"
        ),
        QuizQuestion(
            id = "q_hadith_3", categoryId = "hadith", level = "intermediate", recommendedLessonId = "les_hadith_2",
            questionEn = "What does the term 'Mawdu' mean in Hadith classification?",
            questionAr = "ما معنى وصف الحديث بأنه (موضوع)؟",
            questionSo = "Maxaa loola jeedaa marka la yiraahdo xadiisku waa 'Mawduuc'?",
            optionsEn = listOf(
                "Mass-transmitted authentic Hadith",
                "Fabricated narration falsely attributed to the Prophet ﷺ",
                "Hadith narrated by one Companion",
                "Hadith about daily topics"
            ),
            optionsAr = listOf(
                "حديث متواتر صحيح",
                "حديث مكذوب مختلق منسوب زوراً للنبي ﷺ",
                "حديث رواه صحابي واحد",
                "حديث في الآداب فقط"
            ),
            optionsSo = listOf(
                "Xadiis mutawaatir ah oo sugan",
                "Xadiis la been-abuuray oo been loogu tiiriyay Nabiga ﷺ",
                "Xadiis uu weriyay hal saxaabi",
                "Xadiis ka hadlaya mowduucyo guud"
            ),
            correctIndices = listOf(1L),
            explanationEn = "Mawdu' means fabricated. It is strictly prohibited to narrate it as the Prophet's ﷺ words without warning that it is fabricated.",
            explanationAr = "الحديث الموضوع هو المكذوب المختلق على رسول الله ﷺ، ولا تحل روايته إلا لبيان وضعه والتحذير منه.",
            explanationSo = "Mawduuc waa xadiis la been-abuuray. Waa xaaraan in la faafiyo iyadoon la sheegin inuu been-abuur yahay.",
            sourceReference = "Sahih Muslim 3 (Introduction); Tadrib al-Rawi",
            authenticityGrade = "Mutawatir Warning"
        ),
        QuizQuestion(
            id = "q_hadith_4", categoryId = "hadith", level = "intermediate", recommendedLessonId = "les_hadith_1",
            questionEn = "What does 'Muttafaqun Alayh' (Agreed Upon) mean?",
            questionAr = "ما المراد بعبارة (متفق عليه) عند المحدثين؟",
            questionSo = "Maxaa loola jeedaa ereyga 'Muttafaqun Calayh'?",
            optionsEn = listOf(
                "Narrated by both Sahih al-Bukhari and Sahih Muslim",
                "Found in all six books",
                "Narrated by all Companions",
                "A disputed Hadith"
            ),
            optionsAr = listOf(
                "أخرجه البخاري ومسلم في صحيحيهما",
                "موجود في الكتب الستة جميعاً",
                "رواه جميع الصحابة",
                "حديث مختلف في ثبوته"
            ),
            optionsSo = listOf(
                "Waxaa wada weriyay Saxiixul Bukhaari iyo Saxiix Muslim",
                "Wuxuu ku jiraa lixda kitaab oo dhan",
                "Waxaa weriyay dhammaan Saxaabada",
                "Xadiis lagu muransan yahay"
            ),
            correctIndices = listOf(0L),
            explanationEn = "It indicates both Imam al-Bukhari and Imam Muslim recorded that Hadith in their Sahih collections (typically from the same Companion).",
            explanationAr = "يعني أن الإمامين البخاري ومسلماً أخرجا الحديث في صحيحيهما (وغالباً من طريق صحابي واحد).",
            explanationSo = "Waxay ka dhigan tahay in labada imaam ee Bukhaari iyo Muslim ay ku qoreen kutubtooda Saxiixa ah.",
            sourceReference = "Al-Lu'lu' wal-Marjan (Muhammad Fu'ad Abd al-Baqi)",
            authenticityGrade = "Standard Hadith Terminology"
        ),
        QuizQuestion(
            id = "q_hadith_5", categoryId = "hadith", level = "advanced", recommendedLessonId = "les_hadith_2",
            questionEn = "Which condition separates a 'Hasan' Hadith from a 'Sahih' Hadith?",
            questionAr = "ما الفرق الرئيس بين الحديث الصحيح والحديث الحسن؟",
            questionSo = "Maxaa ugu weyn ee kala saara xadiiska Saxiixa ah iyo kan Xasanka ah?",
            optionsEn = listOf(
                "Broken chain of narrators",
                "Slightly lighter precision (Dabt) in one of the upright narrators",
                "Contains a hidden defect ('Illah)",
                "Narrated without mentioning the Companion"
            ),
            optionsAr = listOf(
                "انقطاع السند",
                "خفة ضبط بعض الرواة العدول قليلاً مع سلامة بقية الشروط",
                "وجود علة قادحة",
                "إسقاط الصحابي من السند"
            ),
            optionsSo = listOf(
                "Silsilad go'an",
                "Xifdiga mid ka mid ah weriyayaasha oo wax yar ka khafiifsan darajada Saxiixa",
                "Cillad qarsoon oo ku jirta",
                "Saxaabiga oo laga tegay"
            ),
            correctIndices = listOf(1L),
            explanationEn = "A Hasan li-dhatihi Hadith fulfills all five criteria of Sahih except that a narrator's precision (Dabt) is slightly lighter; it remains accepted as legal proof.",
            explanationAr = "الحديث الحسن لذاته يشارك الصحيح في شروطه الأربعة ويخف ضبط بعض رواته قليلاً، وهو حجة مقبولة عند العلماء.",
            explanationSo = "Xadiiska Xasanka ah wuxuu buuxiyaa shuruudaha Saxiixa marka laga reebo in xifdigu wax yar ka khafiifsan yahay, waana xujo la aqbalo.",
            sourceReference = "Nuzhat al-Nazar (Ibn Hajar al-Asqalani)",
            authenticityGrade = "Recognized Hadith Sciences"
        )
    )
}
