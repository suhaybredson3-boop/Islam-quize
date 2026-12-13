package com.example.data

import com.example.model.IslamicLesson

object SeedCatalogLessonsPart2 {
    val lessons: List<IslamicLesson> = listOf(
        IslamicLesson(
            id = "les_hadith_1", categoryId = "hadith", level = "beginner", orderIndex = 1L,
            titleEn = "Major Hadith Collections: Sahih al-Bukhari & Sahih Muslim",
            titleAr = "أمهات كتب الحديث: الصحيحان والسنن الأربعة",
            titleSo = "Kutubta Ugu Waaweyn ee Xadiiska: Bukhaari & Muslim",
            summaryEn = "Understanding the six canonical Sunni Hadith collections (Al-Kutub al-Sittah).",
            summaryAr = "التعريف بالكتب الستة ومكانة صحيحي البخاري ومسلم في التوثيق.",
            summarySo = "Barashada lixda kitaab ee ugu caansan Xadiiska iyo darajada Bukhaari & Muslim.",
            bodyEn = "Hadith comprises the recorded words, actions, and tacit approvals of Prophet Muhammad ﷺ. Scholars preserved them through rigorous chains of narration (Isnad) and textual verification (Matn). The two most authentic collections are Sahih al-Bukhari (compiled by Imam Muhammad ibn Isma'il al-Bukhari) and Sahih Muslim (compiled by Imam Muslim ibn al-Hajjaj). Together with Sunan Abi Dawud, Jami' al-Tirmidhi, Sunan al-Nasa'i, and Sunan Ibn Majah, they form the Six Major Books (Al-Kutub al-Sittah).",
            bodyAr = "الحديث النبوي هو ما أُثر عن النبي ﷺ من قول أو فعل أو تقرير. وقد صانه المحدثون بعلم الإسناد ونقد المتن. أصح الكتب بعد كتاب الله صحيح البخاري وصحيح مسلم، وتُضم إليهما السنن الأربعة (أبو داود، الترمذي، النسائي، ابن ماجه) لتُعرف بالكتب الستة.",
            bodySo = "Xadiisku waa hadalkii, ficilkii iyo oggolaanshihii Nabi Muxamed ﷺ. Culimada Xadiisku waxay ku ilaaliyeen silsiladda weriyayaasha (Isnaad) iyo hubinta nuxurka (Matn). Labada kitaab ee ugu saxiixsan waa Saxiixul Bukhaari iyo Saxiix Muslim, iyadoo afarta Sunan (Abu Daawuud, Tirmidi, Nasaa'i, Ibnu Maajah) ay ka dhigayaan Lixda Kitaab.",
            quranReference = "Surah Al-Hashr 59:7",
            quranArabic = "وَمَا آتَاكُمُ الرَّسُولُ فَخُذُوهُ وَمَا نَهَاكُمْ عَنْهُ فَانتَهُوا",
            hadithReference = "Jami' al-Tirmidhi 2656",
            hadithGrade = "Hasan Sahih",
            hadithArabic = "نَضَّرَ اللَّهُ امْرَأً سَمِعَ مَقَالَتِي فَوَعَاهَا وَحَفِظَهَا وَبَلَّغَهَا",
            keyFactsEn = listOf(
                "Al-Kutub al-Sittah are the six foundational Sunni Hadith collections.",
                "Muttafaqun Alayh means narrated by both Imam al-Bukhari and Imam Muslim.",
                "Every Hadith has two parts: Isnad (chain) and Matn (text)."
            ),
            keyFactsAr = listOf(
                "الكتب الستة هي المرجع الأساسي في السنة النبوية.",
                "متفق عليه يعني أخرجه البخاري ومسلم معاً.",
                "يتكون الحديث من السند (سلسلة الرواة) والمتن (نص الحديث)."
            ),
            keyFactsSo = listOf(
                "Al-Kutub al-Sittah waa lixda kitaab ee ugu waaweyn Xadiiska.",
                "Muttafaqun Calayh waxay ka dhigan tahay Bukhaari iyo Muslim labaduba way weriyeen.",
                "Xadiis kasta wuxuu leeyahay Isnaad (silsilad) iyo Matn (qoraalka xadiiska)."
            )
        ),
        IslamicLesson(
            id = "les_hadith_2", categoryId = "hadith", level = "intermediate", orderIndex = 2L,
            titleEn = "Hadith Classification: Sahih, Hasan, Da'if & Mawdu'",
            titleAr = "مراتب الحديث: الصحيح والحسن والضعيف والموضوع",
            titleSo = "Darajooyinka Xadiiska: Saxiix, Xasan, Daciif & Mawduuc",
            summaryEn = "How Hadith scholars grade narrations and why fabricated narrations must never be attributed to the Prophet ﷺ.",
            summaryAr = "شروط الحديث الصحيح والتمييز بين المقبول والضعيف والمكذوب.",
            summarySo = "Shuruudaha xadiiska saxiixa ah iyo kala saarista saxiixa, daciifka iyo kan la been-abuuray.",
            bodyEn = "Hadith scholars evaluate every narration using five strict criteria for a Sahih (Authentic) Hadith: (1) continuous chain (Ittisal al-Sanad), (2) uprightness of every narrator ('Adalah), (3) precision of memory/writing (Dabt), (4) absence of hidden contradiction (Shudhudh), and (5) absence of subtle defect ('Illah). A Hasan Hadith meets these criteria with slightly lighter precision. A Da'if (Weak) narration lacks one or more conditions, while Mawdu' is a fabricated narration that is strictly forbidden to attribute to the Prophet ﷺ except to warn against it.",
            bodyAr = "يشترط المحدثون للحديث الصحيح خمسة شروط: اتصال السند، وعدالة الرواة، وضبطهم، وعدم الشذوذ، وعدم العلة. والحديث الحسن هو ما خف ضبط راويه مع توفر بقية الشروط. أما الضعيف فما فقد شرطاً منها، بينما الموضوع هو المكذوب المختلق الذي يحرم روايته إلا لبيان كذبه.",
            bodySo = "Culimada Xadiisku waxay Saxiix ku xiraan shan shuruudood: silsilad xiriirsan, cadaaladda weriyayaasha, xifdi adag, inuusan khilaafin mid ka xoog badan, iyo inuusan lahayn cillad qarsoon. Xasan waa midka xifdigiisu wax yar ka khafiifsan yahay Saxiixa. Daciif waa midka shuruud ka maqan tahay, Mawduucna waa been-abuur xaaraan ah in Nabiga ﷺ loo tiiriyo.",
            quranReference = "Surah Al-Hujurat 49:6",
            quranArabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِن جَاءَكُمْ فَاسِقٌ بِنَبَإٍ فَتَبَيَّنُوا",
            hadithReference = "Sahih Muslim (Introduction / 3)",
            hadithGrade = "Mutawatir (Mass-transmitted)",
            hadithArabic = "مَنْ كَذَبَ عَلَيَّ مُتَعَمِّدًا فَلْيَتَبَوَّأْ مَقْعَدَهُ مِنَ النَّارِ",
            keyFactsEn = listOf(
                "Five criteria define a Sahih Hadith.",
                "Never attribute unverified or fabricated narrations to Prophet Muhammad ﷺ.",
                "Always cite collection name and reference number when sharing Hadith."
            ),
            keyFactsAr = listOf(
                "خمسة شروط تحدد صحة الحديث.",
                "يحرم نسبة الأحاديث المكذوبة أو غير المتثبت منها إلى النبي ﷺ.",
                "يُستحب دائماً ذكر اسم الكتاب ورقم الحديث عند النقل."
            ),
            keyFactsSo = listOf(
                "Shan shuruudood ayaa lagu xaqiijiyaa xadiiska Saxiixa ah.",
                "Waa xaaraan in xadiis been-abuur ah loo tiiriyo Nabiga ﷺ.",
                "Had iyo jeer sheeg magaca kitaabka iyo lambarka xadiiska."
            )
        ),
        IslamicLesson(
            id = "les_fiqh_1", categoryId = "fiqh", level = "beginner", orderIndex = 1L,
            titleEn = "Purification (Taharah): Wudu & Ghusl Essentials",
            titleAr = "الطهارة: فرائض الوضوء والغسل",
            titleSo = "Daahirnimada: Waysada & Qubayska Waajibka ah",
            summaryEn = "The Quranic obligations of Wudu, when Ghusl is required, and respectful notes on Madhhab details.",
            summaryAr = "أركان الوضوء وموجبات الغسل مع الإشارة إلى المسائل الفقهية المعتبرة.",
            summarySo = "Tiirarka waysada, waxyaabaha waajibiya qubayska iyo aragtiyada madaahibta.",
            bodyEn = "Purification (Taharah) is a condition for the validity of Salah. Surah Al-Ma'idah (5:6) outlines the four core Quranic acts of Wudu: washing the face, washing the arms up to and including the elbows, wiping the head, and washing the feet up to and including the ankles—along with intention (Niyyah) and proper sequence (Tartib), about which the four recognized Sunni schools (Hanafi, Maliki, Shafi'i, Hanbali) discuss detailed rulings respectfully. Ghusl (full ritual bath) becomes obligatory after major ritual impurity, menstruation, or postpartum bleeding, requiring water to reach the entire body.",
            bodyAr = "الطهارة شرط لصحة الصلاة. وتذكر سورة المائدة (٥:٦) أربعة أركان قرآنية للوضوء: غسل الوجه، وغسل اليدين إلى المرفقين، ومسح الرأس، وغسل الرجلين إلى الكعبين، مع النية والترتيب والموالاة التي فصّلت فيها المذاهب الفقهية الأربعة باحترام وتنوع معتبر. ويجب الغسل من الجنابة والحيض والنفاس بتعميم الجسد بالماء.",
            bodySo = "Daahirnimadu waa shardi u ah ansaxnimada Salaadda. Suuradda Al-Maa'idah (5:6) waxay sheegaysaa afarta tiir ee waysada: dhaqidda wejiga, dhaqidda gacmaha ilaa xusulka, masaxidda madaxa, iyo dhaqidda cagaha ilaa anqowga. Afarta madhabood ee Sunnadu (Xanafi, Maaliki, Shaafici, Xanbali) waxay ku kala duwan yihiin tafaasiisha qaarkood sida niyadda iyo tartiibka si cilmi ah oo xushmad leh. Qubaysku wuxuu waajibaa janaabada, xaydka iyo dhiigga dhalmada kadib.",
            quranReference = "Surah Al-Ma'idah 5:6",
            quranArabic = "يَا أَيُّهَا الَّذِينَ آمَنُوا إِذَا قُمْتُمْ إِلَى الصَّلَاةِ فَاغْسِلُوا وُجُوهَكُمْ وَأَيْدِيَكُمْ إِلَى الْمَرَافِقِ",
            hadithReference = "Sahih Muslim 224",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "لا تُقْبَلُ صَلَاةٌ بِغَيْرِ طُهُورٍ",
            keyFactsEn = listOf(
                "No Salah is accepted without purification (Sahih Muslim 224).",
                "Schools of jurisprudence agree on the 4 Quranic limbs of Wudu while differing on some Sunnah/sequence classifications.",
                "Tayammum (dry ablution) is a mercy when water is unavailable or harmful."
            ),
            keyFactsAr = listOf(
                "لا تقبل صلاة بغير طهور (صحيح مسلم ٢٢٤).",
                "تتفق المذاهب على أركان الوضوء الأربعة في الآية وتختلف في بعض التفاصيل كالترتيب.",
                "التيمم رخصة مشروعة عند فقد الماء أو العجز عن استعماله."
            ),
            keyFactsSo = listOf(
                "Salaad lama aqbalo daahirnimo la'aan (Saxiix Muslim 224).",
                "Madaahibtu waxay isku raacsan yihiin afarta xubin ee aayaddu sheegtay.",
                "Tayammumku waa rukhsad marka biyo la waayo ama dhib ka imanayo."
            )
        ),
        IslamicLesson(
            id = "les_fiqh_2", categoryId = "fiqh", level = "intermediate", orderIndex = 2L,
            titleEn = "Fiqh of Halal, Haram & Honest Transactions",
            titleAr = "فقه الحلال والحرام والمعاملات المالية",
            titleSo = "Fiqhiga Xalaasha, Xaaraanta & Ganacsiga Xalaasha ah",
            summaryEn = "Core Islamic ethics in trade, prohibition of Riba and deception, and family responsibilities.",
            summaryAr = "ضوابط المعاملات المالية في الإسلام: تحريم الربا والغش وأهمية التراضي والعدل.",
            summarySo = "Anshaxa ganacsiga Islaamka: reebista ribada, khiyaamada iyo ilaalinta xuquuqda qoyska.",
            bodyEn = "In Islamic jurisprudence, the default rule in worldly transactions and contracts is permissibility unless prohibited by clear text. Islam prohibits Riba (usury/interest), Gharar (excessive deceptive uncertainty), fraud, and consuming wealth unjustly. Mutual consent, clear pricing, fulfilling contracts, and honoring family rights (Nafaqah, kindness, and justice) form the ethical pillars of Muslim civic life.",
            bodyAr = "الأصل في المعاملات والعقود الإباحة ما لم يرد دليل على التحريم. وقد حرّم الإسلام الربا والغرر الفاحش والغش وأكل أموال الناس بالباطل، وأمر بالوفاء بالعقود والصدق في البيع والشراء، مع رعاية حقوق الأسرة من النفقة والمعاشرة بالمعروف.",
            bodySo = "Asalka ganacsiga iyo heshiisyada Islaamka waa bannaanida ilaa daliil reebaa yimaado. Islaamku wuxuu xaaraantimeeyay Ribada, Qarrarka (hubanti la'aanta khiyaamada leh), khiyaamada iyo cunista xoolaha dadka si xaqdarro ah. Runta ganacsiga, oofinta ballamaha iyo gudashada masuuliyadda qoysku waa waajibaad.",
            quranReference = "Surah Al-Baqarah 2:275 & Surah Al-Ma'idah 5:1",
            quranArabic = "وَأَحَلَّ اللَّهُ الْبَيْعَ وَحَرَّمَ الرِّبَا",
            hadithReference = "Sahih Muslim 102",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "مَنْ غَشَّ فَلَيْسَ مِنِّي",
            keyFactsEn = listOf(
                "Trade is lawful; Riba (interest/usury) is strictly prohibited.",
                "Deception (Ghish) violates prophetic ethics.",
                "Written documentation of debts is encouraged in Surah Al-Baqarah 2:282."
            ),
            keyFactsAr = listOf(
                "أحل الله البيع وحرم الربا.",
                "الغش في المعاملات منافٍ لأخلاق الإسلام.",
                "يُستحب توثيق الديون والعقود حفظاً للحقوق."
            ),
            keyFactsSo = listOf(
                "Ganacsigu waa xalaal, Ribaduna waa xaaraan cad.",
                "Khiyaamadu way ka soo horjeedaa dhaqanka Nabiga ﷺ.",
                "Qorista deynta iyo heshiisyada waxaa lagu dhiirrigeliyay Al-Baqarah 2:282."
            )
        ),
        IslamicLesson(
            id = "les_seerah_1", categoryId = "seerah", level = "beginner", orderIndex = 1L,
            titleEn = "Early Muslims, Abyssinia Migration & Al-Madinah",
            titleAr = "السابقون الأولون والهجرة إلى الحبشة ثم المدينة",
            titleSo = "Muslimiintii Hore, Hijradii Xabasha & Madiina",
            summaryEn = "How early believers endured persecution in Makkah and sought refuge with King Negus before Madinah.",
            summaryAr = "صبر السابقين الأولين في مكة والهجرة إلى الحبشة عند النجاشي ثم تأسيس مجتمع المدينة.",
            summarySo = "Samirkii Muslimiintii hore, u qaxii Xabasha ee Boqor Najaashi iyo dhisiddii bulshada Madiina.",
            bodyEn = "Among the earliest to embrace Islam were Khadijah bint Khuwaylid, Abu Bakr al-Siddiq, Ali ibn Abi Talib, and Zayd ibn Harithah (may Allah be pleased with them). When persecution intensified in Makkah, the Prophet ﷺ permitted a group of Companions to migrate to Abyssinia (modern Ethiopia/Eritrea region) ruled by the just Christian king Al-Najashi (Negus), where Ja'far ibn Abi Talib recited Surah Maryam before him. Later, the Pledge of Aqabah opened the doors of Yathrib (Al-Madinah al-Munawwarah).",
            bodyAr = "من أوائل من أسلم خديجة بنت خويلد، وأبو بكر الصديق، وعلي بن أبي طالب، وزيد بن حارثة رضي الله عنهم. ولما اشتد الأذى في مكة أذن النبي ﷺ بالهجرة إلى الحبشة حيث الملك العادل النجاشي، وقرأ جعفر بن أبي طالب أمامه من سورة مريم، ثم مهّدت بيعة العقبة للهجرة إلى المدينة المنورة.",
            bodySo = "Dadkii ugu horreeyay ee Islaamka qaatay waxaa ka mid ahaa Khadiija, Abu Bakar, Cali bin Abii Daalib iyo Zayd bin Xaarithah (RC). Markii dhibku ku batay Makka, Nabigu ﷺ wuxuu u oggolaaday koox Saxaabo ah inay u hijroodaan Xabasha (Gobolka Geeska Afrika) oo uu xukumayay Boqor Najaashi oo caddaalad lahaa, halkaas oo Jacfar bin Abii Daalib ku akhriyay Suuradda Maryam. Kadibna Baycadii Caqaba ayaa furtay hijradii Madiina.",
            quranReference = "Surah Al-Tawbah 9:100",
            quranArabic = "وَالسَّابِقُونَ الْأَوَّلُونَ مِنَ الْمُهَاجِرِينَ وَالْأَنصَارِ",
            hadithReference = "Musnad Ahmad 1740 (Ja'far before Negus - Hasan)",
            hadithGrade = "Hasan / Authentic Seerah Report",
            hadithArabic = "إِنَّ بِأَرْضِ الْحَبَشَةِ مَلِكًا لَا يُظْلَمُ عِنْدَهُ أَحَدٌ",
            keyFactsEn = listOf(
                "First migration in Islam was to Abyssinia under King Al-Najashi.",
                "The Horn of Africa shares deep historical ties with the earliest Sahabah.",
                "Muhajirun and Ansar modeled unmatched solidarity in Madinah."
            ),
            keyFactsAr = listOf(
                "أول هجرة في الإسلام كانت إلى أرض الحبشة.",
                "تربط منطقة القرن الأفريقي علاقة تاريخية وثيقة بالصحابة الأوائل.",
                "آخى النبي ﷺ بين المهاجرين والأنصار في المدينة."
            ),
            keyFactsSo = listOf(
                "Hijradii ugu horreysay ee Islaamka waxay ahayd dhulka Xabasha.",
                "Geeska Afrika wuxuu xiriir taariikhi ah oo qoto dheer la leeyahay Saxaabadii hore.",
                "Muhaajiriinta iyo Ansaartu waxay muujiyeen walaaltinimo aan la arag."
            )
        ),
        IslamicLesson(
            id = "les_seerah_2", categoryId = "seerah", level = "intermediate", orderIndex = 2L,
            titleEn = "Al-Khulafa al-Rashidun & Golden Ages of Scholarship",
            titleAr = "الخلفاء الراشدون وإسهامات الحضارة الإسلامية",
            titleSo = "Khulafada Raashidiinta & Ilbaxnimada Islaamka",
            summaryEn = "The 30-year rightly guided caliphate and Islamic contributions to preserving knowledge and science.",
            summaryAr = "عهد الخلفاء الراشدين الأربعة وازدهار العلوم والعمارة في الحضارة الإسلامية.",
            summarySo = "Xilligii afarta Khaliif ee Raashidiinta iyo horumarkii cilmiga ee ilbaxnimada Islaamka.",
            bodyEn = "Following the Prophet's ﷺ passing, leadership passed to the four Rightly Guided Caliphs (Al-Khulafa al-Rashidun): Abu Bakr al-Siddiq (11–13 AH), Umar ibn al-Khattab (13–23 AH), Uthman ibn Affan (23–35 AH), and Ali ibn Abi Talib (35–40 AH). Under their guidance, the Quran was compiled into standardized Mushafs, civic justice expanded, and public administration flourished. Later eras saw centers of learning in Baghdad, Cordoba, Cairo, and Timbuktu pioneer advances in medicine, optics, algebra, astronomy, and preservation of manuscripts.",
            bodyAr = "تولى القيادة بعد النبي ﷺ الخلفاء الراشدون الأربعة: أبو بكر الصديق، وعمر بن الخطاب، وعثمان بن عفان، وعلي بن أبي طالب رضي الله عنهم. في عهدهم جُمع القرآن الكريم ووُحدت المصاحف، وازدهر العدل والمؤسسات. وفي العصور اللاحقة أسهمت حواضر مثل بغداد وقرطبة والقاهرة وتمبكتو في الطب والبصريات والجبر والفلك.",
            bodySo = "Geeridii Nabiga ﷺ kadib waxaa hoggaanka qabtay Afarta Khaliif ee Raashidiinta: Abu Bakar, Cumar, Cusmaan iyo Cali (RC). Xilligoodii waxaa la ururiyay laguna mideeyay Musxafka Quraanka, caddaaladduna way fiday. Xilliyadii dambe magaalooyin sida Baqdaad, Qurtuba, Qaahira iyo Timbuktu waxay hormuud u ahaayeen caafimaadka, xisaabta, xiddigiska iyo qoraallada.",
            quranReference = "Surah Al-Nur 24:55",
            quranArabic = "وَعَدَ اللَّهُ الَّذِينَ آمَنُوا مِنكُمْ وَعَمِلُوا الصَّالِحَاتِ لَيَسْتَخْلِفَنَّهُمْ فِي الْأَرْضِ",
            hadithReference = "Sunan Abi Dawud 4607 / Jami' al-Tirmidhi 2676",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "عَلَيْكُمْ بِسُنَّتِي وَسُنَّةِ الْخُلَفَاءِ الرَّاشِدِينَ الْمَهْدِيِّينَ",
            keyFactsEn = listOf(
                "Abu Bakr initiated compiling the Quran on parchment; Uthman standardized official copies.",
                "Umar established the Hijri calendar and public welfare institutions (Diwan).",
                "Islamic civilization preserved and advanced global medicine, algebra, and optics."
            ),
            keyFactsAr = listOf(
                "جمع أبو بكر القرآن في صحف ونسخ عثمان المصاحف ووزعها.",
                "أرّخ عمر بالتقويم الهجري وأنشأ الدواوين.",
                "أسهمت الحضارة الإسلامية في الطب والجبر والبصريات."
            ),
            keyFactsSo = listOf(
                "Abu Bakar wuxuu ururiyay Quraanka; Cusmaanna wuxuu mideeyay nuqullada rasmiga ah.",
                "Cumar wuxuu dejiyay taariikhda Hijriga iyo hay'adaha bulshada.",
                "Ilbaxnimada Islaamku waxay horumarisay caafimaadka, aljebrada iyo cilmiga aragga."
            )
        ),
        IslamicLesson(
            id = "les_sahabah_1", categoryId = "sahabah", level = "beginner", orderIndex = 1L,
            titleEn = "Abu Bakr, Umar, Uthman & Ali (May Allah Be Pleased With Them)",
            titleAr = "سير الخلفاء الأربعة: أبو بكر وعمر وعثمان وعلي رضي الله عنهم",
            titleSo = "Taariikhda Abu Bakar, Cumar, Cusmaan & Cali (RC)",
            summaryEn = "Distinctive virtues and sacrifices of the four closest Companions and Caliphs.",
            summaryAr = "مناقب الخلفاء الراشدين الأربعة وتضحياتهم في نصرة الإسلام.",
            summarySo = "Fadliga iyo naf-huridda afarta Saxaabi ee ugu dhowaa Nabiga ﷺ.",
            bodyEn = "Abu Bakr al-Siddiq (RA) was the Prophet's ﷺ companion in the Cave during Hijrah and spent his wealth freeing enslaved believers like Bilal. Umar ibn al-Khattab (RA), titled Al-Faruq, strengthened the Muslims publicly and stood as a symbol of justice. Uthman ibn Affan (RA), Dhul-Nurayn, equipped the army of Tabuk and oversaw the unified Mushaf. Ali ibn Abi Talib (RA), raised in the Prophet's household, was renowned for courage, eloquence, and deep knowledge.",
            bodyAr = "أبو بكر الصديق رفيق الغار وأول من أنفق ماله في فداء المستضعفين كبلال. وعمر بن الخطاب الفاروق الذي أعز الله به الإسلام واشتهر بعدله. وعثمان بن عفان ذو النورين الذي جهز جيش العسرة ونسخ المصاحف. وعلي بن أبي طالب ابن عم النبي ﷺ وربيب بيته المشهور بالشجاعة والعلم والقضاء.",
            bodySo = "Abu Bakar Al-Siddiiq (RC) wuxuu ahaa saaxiibkii Godka Thawr xilligii Hijrada wuxuuna xoreeyay addoomo sida Bilaal. Cumar bin Al-Khattaab (RC) oo loo yaqaan Al-Faaruuq wuxuu caan ku ahaa caddaaladda. Cusmaan bin Caffaan (RC) wuxuu qalabeeyay ciidankii Tabuuk wuxuuna mideeyay Musxafka. Cali bin Abii Daalib (RC) wuxuu caan ku ahaa geesinimada iyo cilmiga qoto dheer.",
            quranReference = "Surah Al-Fath 48:29",
            quranArabic = "مُّحَمَّدٌ رَّسُولُ اللَّهِ ۚ وَالَّذِينَ مَعَهُ أَشِدَّاءُ عَلَى الْكُفَّارِ رُحَمَاءُ بَيْنَهُمْ",
            hadithReference = "Jami' al-Tirmidhi 3747",
            hadithGrade = "Hasan Sahih",
            hadithArabic = "أَبُو بَكْرٍ فِي الْجَنَّةِ، وَعُمَرُ فِي الْجَنَّةِ، وَعُثْمَانُ فِي الْجَنَّةِ، وَعَلِيٌّ فِي الْجَنَّةِ...",
            keyFactsEn = listOf(
                "Abu Bakr: Al-Siddiq (The Truthful); companion in Cave Thawr.",
                "Umar: Al-Faruq (Distinguisher between truth and falsehood).",
                "Uthman: Dhul-Nurayn (married two daughters of the Prophet ﷺ)."
            ),
            keyFactsAr = listOf(
                "أبو بكر الصديق: رفيق النبي ﷺ في غار ثور.",
                "عمر الفاروق: اشتهر بالعدل والفصل بين الحق والباطل.",
                "عثمان ذو النورين: تزوج بنتي النبي ﷺ رقية ثم أم كلثوم."
            ),
            keyFactsSo = listOf(
                "Abu Bakar: Al-Siddiiq, saaxiibkii Godka Thawr.",
                "Cumar: Al-Faaruuq, calaamadda caddaaladda.",
                "Cusmaan: Dul-Nuurayn, wuxuu guursaday laba gabdhood oo Nabiga ﷺ dhalay."
            )
        ),
        IslamicLesson(
            id = "les_sahabah_2", categoryId = "sahabah", level = "intermediate", orderIndex = 2L,
            titleEn = "The Ten Promised Paradise & Mothers of the Believers",
            titleAr = "العشرة المبشرون بالجنة وأمهات المؤمنين والصحابة",
            titleSo = "Tobanka Jannada Loogu Bishaareeyay & Hooyooyinka Mu'miniinta",
            summaryEn = "Knowing the Ten Promised Paradise (Al-Asharah al-Mubashsharah) and scholars among the Sahabah.",
            summaryAr = "التعريف بالعشرة المبشرين بالجنة وأبرز الصحابيات والعلماء من الصحابة.",
            summarySo = "Barashada Tobanka Jannada loogu bishaareeyay iyo saxaabada cilmiga ku caan baxday.",
            bodyEn = "In an authentic Hadith (al-Tirmidhi 3747, Abu Dawud 4649), Prophet Muhammad ﷺ named ten Companions promised Paradise in one gathering: Abu Bakr, Umar, Uthman, Ali, Talhah ibn Ubaydillah, al-Zubayr ibn al-Awwam, Abd al-Rahman ibn Awf, Sa'd ibn Abi Waqqas, Sa'id ibn Zayd, and Abu Ubaydah ibn al-Jarrah (RA). Alongside them shone great scholars and women of faith such as A'ishah bint Abi Bakr (narrated over 2,200 Hadiths), Umm Salamah, Bilal ibn Rabah, and Salman al-Farisi.",
            bodyAr = "ذكر النبي ﷺ في حديث واحد عشرةً من الصحابة مبشرين بالجنة: أبو بكر وعمر وعثمان وعلي وطلحة بن عبيد الله والزبير بن العوام وعبد الرحمن بن عوف وسعد بن أبي وقاص وسعيد بن زيد وأبو عبيدة بن الجراح رضي الله عنهم. كما برزت أمهات المؤمنين كعائشة وأم سلمة في رواية العلم والفقه.",
            bodySo = "Xadiis sugan (Tirmidi 3747) Nabiga ﷺ wuxuu ku magacaabay toban Saxaabi oo Jannada loogu bishaareeyay: Abu Bakar, Cumar, Cusmaan, Cali, Dalxa, Subeyr, Cabdiraxmaan bin Cawf, Sacad bin Abii Waqaas, Saciid bin Zayd, iyo Abuu Cubeydah (RC). Sidoo kale waxaa cilmiga ku weynaa Caa'isha bint Abii Bakar iyo Umu Salama.",
            quranReference = "Surah Al-Ahzab 33:6",
            quranArabic = "النَّبِيُّ أَوْلَىٰ بِالْمُؤْمِنِينَ مِنْ أَنفُسِهِمْ ۖ وَأَزْوَاجُهُ أُمَّهَاتُهُمْ",
            hadithReference = "Sunan Abi Dawud 4649 / Jami' al-Tirmidhi 3747",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "أَبُو عُبَيْدَةَ بْنُ الْجَرَّاحِ فِي الْجَنَّةِ",
            keyFactsEn = listOf(
                "All ten were early Muhajirun who sacrificed dearly for Islam.",
                "Abu Ubaydah ibn al-Jarrah was titled Amin hadhihi al-Ummah (Trustworthy of this Ummah).",
                "A'ishah (RA) was one of the foremost jurists and Hadith narrators."
            ),
            keyFactsAr = listOf(
                "العشرة المبشرون جميعهم من السابقين المهاجرين.",
                "لُقّب أبو عبيدة بن الجراح بأمين هذه الأمة.",
                "كانت عائشة رضي الله عنها من كبار فقهاء الصحابة ورواة الحديث."
            ),
            keyFactsSo = listOf(
                "Dhammaan tobankaasi waxay ahaayeen Muhaajiriintii hore.",
                "Abuu Cubeydah waxaa lagu naaneysay Aaminka Ummaddan.",
                "Caa'isha (RC) waxay ahayd mid ka mid ah culimada iyo weriyayaasha ugu waaweyn."
            )
        ),
        IslamicLesson(
            id = "les_manners_1", categoryId = "manners", level = "beginner", orderIndex = 1L,
            titleEn = "Honesty, Respect for Parents & Rights of Neighbors",
            titleAr = "الصدق وبر الوالدين وحقوق الجار",
            titleSo = "Runta, Baarrinimada Waalidka & Xuquuqda Deriska",
            summaryEn = "Daily Islamic character rooted in truthfulness, Birr al-Walidayn, and kindness to neighbors.",
            summaryAr = "أركان الأخلاق الإسلامية اليومية: الصدق، بر الوالدين، والإحسان إلى الجار.",
            summarySo = "Akhlaaqda maalinlaha ah ee Muslimka: run sheegidda, u samo-falidda waalidka iyo deriska.",
            bodyEn = "Good character (Husn al-Khuluq) weighs heaviest on the believer's scale on the Day of Judgment. Islam commands truthfulness even when difficult, honoring parents with gentleness (avoiding even saying 'Uff' to them), and caring for neighbors regardless of background. The Prophet ﷺ taught that whoever believes in Allah and the Last Day must honor their neighbor and speak good or remain silent.",
            bodyAr = "حسن الخلق أثقل شيء في ميزان المؤمن يوم القيامة. وقد أمر الإسلام بالصدق في القول والعمل، وبر الوالدين والرفق بهما والنهي عن قول (أُفٍّ) لهما، وحفظ حقوق الجار؛ قال ﷺ: من كان يؤمن بالله واليوم الآخر فليحسن إلى جاره، وليقل خيراً أو ليصمت.",
            bodySo = "Dhaqanka wanaagsani waa waxa ugu culus miisaanka qiyaamaha. Islaamku wuxuu amraa run sheegidda, u samo-falidda waalidka (iyadoo laga reebay xitaa ereyga 'Uf'), iyo xushmaynta deriska. Nabigu ﷺ wuxuu yiri: Qofkii rumeysan Alle iyo Maalinta Aakhiro ha sharfo deriskiisa, hana ku hadlo kheyr ama ha aamuso.",
            quranReference = "Surah Al-Isra 17:23",
            quranArabic = "فَلَا تَقُل لَّهُمَا أُفٍّ وَلَا تَنْهَرْهُمَا وَقُل لَّهُمَا قَوْلًا كَرِيمًا",
            hadithReference = "Sahih al-Bukhari 6018 / Sahih Muslim 47",
            hadithGrade = "Muttafaqun Alayh (Agreed Upon)",
            hadithArabic = "مَنْ كَانَ يُؤْمِنُ بِاللَّهِ وَالْيَوْمِ الآخِرِ فَلْيُكْرِمْ جَارَهُ",
            keyFactsEn = listOf(
                "Truthfulness leads to righteousness and Paradise (Bukhari 6094).",
                "Kindness to parents ranks directly after worshipping Allah alone.",
                "Harming a neighbor contradicts complete faith."
            ),
            keyFactsAr = listOf(
                "الصدق يهدي إلى البر والبر يهدي إلى الجنة.",
                "بر الوالدين مقرون في القرآن بتوحيد الله.",
                "أذى الجار ينافي كمال الإيمان."
            ),
            keyFactsSo = listOf(
                "Runta waxay ku hagtaa wanaagga iyo Jannada.",
                "U samo-falidda waalidku waxay ku xigtaa cibaadada Alle keliya.",
                "Dhibista derisku way ka soo horjeeddaa dhammaystirka iimaanka."
            )
        ),
        IslamicLesson(
            id = "les_manners_2", categoryId = "manners", level = "intermediate", orderIndex = 2L,
            titleEn = "Morning & Evening Adhkar and Daily Prophetic Duas",
            titleAr = "أذكار الصباح والمساء والأدعية النبوية اليومية",
            titleSo = "Adkaarta Subaxda & Galabta iyo Ducooyinka Maalinlaha ah",
            summaryEn = "Authentic remembrance of Allah that brings serenity, protection, and gratitude each day.",
            summaryAr = "أذكار مأثورة صحيحة تحفظ المسلم وتملأ قلبه طمأنينة وشكرًا.",
            summarySo = "Adkaar sugan oo xoojisa xasiloonida qalbiga, ilaalinta iyo mahadnaqa maalinlaha ah.",
            bodyEn = "Remembrance of Allah (Dhikr) anchors the heart in peace. Authentic morning and evening Adhkar include reciting Ayat al-Kursi (2:255), Al-Mu'awwidhat (Surahs Al-Ikhlas, Al-Falaq, Al-Nas three times), Sayyid al-Istighfar, and 'Bismillahilladhi la yadurru ma'asmihi shay'un'. Daily etiquette also includes saying Bismillah before eating, eating with the right hand, and offering Salam upon entering homes.",
            bodyAr = "ذكر الله يطمئن القلوب ويحفظ المسلم. من أذكار الصباح والمساء الثابتة: آية الكرسي، والمعوذات ثلاثاً، وسيد الاستغفار، وبسم الله الذي لا يضر مع اسمه شيء. ومن الآداب اليومية التسمية قبل الطعام والأكل باليمين وإفشاء السلام.",
            bodySo = "Xuska Alle wuxuu dejiyaa qalbiga. Adkaarta sugan ee subaxda iyo galabta waxaa ka mid ah Aayatul Kursi, saddexda Qul (sadex jeer), Sayidul Istighfaar, iyo Bismillaahil-ladii laa yadurru. Sidoo kale akhlaaqda maalinlaha ah waxaa ka mid ah Bismillaah cunista ka hor iyo faafinta Salaanta.",
            quranReference = "Surah Al-Ra'd 13:28",
            quranArabic = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
            hadithReference = "Sahih al-Bukhari 6306 (Sayyid al-Istighfar)",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ",
            keyFactsEn = listOf(
                "Sayyid al-Istighfar is the master supplication for forgiveness (Bukhari 6306).",
                "Dhikr brings spiritual tranquility and protection.",
                "Reciting Bismillah before meals and Alhamdulillah afterward is Sunnah."
            ),
            keyFactsAr = listOf(
                "سيد الاستغفار من أعظم أذكار الصباح والمساء (البخاري ٦٣٠٦).",
                "الذكر يورث طمأنينة القلب وحفظ الله.",
                "التسمية قبل الأكل والحمد بعده من السنن اليومية."
            ),
            keyFactsSo = listOf(
                "Sayidul Istighfaar waa ducada ugu fadliga badan ee dembi dhaafka.",
                "Xuska Alle wuxuu keenaa xasilooni qalbiga iyo ilaalin.",
                "Bismillaah cunista ka hor iyo Alxamdulillaah kadib waa Sunno."
            )
        ),
        IslamicLesson(
            id = "les_topics_1", categoryId = "topics", level = "beginner", orderIndex = 1L,
            titleEn = "Ramadan, Laylat al-Qadr, Jumu'ah & the Two Eids",
            titleAr = "رمضان وليلة القدر ويوم الجمعة والعيدان",
            titleSo = "Ramadaan, Laylatul Qadri, Jimcaha & Labada Ciidood",
            summaryEn = "Blessed times in the Islamic Hijri calendar and how Muslims celebrate and worship.",
            summaryAr = "فضائل الأزمنة المباركة في التقويم الهجري وآداب الجمعة والعيدين.",
            summarySo = "Waqtiyada barakeysan ee taariikhda Hijriga, Jimcaha iyo labada Ciidood.",
            bodyEn = "The Islamic calendar is a 12-month lunar calendar beginning with Muharram and ending with Dhul-Hijjah. Ramadan (9th month) is the month of Quran and fasting, containing Laylat al-Qadr in the odd nights of the last ten days—better than a thousand months. Friday (Jumu'ah) is the best day of the week, featuring the congregational Khutbah and Surah Al-Kahf. Islam has two joyful annual festivals: Eid al-Fitr (1st Shawwal) and Eid al-Adha (10th Dhul-Hijjah).",
            bodyAr = "التقويم الهجري قمري يتكون من ١٢ شهراً أولها المحرم وآخرها ذو الحجة. ورمضان هو الشهر التاسع وفيه ليلة القدر في العشر الأواخر، وهي خير من ألف شهر. ويوم الجمعة خير يوم طلعت عليه الشمس. وللمسلمين عيدان مشروعان: عيد الفطر (١ شوال) وعيد الأضحى (١٠ ذو الحجة).",
            bodySo = "Taariikhda Hijriga waa 12 bilood oo dayaxa ku xiran, waxayna ka bilaabataa Muxarram kuna dhammaataa Dul-Xijjah. Ramadaan waa bisha 9-aad, tobanka dambe ee habeennada tirada kinsi ahna waxaa ku jirta Laylatul Qadri oo ka kheyr badan kun bilood. Jimcuhu waa maalinta ugu kheyrka badan toddobaadka. Muslimiintu waxay leeyihiin laba Ciid: Ciidul Fitr (1 Shawaal) iyo Ciidul Adxaa (10 Dul-Xijjah).",
            quranReference = "Surah Al-Qadr 97:1-3",
            quranArabic = "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ أَلْفِ شَهْرٍ",
            hadithReference = "Sahih al-Bukhari 2017 & Sahih Muslim 854",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "تَحَرَّوْا لَيْلَةَ الْقَدْرِ فِي الْوِتْرِ مِنَ الْعَشْرِ الأَوَاخِرِ مِنْ رَمَضَانَ",
            keyFactsEn = listOf(
                "Hijri year has 12 lunar months (Muharram to Dhul-Hijjah).",
                "Laylat al-Qadr is sought in the odd nights of Ramadan's last 10 days.",
                "Eid al-Fitr and Eid al-Adha are the two annual Islamic Eids."
            ),
            keyFactsAr = listOf(
                "السنة الهجرية ١٢ شهراً قمرياً من المحرم إلى ذي الحجة.",
                "تُتحرى ليلة القدر في الأوتار من العشر الأواخر من رمضان.",
                "عيدا الإسلام هما عيد الفطر وعيد الأضحى."
            ),
            keyFactsSo = listOf(
                "Sanadka Hijriga waa 12 bilood oo dayaxeed.",
                "Laylatul Qadri waxaa laga raadiyaa habeennada kinsi ah ee tobanka dambe.",
                "Labada Ciidood waa Ciidul Fitr iyo Ciidul Adxaa."
            )
        ),
        IslamicLesson(
            id = "les_topics_2", categoryId = "topics", level = "advanced", orderIndex = 2L,
            titleEn = "Jannah, Jahannam & Signs of the Day of Judgment",
            titleAr = "الجنة والنار وأشراط الساعة الصغرى والكبرى",
            titleSo = "Jannada, Naarta & Calaamadaha Saacadda Qiyaame",
            summaryEn = "Islamic teachings on the Hereafter, balancing hope and awe, and authentic signs of the Hour.",
            summaryAr = "الإيمان بالجنة والنار والتمييز بين العلامات الصغرى والكبرى الثابتة في السنة.",
            summarySo = "Barashada Jannada, Naarta iyo calaamadaha yaryar & waaweyn ee Qiyaamaha sida ku cad Sunnada.",
            bodyEn = "Belief in the Hereafter motivates righteousness, accountability, and hope in Allah's mercy. Paradise (Jannah) holds eternal bliss beyond imagination, whose greatest joy is seeing Allah. Hellfire (Jahannam) is a warning against persistent injustice and disbelief. Concerning the Last Hour, only Allah knows its exact time. Authentic Hadiths describe minor signs (many already witnessed, such as tall buildings by barefoot shepherds) and major signs near the end of time (such as the Dajjal, the return of Isa AS, and the sun rising from the west).",
            bodyAr = "الإيمان بالآخرة يجمع بين الرجاء والخوف؛ فالجنة دار النعيم المقيم وأعظم نعيمها النظر إلى وجه الله، والنار دار العدل والإنذار. ولا يعلم موعد الساعة إلا الله، وقد وردت في السنة الصحيحة أشراط صغرى وأشراط كبرى كظهور الدجال ونزول عيسى عليه السلام وطلوع الشمس من مغربها.",
            bodySo = "Rumaynta Aakhiro waxay mideysaa rajada naxariista Alle iyo ka cabsashada ciqaabtiisa. Jannadu waa hoyga nicmada aan dhammaan, tan ugu weynina waa aragga Alle. Waqtiga rasmiga ah ee Qiyaamaha Alle keliya ayaa og. Axaadiis sugan waxay sheegaan calaamado yaryar iyo kuwo waaweyn sida Dajjaal, soo degista Nabi Ciise (CS) iyo qorraxda oo galbeed ka soo baxda.",
            quranReference = "Surah Luqman 31:34 & Surah Al-Sajdah 32:17",
            quranArabic = "إِنَّ اللَّهَ عِندَهُ عِلْمُ السَّاعَةِ",
            hadithReference = "Sahih Muslim 2901 (Ten Major Signs)",
            hadithGrade = "Sahih (Authentic)",
            hadithArabic = "إِنَّهَا لَنْ تَقُومَ حَتَّى تَرَوْنَ قَبْلَهَا عَشْرَ آيَاتٍ",
            keyFactsEn = listOf(
                "Only Allah knows the exact time of the Day of Judgment.",
                "Never speculate or fix dates for the Hour.",
                "Greatest blessing of Paradise is the Beatific Vision of Allah (Sahih Muslim 181)."
            ),
            keyFactsAr = listOf(
                "علم وقت الساعة مختص بالله وحده.",
                "لا يجوز الجزم بتحديد تواريخ لقيام الساعة.",
                "أعظم نعيم أهل الجنة النظر إلى وجه الله الكريم."
            ),
            keyFactsSo = listOf(
                "Alle keliya ayaa og waqtiga rasmiga ah ee Qiyaamaha.",
                "Lama sheegi karo taariikh go'an oo Qiyaamuhu dhacayo.",
                "Nicmada ugu weyn ee Jannadu waa aragga Alle."
            )
        )
    )
}
