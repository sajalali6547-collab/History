package com.example.data

import com.example.R
import com.example.model.DocumentaryChapter
import com.example.model.DocumentaryParagraph
import com.example.model.InquiryDossier
import com.example.model.InquiryVerdict
import com.example.model.LocalizedText
import com.example.model.ThumbnailPreset
import com.example.model.TimelineMilestone
import com.example.model.YouTubePublishingKit
import com.example.model.YouTubeTitleOption

object DocumentaryRepository {

    val heroArtworkRes: Int = R.drawable.img_hero_netaji_1797230550525

    val chapters: List<DocumentaryChapter> = listOf(
        DocumentaryChapter(
            id = "prologue",
            index = 0,
            chapterCode = LocalizedText("प्रस्तावना", "PROLOGUE"),
            timecodeRange = "0:00 – 0:50",
            startTimestamp = "0:00",
            estimatedDurationSec = 50,
            title = LocalizedText(
                hindi = "18 अगस्त 1945: जब इतिहास थम गया",
                english = "18 August 1945: When History Stood Still"
            ),
            subtitle = LocalizedText(
                hindi = "एक ऐसे महानायक की अनसुलझी अंतिम यात्रा जिसने साम्राज्य को चुनौती दी",
                english = "The unsolved final journey of the leader who challenged an empire"
            ),
            artworkRes = R.drawable.img_hero_netaji_1797230550525,
            keyFact = LocalizedText(
                hindi = "लगभग 8 दशक बाद भी 18 अगस्त 1945 की दोपहर भारत के सबसे बड़े ऐतिहासिक रहस्यों में से एक है।",
                english = "Nearly eight decades later, the afternoon of 18 August 1945 remains one of India's most debated historical mysteries."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p0_1",
                    text = LocalizedText(
                        hindi = "कल्पना कीजिए एक ऐसे व्यक्ति की, जिसने दुनिया के सबसे ताकतवर ब्रिटिश साम्राज्य की आँखों में आँखें डालकर उसे खुली चुनौती दी। जिसने करोड़ों भारतीयों के भीतर आज़ादी की चिंगारी को ज्वालामुखी में बदल दिया।",
                        english = "Imagine a man who looked the world's most powerful British Empire squarely in the eye and challenged its rule—a leader who turned the spark of independence inside millions of Indians into an unstoppable flame."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "स्लो-मोशन आर्काइवल मोंटाज: 1940 के दशक की भीड़, ब्लैक-एंड-व्हाइट समाचार क्लिप्स और हल्का फिल्म ग्रेन।",
                        english = "Slow-motion archival montage: 1940s crowds, monochrome newsreel stills, warm film grain."
                    ),
                    audioCue = LocalizedText(
                        hindi = "धीमा गहरा सेलो ड्रोन और दूर से आती विंटेज रेडियो की झनकार।",
                        english = "Deep slow cello drone layered with distant vintage shortwave radio static."
                    )
                ),
                DocumentaryParagraph(
                    id = "p0_2",
                    text = LocalizedText(
                        hindi = "“तुम मुझे खून दो, मैं तुम्हें आज़ादी दूँगा!” — वे शब्द जो आज भी इतिहास के गलियारों में गूँजते हैं।",
                        english = "“Give me blood, and I will give you freedom!” — words that still echo across history."
                    ),
                    isPullQuote = true,
                    bRollCue = LocalizedText(
                        hindi = "डार्क चारकोल स्क्रीन पर गोल्डन सेरिफ़ टाइपोग्राफी में उद्घोष का एनिमेटेड उभार।",
                        english = "Animated antique-gold serif kinetic typography rising over dark archival texture."
                    ),
                    audioCue = LocalizedText(
                        hindi = "गूंजता हुआ नाटकीय परकशन हिट, फिर दो सेकंड का सन्नाटा।",
                        english = "Resonant orchestral percussion hit followed by a dramatic two-second silence."
                    )
                ),
                DocumentaryParagraph(
                    id = "p0_3",
                    text = LocalizedText(
                        hindi = "लेकिन फिर, अगस्त 1945 में अचानक एक ऐसी खबर आई जिसने पूरे भारत को स्तब्ध कर दिया। खबर थी कि नेताजी सुभाष चंद्र बोस की ताइवान में एक विमान दुर्घटना में मृत्यु हो गई। पर क्या सचमुच उनकी कहानी वहीं खत्म हो गई थी? दशकों तक सवाल, जांच आयोग, गोपनीय फाइलें और रहस्य उनके गायब होने के इर्द-गिर्द घूमते रहे। आज हम चलेंगे नेताजी के उसी रहस्यमयी अंतिम अध्याय की गहराई में।",
                        english = "Then suddenly, in August 1945, shocking news swept across India: Netaji Subhas Chandra Bose had reportedly died in an airplane crash in Taiwan. Yet was that truly the end of his story? For decades, unanswered questions, inquiry commissions, declassified files, and competing theories have surrounded his disappearance. Today, we uncover the full story of Netaji's mysterious final chapter."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "1945 के धुंधले मानचित्र पर ताइपे (ताइहोकू) पर लाल क्रॉसहेयर ज़ूम और गोपनीय फाइलों के पन्ने।",
                        english = "Camera push onto Taihoku (Taipei) on a 1945 sepia map, cutting to stamped archival folders."
                    ),
                    audioCue = LocalizedText(
                        hindi = "सस्पेंसफुल पियानो नोट्स और टाइपराइटर की हल्की ध्वनि।",
                        english = "Suspenseful minor piano notes paired with subtle archival typewriter clicks."
                    )
                )
            )
        ),
        DocumentaryChapter(
            id = "chapter_1",
            index = 1,
            chapterCode = LocalizedText("अध्याय 1", "CHAPTER 1"),
            timecodeRange = "0:50 – 2:05",
            startTimestamp = "0:50",
            estimatedDurationSec = 75,
            title = LocalizedText(
                hindi = "क्रांतिकारी का उदय",
                english = "Rise of the Revolutionary"
            ),
            subtitle = LocalizedText(
                hindi = "कटक के मेधावी छात्र से लेकर ब्रिटिश सत्ता को ललकारने वाले जननायक तक",
                english = "From a brilliant student in Cuttack to a fearless challenger of colonial rule"
            ),
            artworkRes = R.drawable.img_chapter_azad_hind_1797230526618,
            keyFact = LocalizedText(
                hindi = "1920 में आईसीएस परीक्षा में चौथा स्थान पाने के बावजूद सुभाष चंद्र बोस ने 1921 में सेवा से इस्तीफ़ा दे दिया।",
                english = "Despite ranking 4th in the prestigious Indian Civil Services exam in 1920, Bose resigned in 1921 rather than serve British rule."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p1_1",
                    text = LocalizedText(
                        hindi = "सुभाष चंद्र बोस का जन्म 23 जनवरी 1897 को ओडिशा के कटक शहर में एक संपन्न और शिक्षित परिवार में हुआ था। उनके पिता जानकीनाथ बोस एक प्रतिष्ठित वकील थे और माँ प्रभावती दत्त ने उनमें गहरे सांस्कृतिक मूल्य और आत्मसम्मान का बीज बोया।",
                        english = "Subhas Chandra Bose was born on 23 January 1897 in Cuttack, Odisha, into a prominent and educated family. His father, Janakinath Bose, was a respected advocate, while his mother, Prabhavati Dutt, instilled in him deep self-respect and quiet resolve."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "19वीं सदी के अंत के कटक और कोलकाता की सेपिया तस्वीरें, पारंपरिक हवेली और किताबें।",
                        english = "Sepia archival imagery of late-19th-century Cuttack and Calcutta, vintage books and lamp light."
                    ),
                    audioCue = LocalizedText(
                        hindi = "सौम्य सारंगी और हल्का शास्त्रीय बैकग्राउंड स्कोर।",
                        english = "Warm nostalgic sarangi motif with gentle acoustic accompaniment."
                    )
                ),
                DocumentaryParagraph(
                    id = "p1_2",
                    text = LocalizedText(
                        hindi = "बचपन से ही वे असाधारण रूप से मेधावी थे। स्वामी विवेकानंद के विचारों ने उनके मन पर गहरा प्रभाव डाला—उन्हें एहसास हुआ कि व्यक्तिगत सफलता से बड़ा लक्ष्य मातृभूमि की सेवा है। 1920 में उन्होंने इंग्लैंड जाकर प्रतिष्ठित इंडियन सिविल सर्विसेज़ यानी आईसीएस की परीक्षा में चौथा स्थान हासिल किया।",
                        english = "From his youth, he was an extraordinary scholar. Deeply moved by the teachings of Swami Vivekananda, he realized that serving his motherland mattered far more than personal comfort. In 1920, he traveled to England and secured fourth place in the fiercely competitive Indian Civil Services examination."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "कैम्ब्रिज विश्वविद्यालय की पुरानी तस्वीरें, आईसीएस परीक्षा दस्तावेज़ों का क्लोज़-अप।",
                        english = "Archival Cambridge streetscapes transitioning to vintage fountain pen writing on official parchment."
                    ),
                    audioCue = LocalizedText(
                        hindi = "स्थिर और प्रेरणादायक वायलिन धुन।",
                        english = "Steady, rising string melody suggesting ambition and purpose."
                    )
                ),
                DocumentaryParagraph(
                    id = "p1_3",
                    text = LocalizedText(
                        hindi = "लेकिन सुभाष का सपना ब्रिटिश हुकूमत का अफ़सर बनना नहीं था। अप्रैल 1921 में उन्होंने इस शानदार नौकरी से इस्तीफ़ा दे दिया और साफ कह दिया कि वे ऐसे शासन की सेवा नहीं कर सकते जो उनके अपने देश को गुलाम बनाए हुए है। वे भारत लौटे और स्वतंत्रता संग्राम में पूरी तरह कूद पड़े।",
                        english = "Yet Subhas had no desire to spend his life administering British rule. In April 1921, he resigned from the coveted service, declaring he could not serve an empire that kept his own nation in chains. He returned to India and threw himself completely into the freedom struggle."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "इस्तीफ़े के पत्र का विजुअल री-क्रिएशन और भारत लौटते हुए 1920 के दशक के समुद्री जहाज़ का दृश्य।",
                        english = "Visual recreation of a formal resignation letter fading into a 1920s steamship arriving in Bombay."
                    ),
                    audioCue = LocalizedText(
                        hindi = "दिल की धड़कन जैसी मंद ताल जो संकल्प को दर्शाती है।",
                        english = "Measured rhythmic pulse symbolizing decisive commitment."
                    )
                ),
                DocumentaryParagraph(
                    id = "p1_4",
                    text = LocalizedText(
                        hindi = "बार-बार जेल जाने और ब्रिटिश निगरानी के बावजूद उनकी लोकप्रियता आसमान छूने लगी। 1938 में हरिपुरा और 1939 में त्रिपुरी में वे भारतीय राष्ट्रीय कांग्रेस के अध्यक्ष चुने गए। पूर्ण स्वराज के लिए उनके आक्रामक और निर्णायक दृष्टिकोण ने उन्हें युवाओं का सबसे बड़ा आदर्श बना दिया, और बाद में उन्होंने ‘फॉरवर्ड ब्लॉक’ की स्थापना की।",
                        english = "Despite repeated imprisonments and intense British surveillance, his popularity soared. He was elected President of the Indian National Congress in 1938 at Haripura and re-elected in 1939 at Tripuri. His uncompromising demand for immediate, complete independence electrified India's youth, leading him to establish the Forward Bloc."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "हरिपुरा अधिवेशन की ऐतिहासिक झलकियाँ, तिरंगे झंडे और युवाओं के जुलूस।",
                        english = "Archival clips of the Haripura Congress procession, waving flags, and spirited youth gatherings."
                    ),
                    audioCue = LocalizedText(
                        hindi = "ऊर्जावान देशभक्ति ऑर्केस्ट्रा बिल्ड-अप।",
                        english = "Rising heroic orchestral build-up."
                    )
                )
            )
        ),
        DocumentaryChapter(
            id = "chapter_2",
            index = 2,
            chapterCode = LocalizedText("अध्याय 2", "CHAPTER 2"),
            timecodeRange = "2:05 – 3:35",
            startTimestamp = "2:05",
            estimatedDurationSec = 90,
            title = LocalizedText(
                hindi = "महान पलायन और आज़ाद हिंद फ़ौज",
                english = "The Great Escape & Indian National Army"
            ),
            subtitle = LocalizedText(
                hindi = "कोलकाता से बर्लिन, पनडुब्बी से सिंगापुर और ‘दिल्ली चलो’ की ऐतिहासिक हुंकार",
                english = "From Calcutta to Berlin, by submarine to Singapore, and the historic cry of ‘Dilli Chalo’"
            ),
            artworkRes = R.drawable.img_chapter_azad_hind_1797230526618,
            keyFact = LocalizedText(
                hindi = "21 अक्टूबर 1943 को सिंगापुर में नेताजी ने ‘आर्ज़ी हुकूमत-ए-आज़ाद हिंद’ की घोषणा की और रानी झाँसी रेजिमेंट बनाई।",
                english = "On 21 October 1943 in Singapore, Netaji proclaimed the Provisional Government of Free India and formed the all-women Rani of Jhansi Regiment."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p2_1",
                    text = LocalizedText(
                        hindi = "द्वितीय विश्व युद्ध शुरू होते ही अंग्रेजों ने सुभाष चंद्र बोस को कोलकाता के एल्गिन रोड स्थित उनके घर में नज़रबंद कर दिया। लेकिन जनवरी 1941 की एक सर्द रात, वे मौलवी ज़ियाउद्दीन के वेश में कड़े ब्रिटिश पहरे को चकमा देकर निकल भागे। गोमो से पेशावर, काबुल और मॉस्को होते हुए यह ‘महान पलायन’ उन्हें बर्लिन ले गया।",
                        english = "When World War II erupted, British authorities placed Bose under house arrest at his Elgin Road residence in Calcutta. Yet on a freezing night in January 1941, disguised as an insurance inspector named Mohammad Ziauddin, he slipped past armed guards. Crossing Peshawar, Kabul, and Moscow, this legendary ‘Great Escape’ carried him all the way to Berlin."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "एनिमेटेड नक्शा मार्ग: कोलकाता → गोमो → पेशावर → काबुल → मॉस्को → बर्लिन, रात के कोहरे का ओवरले।",
                        english = "Animated sepia map route tracing Calcutta → Gomoh → Peshawar → Kabul → Moscow → Berlin through night mist."
                    ),
                    audioCue = LocalizedText(
                        hindi = "तेज़ चलती ट्रेन की मंद आवाज़ और तनावपूर्ण स्ट्रिंग्स।",
                        english = "Distant vintage locomotive rhythm layered under tense low strings."
                    )
                ),
                DocumentaryParagraph(
                    id = "p2_2",
                    text = LocalizedText(
                        hindi = "जर्मनी में उन्हें पहली बार ‘नेताजी’ के सम्मानजनक नाम से पुकारा गया और उन्होंने ‘आज़ाद हिंद रेडियो’ से भारतीयों को संबोधित किया। लेकिन असली मोर्चा पूर्व में था। 1943 में उन्होंने एक अभूतपूर्व और जानलेवा यात्रा की—पहले जर्मन यू-बोट और फिर खुले समुद्र में जापानी पनडुब्बी में स्थानांतरित होकर वे दक्षिण-पूर्व एशिया पहुँचे।",
                        english = "In Germany, admirers first hailed him as ‘Netaji’—the respected leader—as he broadcast messages to India over Azad Hind Radio. Yet he knew the decisive front lay in the East. In 1943, he undertook an astonishing 90-day voyage—boarding a German U-boat and transferring mid-ocean to a Japanese submarine to reach Southeast Asia."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "विंटेज ब्रास रेडियो माइक्रोफ़ोन, तूफ़ानी हिंद महासागर में पनडुब्बी का सिल्हूट।",
                        english = "Close-up of a brass broadcast microphone dissolving into a dark submarine cutting through stormy ocean swells."
                    ),
                    audioCue = LocalizedText(
                        hindi = "सोनार पिंग, समुद्री लहरों की गड़गड़ाहट और गहरा बैकग्राउंड म्यूज़िक।",
                        english = "Subtle sonar pulse, rolling ocean thunder, and cinematic brass undertone."
                    )
                ),
                DocumentaryParagraph(
                    id = "p2_3",
                    text = LocalizedText(
                        hindi = "सिंगापुर पहुँचकर उन्होंने रास बिहारी बोस से ‘आज़ाद हिंद फ़ौज’ यानी इंडियन नेशनल आर्मी की कमान सँभाली। 21 अक्टूबर 1943 को उन्होंने स्वतंत्र भारत की अस्थायी सरकार—‘आर्ज़ी हुकूमत-ए-आज़ाद हिंद’—की स्थापना की। इसमें पहली बार महिलाओं की लड़ाकू इकाई ‘रानी झाँसी रेजिमेंट’ भी शामिल थी, जो उस दौर में एक क्रांतिकारी कदम था।",
                        english = "Arriving in Singapore, he took command of the Indian National Army—the Azad Hind Fauj—from Rash Behari Bose. On 21 October 1943, he proclaimed the Provisional Government of Free India, complete with its own currency, flag, and the groundbreaking all-women Rani of Jhansi Regiment."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "आज़ाद हिंद फ़ौज की परेड, रानी झाँसी रेजिमेंट और आज़ाद हिंद के ऐतिहासिक टिकट व झंडे।",
                        english = "Archival parade of INA soldiers, marching formation silhouettes, and vintage Azad Hind insignia."
                    ),
                    audioCue = LocalizedText(
                        hindi = "मार्चिंग ड्रम्स की गूँज — ‘कदम कदम बढ़ाए जा’ की लय से प्रेरित।",
                        english = "Crisp military marching snare drums evoking a resolute parade cadence."
                    )
                ),
                DocumentaryParagraph(
                    id = "p2_4",
                    text = LocalizedText(
                        hindi = "बर्मा के मोर्चे पर जब उन्होंने नारा दिया — “दिल्ली चलो!” और “तुम मुझे खून दो, मैं तुम्हें आज़ादी दूँगा!” — तो हजारों सैनिकों और प्रवासी भारतीयों ने अपना सब कुछ न्योछावर कर दिया। 1944 में आईएनए ने मणिपुर के मोइरांग में आज़ाद हिंद का झंडा फहराया और इम्फाल व कोहिमा में भीषण संघर्ष किया। लेकिन 1945 तक युद्ध का पासा पलट चुका था।",
                        english = "When he issued his unforgettable calls—‘Dilli Chalo!’ and ‘Give me blood, and I will give you freedom!’—tens of thousands of soldiers and overseas Indians volunteered everything they owned. In 1944, INA forces hoisted the tricolour at Moirang in Manipur and fought fiercely around Imphal and Kohima. Yet by mid-1945, the tide of the World War had decisively turned."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "मणिपुर की पहाड़ियों के धुंधले दृश्य, इम्फाल-कोहिमा का नक्शा, फिर अगस्त 1945 के अखबार की सुर्खियाँ।",
                        english = "Misty Manipur hills, Imphal-Kohima tactical map overlay, cutting to August 1945 surrender headlines."
                    ),
                    audioCue = LocalizedText(
                        hindi = "युद्ध के नगाड़ों से अचानक शांत और गंभीर मेलोडी में बदलाव।",
                        english = "Intensity drops abruptly from martial percussion into a somber, foreboding chord."
                    )
                )
            )
        ),
        DocumentaryChapter(
            id = "chapter_3",
            index = 3,
            chapterCode = LocalizedText("अध्याय 3", "CHAPTER 3"),
            timecodeRange = "3:35 – 4:55",
            startTimestamp = "3:35",
            estimatedDurationSec = 80,
            title = LocalizedText(
                hindi = "18 अगस्त 1945: ताइहोकू का रहस्यमयी विमान हादसा",
                english = "18 August 1945: The Mysterious Taihoku Crash"
            ),
            subtitle = LocalizedText(
                hindi = "रनवे पर धमाका, अस्पताल के आखिरी घंटे और शुरू होता दशकों लंबा संदेह",
                english = "An explosion after takeoff, final hours in a military hospital, and the birth of an enduring mystery"
            ),
            artworkRes = R.drawable.img_chapter_taiwan_1945_1797230527358,
            keyFact = LocalizedText(
                hindi = "18 अगस्त 1945 को ताइहोकू (वर्तमान ताइपे) एयरफील्ड से उड़ान भरते ही जापानी बॉम्बर विमान दुर्घटनाग्रस्त बताया गया।",
                english = "On 18 August 1945, a Japanese bomber reportedly crashed seconds after takeoff from Taihoku (modern Taipei) airfield."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p3_1",
                    text = LocalizedText(
                        hindi = "अब आता है इस कहानी का सबसे रहस्यमयी अध्याय। 15 अगस्त 1945 को जापान के आत्मसमर्पण के बाद नेताजी ने संघर्ष जारी रखने का फैसला किया। उनका इरादा मंचूरिया के रास्ते सोवियत संघ की ओर जाने का था ताकि भारत की आज़ादी के लिए नया अंतरराष्ट्रीय समर्थन जुटाया जा सके।",
                        english = "Now comes the most enigmatic chapter of all. Following Japan's surrender on 15 August 1945, Netaji refused to abandon India's liberation. His reported plan was to fly north toward Manchuria and seek passage into the Soviet Union to continue the diplomatic and revolutionary struggle."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "साइगॉन से ताइहोकू और मंचूरिया की ओर बढ़ती हुई डॉटेड फ्लाइट लाइन, अंधेरा आसमान।",
                        english = "Dotted flight path animation from Saigon to Taihoku toward Manchuria across a darkened wartime map."
                    ),
                    audioCue = LocalizedText(
                        hindi = "घड़ी की टिक-टिक और धीमी गूँजती बास लाइन।",
                        english = "Slow ticking archival clock mixed with a brooding low bass pulse."
                    )
                ),
                DocumentaryParagraph(
                    id = "p3_2",
                    text = LocalizedText(
                        hindi = "प्रचलित ऐतिहासिक विवरण के अनुसार, 18 अगस्त 1945 को नेताजी अपने सहयोगी कर्नल हबीबुर रहमान के साथ एक जापानी मित्सुबिशी केआई-21 बॉम्बर विमान में सवार हुए। ताइवान के ताइहोकू (आज का ताइपे) हवाई अड्डे पर ईंधन भरने के बाद जैसे ही भारी विमान ने दोपहर में दोबारा उड़ान भरी, कुछ ही सेकंड में एक इंजन का प्रोपेलर टूटने की तेज़ आवाज़ आई और विमान रनवे के पास गिरकर आग के गोले में बदल गया।",
                        english = "According to the widely documented historical account, on 18 August 1945 Netaji boarded an overloaded Japanese Mitsubishi Ki-21 bomber alongside his aide, Colonel Habibur Rahman. After refueling at Taihoku airfield in Japanese-occupied Taiwan, the aircraft lifted off in the early afternoon—only to suffer a violent engine failure seconds later, pitching nose-first near the runway and erupting into flames."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "धुंधले ताइवान एयरफील्ड पर ट्विन-प्रोपेलर विमान का नाटकीय सिल्हूट, लपटों की हल्की नारंगी चमक।",
                        english = "Atmospheric silhouette of a twin-propeller 1945 aircraft on a misty airfield bathed in amber searchlight."
                    ),
                    audioCue = LocalizedText(
                        hindi = "प्रोपेलर इंजन की गड़गड़ाहट, फिर अचानक मद्धम धमाका और कानों में हल्की सीटी।",
                        english = "Vintage twin-propeller roar cutting to a muffled impact and high-frequency cinematic hush."
                    )
                ),
                DocumentaryParagraph(
                    id = "p3_3",
                    text = LocalizedText(
                        hindi = "जापानी डॉक्टरों और कर्नल हबीबुर रहमान के बयानों के मुताबिक, आग की लपटों में घिरे नेताजी को नानमोन मिलिट्री हॉस्पिटल ले जाया गया, जहाँ गंभीर रूप से झुलसने के कारण उसी रात उनका निधन हो गया। बताया गया कि ताइपे में उनका अंतिम संस्कार किया गया और उनकी अस्थियाँ टोक्यो के रेंकोजी मंदिर में सुरक्षित रखी गईं।",
                        english = "Testimonies from Japanese military doctors and Colonel Habibur Rahman stated that Netaji, trapped in fuel-soaked flames, suffered severe third-degree burns and was rushed to Nanmon Military Hospital, where he passed away that night. Reports add that his body was cremated in Taipei and his ashes were later placed at Tokyo's Renkoji Temple."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "विंटेज हॉस्पिटल कॉरिडोर की परछाई और टोक्यो के रेंकोजी मंदिर की शांत छवि।",
                        english = "Quiet shadow-lit hospital corridor fading to a serene dusk silhouette of Tokyo's Renkoji Temple."
                    ),
                    audioCue = LocalizedText(
                        hindi = "करुण पियानो और धीमा वायलिन नोट।",
                        english = "Somber solo piano note held over soft strings."
                    )
                ),
                DocumentaryParagraph(
                    id = "p3_4",
                    text = LocalizedText(
                        hindi = "लेकिन जब यह खबर पाँच दिन बाद 23 अगस्त को जापानी न्यूज़ एजेंसी डोमेई के ज़रिए दुनिया तक पहुँची, तो लाखों भारतीयों—यहाँ तक कि उनके परिवार और कई ब्रिटिश खुफिया अधिकारियों को भी—इस पर यकीन नहीं हुआ। कोई स्पष्ट अंतिम तस्वीर नहीं थी, तारीखों व बयानों में विसंगतियाँ दिखीं, और यहीं से शुरू हुआ भारत का सबसे बड़ा ऐतिहासिक रहस्य।",
                        english = "Yet when Japan's Domei news agency broadcast the report five days later on 23 August, millions of Indians—alongside Bose's own family and even skeptical British intelligence officers—refused to accept it at face value. There was no verifiable photograph of the body, official details contained contradictions, and thus began India's most enduring historical mystery."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "23 अगस्त 1945 के विंटेज रेडियो ब्रॉडकास्ट वेवफॉर्म और ‘CLASSIFIED’ मुहर वाले दस्तावेज़।",
                        english = "Vintage radio broadcast waves fading into red-sealed intelligence files marked with question marks."
                    ),
                    audioCue = LocalizedText(
                        hindi = "रहस्यमयी सिंथ पल्स और धीमी घंटी की गूँज।",
                        english = "Mysterious ambient pulse and faint metallic chime."
                    )
                )
            )
        ),
        DocumentaryChapter(
            id = "chapter_4",
            index = 4,
            chapterCode = LocalizedText("अध्याय 4", "CHAPTER 4"),
            timecodeRange = "4:55 – 6:05",
            startTimestamp = "4:55",
            estimatedDurationSec = 70,
            title = LocalizedText(
                hindi = "सिद्धांत, अफ़वाहें और अनसुलझे सवाल",
                english = "Theories, Rumors & Unanswered Questions"
            ),
            subtitle = LocalizedText(
                hindi = "ताइवान हादसा, सोवियत संघ की थ्योरी या गुमनामी पहचान—सत्य और संदेह के बीच",
                english = "Plane crash, Soviet exile, or hidden identity in India—separating evidence from speculation"
            ),
            artworkRes = R.drawable.img_chapter_taiwan_1945_1797230527358,
            keyFact = LocalizedText(
                hindi = "वैकल्पिक सिद्धांत दशकों तक जनचर्चा में रहे, पर किसी भी वैकल्पिक दावे के पक्ष में निर्णायक ऐतिहासिक प्रमाण सिद्ध नहीं हो सके।",
                english = "Alternative theories captivated public debate for decades, though none have been established by conclusive historical evidence."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p4_1",
                    text = LocalizedText(
                        hindi = "आज़ादी के बाद के दशकों में नेताजी के गायब होने को लेकर कई अलग-अलग सिद्धांत सामने आए। एक वर्ग का दृढ़ विश्वास था कि 18 अगस्त 1945 के विमान हादसे के गवाह—जिनमें कर्नल हबीबुर रहमान और जापानी चिकित्सक शामिल थे—सच्चाई बता रहे थे और युद्ध के अराजक माहौल में दस्तावेज़ों की कमी स्वाभाविक थी।",
                        english = "In the decades after Independence, sharply competing theories emerged. Many historians and eyewitness investigators concluded that the testimonies of Colonel Habibur Rahman and Japanese doctors were fundamentally consistent, arguing that sparse records were inevitable amid the chaos of Japan's sudden surrender."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "अभिलेखागार की मेज़ पर बिखरे हुए गवाही के पन्ने और मैग्निफाइंग ग्लास का स्लो पैन।",
                        english = "Slow pan across aged witness transcripts and a brass magnifying glass on a dark archival desk."
                    ),
                    audioCue = LocalizedText(
                        hindi = "खोजी डॉक्यूमेंट्री स्टाइल का हल्का प्लक्ड स्ट्रिंग्स बैकग्राउंड।",
                        english = "Investigative documentary score with subtle plucked pizzicato strings."
                    )
                ),
                DocumentaryParagraph(
                    id = "p4_2",
                    text = LocalizedText(
                        hindi = "दूसरी तरफ, एक चर्चित थ्योरी कहती थी कि विमान हादसा महज़ एक छलावा था ताकि नेताजी मित्र राष्ट्रों की पकड़ से बचकर सोवियत संघ या मंचूरिया जा सकें। कुछ शोधकर्ताओं ने दावा किया कि उन्हें युद्ध के बाद रूस में बंदी बनाया गया था—हालांकि रूसी अभिलेखागार से इसका कोई प्रमाणित रिकॉर्ड कभी सामने नहीं आया।",
                        english = "A second prominent theory suggested the crash was a staged diversion allowing Netaji to evade Allied capture and cross into Soviet-held Manchuria. Some researchers speculated he was detained in the USSR, though repeated diplomatic inquiries and Russian archives never produced authenticated proof of his presence."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "बर्फीले साइबेरिया/मंचूरिया के पुराने नक्शे और गोपनीय टेलीग्राम की झलक।",
                        english = "Monochrome map extending north into Manchuria and Siberia with faded telegraph ribbons."
                    ),
                    audioCue = LocalizedText(
                        hindi = "सर्द हवा की धीमी ध्वनि और गहरा सस्पेंस टोन।",
                        english = "Subtle cold wind ambiance layered with a low suspenseful tone."
                    )
                ),
                DocumentaryParagraph(
                    id = "p4_3",
                    text = LocalizedText(
                        hindi = "एक और सिद्धांत भारत के भीतर ही गूँजा—दावा किया गया कि नेताजी चुपचाप भारत लौट आए और उत्तर प्रदेश के फ़ैज़ाबाद में ‘गुमनामी बाबा’ या किसी अन्य गुप्त पहचान के तहत जीवन बिताते रहे। यह कहानी जनमानस में बेहद लोकप्रिय हुई, लेकिन बाद की वैज्ञानिक व न्यायिक जांच में इसके पक्ष में कोई ठोस डीएनए या विश्वसनीय ऐतिहासिक प्रमाण स्थापित नहीं हो सका।",
                        english = "Another widely discussed claim arose within India itself—suggesting Netaji survived, quietly returned home, and lived in anonymity under another identity, most famously linked in folklore to ‘Gumnami Baba’ in Faizabad. While emotionally compelling, subsequent forensic and judicial examinations failed to establish reliable historical or DNA evidence confirming this claim."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "फ़ैज़ाबाद के पुराने चश्मे, ट्रंक और अखबार की कतरनों का धुंधला प्रतीकात्मक दृश्य।",
                        english = "Symbolic moody close-up of vintage round spectacles, sealed dossiers, and newspaper clippings."
                    ),
                    audioCue = LocalizedText(
                        hindi = "गंभीर, संतुलित और चिंतनशील बैकग्राउंड स्कोर।",
                        english = "Balanced, reflective documentary underscore."
                    )
                )
            )
        ),
        DocumentaryChapter(
            id = "chapter_5",
            index = 5,
            chapterCode = LocalizedText("अध्याय 5", "CHAPTER 5"),
            timecodeRange = "6:05 – 7:00",
            startTimestamp = "6:05",
            estimatedDurationSec = 55,
            title = LocalizedText(
                hindi = "जांच आयोग और इतिहास क्या कहता है?",
                english = "Official Inquiries: What Does History Say?"
            ),
            subtitle = LocalizedText(
                hindi = "शाहनवाज़ समिति, खोसला आयोग, मुखर्जी आयोग और 2017 का सरकारी रुख",
                english = "Shah Nawaz Committee, Khosla Commission, Mukherjee Commission & the 2017 official stance"
            ),
            artworkRes = R.drawable.img_chapter_archive_legacy_1797230527493,
            keyFact = LocalizedText(
                hindi = "भारत सरकार ने तीन प्रमुख जांचें कराईं—दो ने विमान हादसे की पुष्टि की, जबकि मुखर्जी आयोग ने उस निष्कर्ष पर सवाल उठाए।",
                english = "India instituted three major inquiries: two upheld the plane crash account, while the Mukherjee Commission questioned it."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p5_1",
                    text = LocalizedText(
                        hindi = "इस राष्ट्रीय बहस को सुलझाने के लिए भारत सरकार ने समय-समय पर तीन बड़े जांच आयोग गठित किए। सबसे पहले 1956 में बनी शाहनवाज़ खान समिति और फिर 1970 में न्यायमूर्ति जी. डी. खोसला आयोग—दोनों ने दर्जनों गवाहों की गवाही के बाद इस निष्कर्ष का समर्थन किया कि नेताजी की मृत्यु 18 अगस्त 1945 के ताइहोकू विमान हादसे में हुई थी।",
                        english = "To settle the national debate, the Indian government constituted three formal inquiries over the decades. First came the 1956 Shah Nawaz Committee, followed by the 1970 Justice G. D. Khosla Commission. After interviewing dozens of witnesses across India and Japan, both inquiries upheld the conclusion that Netaji died in the 18 August 1945 Taihoku plane crash."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "स्क्रीन पर दो विभाजित डॉसियर कार्ड: ‘1956 शाहनवाज़ समिति’ और ‘1970 खोसला आयोग’।",
                        english = "Split archival dossier graphics highlighting ‘1956 Shah Nawaz Committee’ and ‘1970 Khosla Commission’."
                    ),
                    audioCue = LocalizedText(
                        hindi = "दस्तावेज़ी ताल और स्पष्ट स्टेप-वाइज़ ट्रांज़िशन साउंड।",
                        english = "Crisp archival page-turn sound and steady rhythmic underscore."
                    )
                ),
                DocumentaryParagraph(
                    id = "p5_2",
                    text = LocalizedText(
                        hindi = "लेकिन 1999 में गठित न्यायमूर्ति मनोज कुमार मुखर्जी आयोग ने 2005 में एक चौंकाने वाली रिपोर्ट दी। ताइवान सरकार से मिले पत्राचार के आधार पर मुखर्जी आयोग ने विमान हादसे के निष्कर्ष पर सवाल उठाया और कहा कि रेंकोजी मंदिर की अस्थियाँ नेताजी की होने का निर्णायक प्रमाण नहीं है। हालांकि, भारत सरकार ने 2006 में मुखर्जी आयोग की इस रिपोर्ट को अस्वीकार कर दिया।",
                        english = "However, the Justice Manoj Kumar Mukherjee Commission, appointed in 1999, delivered a striking twist in 2005. Citing communications from Taiwan indicating no official record of a plane crash on that exact date, the commission questioned the crash conclusion and doubted that the Renkoji Temple ashes belonged to Bose. In 2006, the Government of India rejected the Mukherjee Commission's findings."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "2005 मुखर्जी आयोग की रिपोर्ट पर ‘QUESTIONED’ स्टैम्प और 2015–16 की डीक्लासिफ़ाइड फाइलों के बंडल।",
                        english = "Close-up of stacked inquiry reports with an amber ‘QUESTIONED’ stamp cutting to declassified archive boxes."
                    ),
                    audioCue = LocalizedText(
                        hindi = "हल्का ड्रामेटिक स्ट्रिंग स्वेल्स जो विरोधाभास को रेखांकित करता है।",
                        english = "Subtle dramatic string swell emphasizing the official contradiction."
                    )
                ),
                DocumentaryParagraph(
                    id = "p5_3",
                    text = LocalizedText(
                        hindi = "2015 और 2016 में सरकार ने सैकड़ों गोपनीय फाइलों को सार्वजनिक किया। इसके बाद मई 2017 में गृह मंत्रालय ने एक आरटीआई के जवाब में स्पष्ट किया कि सभी पूर्व जांचों के आधार पर सरकार का आधिकारिक निष्कर्ष यही है कि नेताजी की मृत्यु 18 अगस्त 1945 को ताइवान में विमान दुर्घटना में हुई थी। इसके बावजूद, जनमानस में जिज्ञासा और बहस आज भी जीवित है।",
                        english = "In 2015 and 2016, the government declassified hundreds of previously secret files for public study. Then in May 2017, responding to an RTI inquiry, the Ministry of Home Affairs stated the Indian government's official conclusion that Netaji died in the 18 August 1945 plane crash in Taiwan. Even so, public fascination and debate continue to this day."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "2017 का आधिकारिक विवरण कार्ड और डिजिटल अभिलेखागार में खुलती हुई फाइलें।",
                        english = "Clean 2017 archival timeline graphic transitioning to sunlit dust motes over historical volumes."
                    ),
                    audioCue = LocalizedText(
                        hindi = "तनाव धीरे-धीरे शांत होकर गरिमामय स्वर में बदलता है।",
                        english = "Suspense gradually resolves into a warm, dignified orchestral chord."
                    )
                )
            )
        ),
        DocumentaryChapter(
            id = "epilogue",
            index = 6,
            chapterCode = LocalizedText("उपसंहार", "EPILOGUE"),
            timecodeRange = "7:00 – 7:45",
            startTimestamp = "7:00",
            estimatedDurationSec = 45,
            title = LocalizedText(
                hindi = "अमर विरासत: रहस्य से बड़ा उनका बलिदान",
                english = "The Eternal Legacy: Greater Than Any Mystery"
            ),
            subtitle = LocalizedText(
                hindi = "साहस, संकल्प और देशभक्ति की वह ज्योति जो पीढ़ियों को राह दिखाती रहेगी",
                english = "The flame of courage, resolve, and patriotism that continues to inspire generations"
            ),
            artworkRes = R.drawable.img_chapter_archive_legacy_1797230527493,
            keyFact = LocalizedText(
                hindi = "भारत सरकार ने 23 जनवरी को नेताजी की जयंती को ‘पराक्रम दिवस’ के रूप में मनाने की घोषणा की है।",
                english = "Netaji's birth anniversary on 23 January is commemorated across India as Parakram Diwas—the Day of Valor."
            ),
            paragraphs = listOf(
                DocumentaryParagraph(
                    id = "p6_1",
                    text = LocalizedText(
                        hindi = "शायद नेताजी सुभाष चंद्र बोस की सबसे बड़ी विरासत उनकी अंतिम यात्रा का रहस्य नहीं है। उनकी असली विरासत है वह अदम्य साहस, अटूट संकल्प और निस्वार्थ देशभक्ति, जिसने गुलामी की बेड़ियों में जकड़े एक राष्ट्र को सिर उठाकर जीना सिखाया।",
                        english = "Perhaps the greatest legacy of Netaji Subhas Chandra Bose is not the mystery surrounding his final journey. His true legacy is the fearless courage, unshakable determination, and selfless patriotism that taught a colonized nation to stand tall."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "इंडिया गेट पर नेताजी की भव्य प्रतिमा, सुनहरी शाम की रोशनी में लहराता तिरंगा।",
                        english = "Golden-hour silhouette of India Gate memorial light and a slow-motion tricolour catching the breeze."
                    ),
                    audioCue = LocalizedText(
                        hindi = "भव्य, भावुक और गौरवशाली सिम्फनी क्लाइमैक्स।",
                        english = "Sweeping, emotional, dignified orchestral swell."
                    )
                ),
                DocumentaryParagraph(
                    id = "p6_2",
                    text = LocalizedText(
                        hindi = "उनकी कहानी हमें याद दिलाती है कि आज़ादी किसी एक दिन या एक व्यक्ति से नहीं मिली—यह अनगिनत बलिदानों, संघर्षों और अदम्य हौसलों की देन है। उनके गायब होने से जुड़े सवाल इतिहासकारों को भले ही हमेशा आकर्षित करते रहें, लेकिन भारत की स्वतंत्रता में उनका योगदान युगों-युगों तक अमर रहेगा।",
                        english = "His story reminds us that freedom was never won overnight or by a single hand—it was forged through the sacrifices of countless brave souls. Questions around 1945 may always fascinate historians, yet Netaji's contribution to India's independence will never be forgotten."
                    ),
                    bRollCue = LocalizedText(
                        hindi = "अमर ज्योति की सुनहरी लौ पर स्लो ज़ूम-आउट, स्क्रीन के किनारे हल्का विंटेज फ्रेम।",
                        english = "Slow pull-back from an eternal golden flame against dark obsidian canvas."
                    ),
                    audioCue = LocalizedText(
                        hindi = "धीरे-धीरे शांत होता हुआ गौरवशाली समापन स्वर।",
                        english = "Warm resolving strings fading gently into silence."
                    )
                ),
                DocumentaryParagraph(
                    id = "p6_3",
                    text = LocalizedText(
                        hindi = "जय हिंद!",
                        english = "Jai Hind!"
                    ),
                    isPullQuote = true,
                    bRollCue = LocalizedText(
                        hindi = "डार्क चारकोल स्क्रीन पर गोल्डन अक्षरों में ‘जय हिंद!’ — 3 सेकंड होल्ड, फिर सब्सक्राइब/कमेंट एंड-स्क्रीन।",
                        english = "Bold antique-gold ‘Jai Hind!’ end title card over dark charcoal, holding 3 seconds before end-screen."
                    ),
                    audioCue = LocalizedText(
                        hindi = "अंतिम शांत झंकार और पूर्ण विराम।",
                        english = "Final resonant chime fading cleanly out."
                    )
                )
            )
        )
    )

    val timelineMilestones: List<TimelineMilestone> = listOf(
        TimelineMilestone(
            id = "t_1897",
            year = "1897",
            dateLabel = LocalizedText("23 जनवरी 1897", "23 January 1897"),
            title = LocalizedText("कटक में जन्म", "Birth in Cuttack"),
            location = LocalizedText("कटक, ओडिशा", "Cuttack, Odisha"),
            summary = LocalizedText(
                hindi = "जानकीनाथ बोस और प्रभावती दत्त के घर सुभाष चंद्र बोस का जन्म हुआ।",
                english = "Subhas Chandra Bose is born to Janakinath Bose and Prabhavati Dutt."
            )
        ),
        TimelineMilestone(
            id = "t_1921",
            year = "1921",
            dateLabel = LocalizedText("अप्रैल 1921", "April 1921"),
            title = LocalizedText("आईसीएस सेवा से त्यागपत्र", "Resignation from the ICS"),
            location = LocalizedText("कैम्ब्रिज / कोलकाता", "Cambridge / Calcutta"),
            summary = LocalizedText(
                hindi = "प्रतिष्ठित आईसीएस परीक्षा में चौथा स्थान पाने के बाद भी ब्रिटिश सेवा छोड़कर स्वतंत्रता आंदोलन में शामिल हुए।",
                english = "After ranking 4th in the Indian Civil Services exam, he resigns rather than serve the British Crown."
            )
        ),
        TimelineMilestone(
            id = "t_1938",
            year = "1938–39",
            dateLabel = LocalizedText("हरिपुरा एवं त्रिपुरी", "Haripura & Tripuri"),
            title = LocalizedText("कांग्रेस अध्यक्ष एवं फॉरवर्ड ब्लॉक", "Congress President & Forward Bloc"),
            location = LocalizedText("गुजरात / मध्य प्रांत", "Gujarat / Central Provinces"),
            summary = LocalizedText(
                hindi = "लगातार दो बार कांग्रेस अध्यक्ष चुने गए और पूर्ण स्वतंत्रता हेतु फॉरवर्ड ब्लॉक की स्थापना की।",
                english = "Elected President of the Indian National Congress twice before forming the Forward Bloc."
            )
        ),
        TimelineMilestone(
            id = "t_1941",
            year = "1941",
            dateLabel = LocalizedText("16–17 जनवरी 1941", "16–17 January 1941"),
            title = LocalizedText("कोलकाता से ‘महान पलायन’", "The Great Escape from Calcutta"),
            location = LocalizedText("कोलकाता → काबुल → बर्लिन", "Calcutta → Kabul → Berlin"),
            summary = LocalizedText(
                hindi = "ब्रिटिश नज़रबंदी से बचकर मौलवी ज़ियाउद्दीन के वेश में अंतरराष्ट्रीय समर्थन जुटाने निकले।",
                english = "Evades British house arrest in disguise, crossing Afghanistan and Moscow to reach Berlin."
            ),
            isTurningPoint = true
        ),
        TimelineMilestone(
            id = "t_1943",
            year = "1943",
            dateLabel = LocalizedText("21 अक्टूबर 1943", "21 October 1943"),
            title = LocalizedText("आज़ाद हिंद सरकार की घोषणा", "Proclamation of Azad Hind"),
            location = LocalizedText("सिंगापुर", "Singapore"),
            summary = LocalizedText(
                hindi = "आज़ाद हिंद फ़ौज का पुनर्गठन, रानी झाँसी रेजिमेंट की स्थापना और ‘दिल्ली चलो’ का आह्वान।",
                english = "Reorganizes the Indian National Army, forms the Rani of Jhansi Regiment, and proclaims Free India."
            ),
            isTurningPoint = true
        ),
        TimelineMilestone(
            id = "t_1945",
            year = "1945",
            dateLabel = LocalizedText("18 अगस्त 1945", "18 August 1945"),
            title = LocalizedText("ताइहोकू विमान हादसा एवं रहस्य", "Taihoku Plane Crash & Disappearance"),
            location = LocalizedText("ताइहोकू (ताइपे), ताइवान", "Taihoku (Taipei), Taiwan"),
            summary = LocalizedText(
                hindi = "जापानी रिपोर्ट के अनुसार विमान दुर्घटना में गंभीर झुलसने से निधन—जिस पर दशकों तक राष्ट्रीय बहस चली।",
                english = "Japanese reports announce his death from burns following a bomber crash, igniting decades of debate."
            ),
            isTurningPoint = true
        ),
        TimelineMilestone(
            id = "t_1956",
            year = "1956–2005",
            dateLabel = LocalizedText("तीन प्रमुख जांच आयोग", "Three Official Inquiries"),
            title = LocalizedText("शाहनवाज़, खोसला व मुखर्जी आयोग", "Shah Nawaz, Khosla & Mukherjee Inquiries"),
            location = LocalizedText("भारत / जापान / ताइवान", "India / Japan / Taiwan"),
            summary = LocalizedText(
                hindi = "दो आयोगों ने विमान हादसे की पुष्टि की, जबकि 2005 के मुखर्जी आयोग ने इस निष्कर्ष पर सवाल उठाए।",
                english = "Two inquiries uphold the crash account; the 2005 Mukherjee Commission questions it and is rejected by the government."
            )
        ),
        TimelineMilestone(
            id = "t_2017",
            year = "2017",
            dateLabel = LocalizedText("मई 2017", "May 2017"),
            title = LocalizedText("भारत सरकार का आधिकारिक आरटीआई उत्तर", "Official Government RTI Statement"),
            location = LocalizedText("नई दिल्ली", "New Delhi"),
            summary = LocalizedText(
                hindi = "2015–16 में फाइलों के सार्वजनिक होने के बाद गृह मंत्रालय ने 18 अगस्त 1945 के विमान हादसे को आधिकारिक निष्कर्ष बताया।",
                english = "Following 2015–16 declassifications, the Home Ministry formally affirms the 18 August 1945 Taihoku crash conclusion."
            )
        )
    )

    val inquiryDossiers: List<InquiryDossier> = listOf(
        InquiryDossier(
            id = "inq_shahnawaz",
            dossierCode = "FILE-1956-SN",
            yearSpan = "1956",
            title = LocalizedText("शाहनवाज़ खान समिति", "Shah Nawaz Committee"),
            subtitle = LocalizedText("प्रथम आधिकारिक जांच समिति", "First Official Inquiry Committee"),
            verdict = InquiryVerdict.CRASH_SUPPORTED,
            verdictLabel = LocalizedText("विमान हादसे का समर्थन", "Supported Crash Account"),
            summary = LocalizedText(
                hindi = "आज़ाद हिंद फ़ौज के पूर्व अधिकारी मेजर जनरल शाहनवाज़ खान की अध्यक्षता में गठित तीन सदस्यीय समिति।",
                english = "Three-member committee chaired by former INA officer Major General Shah Nawaz Khan."
            ),
            keyFindings = listOf(
                LocalizedText(
                    hindi = "भारत, जापान, थाईलैंड और वियतनाम में 67 गवाहों से पूछताछ की।",
                    english = "Examined 67 witnesses across India, Japan, Thailand, and Vietnam."
                ),
                LocalizedText(
                    hindi = "बहुमत (2–1) से निष्कर्ष निकाला कि 18 अगस्त 1945 को ताइहोकू विमान हादसे में नेताजी का निधन हुआ।",
                    english = "Concluded by a 2–1 majority that Netaji died in the 18 August 1945 Taihoku plane crash."
                ),
                LocalizedText(
                    hindi = "नेताजी के बड़े भाई सुरेश चंद्र बोस ने असहमति नोट दर्ज कर जांच पर सवाल उठाए।",
                    english = "Netaji's elder brother Suresh Chandra Bose submitted a dissenting report questioning the finding."
                )
            )
        ),
        InquiryDossier(
            id = "inq_khosla",
            dossierCode = "FILE-1970-KH",
            yearSpan = "1970–1974",
            title = LocalizedText("न्यायमूर्ति खोसला आयोग", "Justice Khosla Commission"),
            subtitle = LocalizedText("एक-सदस्यीय न्यायिक आयोग", "One-Man Judicial Commission"),
            verdict = InquiryVerdict.CRASH_SUPPORTED,
            verdictLabel = LocalizedText("विमान हादसे की पुष्टि", "Upheld Crash Account"),
            summary = LocalizedText(
                hindi = "पंजाब उच्च न्यायालय के पूर्व मुख्य न्यायाधीश जी. डी. खोसला की अध्यक्षता में विस्तृत न्यायिक जांच।",
                english = "Comprehensive judicial inquiry chaired by former Punjab High Court Chief Justice G. D. Khosla."
            ),
            keyFindings = listOf(
                LocalizedText(
                    hindi = "कर्नल हबीबुर रहमान और जापानी सैन्य डॉक्टरों के प्रत्यक्ष बयानों को सुसंगत व विश्वसनीय माना।",
                    english = "Found eyewitness accounts by Col. Habibur Rahman and Japanese military physicians consistent and credible."
                ),
                LocalizedText(
                    hindi = "सोवियत संघ या गुप्त रूप से लौटने के दावों को प्रमाणहीन पाया।",
                    english = "Dismissed Soviet detention and secret-return theories for lack of corroborating evidence."
                ),
                LocalizedText(
                    hindi = "1974 में सरकार को रिपोर्ट सौंपकर 1945 के विमान हादसे के निष्कर्ष की पुनः पुष्टि की।",
                    english = "Submitted its 1974 report reaffirming death from burns following the 1945 Taiwan crash."
                )
            )
        ),
        InquiryDossier(
            id = "inq_mukherjee",
            dossierCode = "FILE-1999-MK",
            yearSpan = "1999–2005",
            title = LocalizedText("न्यायमूर्ति मुखर्जी आयोग", "Justice Mukherjee Commission"),
            subtitle = LocalizedText("सुप्रीम कोर्ट के पूर्व न्यायाधीश द्वारा जांच", "Inquiry Led by Former Supreme Court Judge"),
            verdict = InquiryVerdict.CRASH_QUESTIONED,
            verdictLabel = LocalizedText("हादसे के निष्कर्ष पर सवाल", "Questioned Crash Account"),
            summary = LocalizedText(
                hindi = "छह वर्ष तक चली व्यापक जांच जिसमें ताइवान, जापान, रूस और भारत के दस्तावेज़ों की पड़ताल की गई।",
                english = "Six-year investigation examining archives and official responses from Taiwan, Japan, Russia, and India."
            ),
            keyFindings = listOf(
                LocalizedText(
                    hindi = "ताइवान के अधिकारियों के जवाब का हवाला देते हुए कहा कि 18 अगस्त 1945 को विमान हादसे का आधिकारिक रिकॉर्ड नहीं मिला।",
                    english = "Cited Taiwan authorities stating no official municipal record existed of a plane crash on 18 August 1945."
                ),
                LocalizedText(
                    hindi = "निष्कर्ष दिया कि रेंकोजी मंदिर की अस्थियाँ नेताजी की होने का निर्णायक सबूत नहीं है, हालांकि गुमनामी बाबा के नेताजी होने के भी ठोस प्रमाण नहीं मिले।",
                    english = "Concluded Renkoji ashes were not conclusively proven to be Bose's, while also finding no hard proof that Gumnami Baba was Netaji."
                ),
                LocalizedText(
                    hindi = "मई 2006 में भारत सरकार ने आयोग के मुख्य निष्कर्षों से असहमति जताते हुए रिपोर्ट अस्वीकार कर दी।",
                    english = "In May 2006, the Government of India formally rejected the commission's primary conclusions."
                )
            )
        ),
        InquiryDossier(
            id = "inq_2017_official",
            dossierCode = "FILE-2017-MHA",
            yearSpan = "2015–2017",
            title = LocalizedText("डीक्लासिफ़ाइड फाइलें एवं 2017 का सरकारी रुख", "Declassified Files & 2017 Official Position"),
            subtitle = LocalizedText("गृह मंत्रालय का आधिकारिक आरटीआई विवरण", "Ministry of Home Affairs RTI Response"),
            verdict = InquiryVerdict.OFFICIAL_STANCE,
            verdictLabel = LocalizedText("आधिकारिक सरकारी निष्कर्ष", "Official Government Stance"),
            summary = LocalizedText(
                hindi = "2015–16 में राष्ट्रीय अभिलेखागार में 300 से अधिक गोपनीय फाइलों के प्रकाशन के बाद भारत सरकार का औपचारिक वक्तव्य।",
                english = "Formal statement by the Indian government following the 2015–16 release of over 300 declassified archive files."
            ),
            keyFindings = listOf(
                LocalizedText(
                    hindi = "31 मई 2017 को गृह मंत्रालय ने स्पष्ट किया कि पूर्व जांचों के आधार पर नेताजी की मृत्यु 18 अगस्त 1945 को विमान दुर्घटना में हुई थी।",
                    english = "On 31 May 2017, the Home Ministry stated that based on earlier inquiries, Netaji died in the 18 August 1945 plane crash."
                ),
                LocalizedText(
                    hindi = "स्पष्ट किया कि मुखर्जी आयोग के निष्कर्ष सरकार द्वारा स्वीकार नहीं किए गए थे।",
                    english = "Clarified that the Mukherjee Commission's dissenting findings had not been accepted by the government."
                )
            )
        ),
        InquiryDossier(
            id = "theory_soviet",
            dossierCode = "THEORY-USSR",
            yearSpan = "1945+",
            title = LocalizedText("सोवियत संघ / मंचूरिया पलायन थ्योरी", "Soviet Union / Manchuria Theory"),
            subtitle = LocalizedText("वैकल्पिक ऐतिहासिक सिद्धांत", "Alternative Historical Theory"),
            verdict = InquiryVerdict.UNPROVEN_THEORY,
            verdictLabel = LocalizedText("प्रमाणित नहीं", "Unproven by Archives"),
            summary = LocalizedText(
                hindi = "दावा कि विमान हादसा एक कवर स्टोरी थी ताकि नेताजी ब्रिटिश पकड़ से बचकर सोवियत क्षेत्र में प्रवेश कर सकें।",
                english = "Speculation that the crash was a cover story allowing Netaji to cross safely into Soviet-controlled territory."
            ),
            keyFindings = listOf(
                LocalizedText(
                    hindi = "नेताजी वास्तव में मंचूरिया की ओर जा रहे थे, इसी तथ्य ने इस सिद्धांत को जन्म दिया।",
                    english = "Sparked by the documented fact that Bose intended to travel north toward Manchuria after Japan's surrender."
                ),
                LocalizedText(
                    hindi = "रूसी अभिलेखागार और अंतरराष्ट्रीय जांचों में युद्ध के बाद उनकी उपस्थिति का कोई विश्वसनीय प्रमाण नहीं मिला।",
                    english = "Russian archival inquiries and diplomatic searches yielded no authenticated evidence of his presence in the USSR."
                )
            ),
            isTheory = true
        ),
        InquiryDossier(
            id = "theory_identity",
            dossierCode = "THEORY-IND",
            yearSpan = "1950s–1985",
            title = LocalizedText("गुप्त वापसी एवं ‘गुमनामी बाबा’ दावा", "Secret Return & ‘Gumnami Baba’ Claim"),
            subtitle = LocalizedText("वैकल्पिक जनचर्चा सिद्धांत", "Alternative Public Folklore Theory"),
            verdict = InquiryVerdict.UNPROVEN_THEORY,
            verdictLabel = LocalizedText("ठोस प्रमाण का अभाव", "No Conclusive Proof"),
            summary = LocalizedText(
                hindi = "लोकप्रिय मान्यता कि नेताजी जीवित बच गए और गुप्त रूप से भारत लौटकर एक संन्यासी के रूप में रहे।",
                english = "Popular belief that Netaji survived the war, quietly returned to India, and lived incognito as a recluse in Uttar Pradesh."
            ),
            keyFindings = listOf(
                LocalizedText(
                    hindi = "फ़ैज़ाबाद के ‘गुमनामी बाबा’ के पास नेताजी से जुड़ी किताबें और पत्र मिलने से इस दावे को बल मिला।",
                    english = "Fueled by books, letters, and memorabilia related to Netaji found among Gumnami Baba's belongings in Faizabad."
                ),
                LocalizedText(
                    hindi = "फॉरेंसिक, डीएनए और मुखर्जी व सहाय आयोगों की जांच में यह पहचान सिद्ध नहीं हो सकी।",
                    english = "Forensic DNA testing and both the Mukherjee and Vishnu Sahai commissions found no conclusive proof establishing the identity."
                )
            ),
            isTheory = true
        )
    )

    val youtubePublishingKit: YouTubePublishingKit = YouTubePublishingKit(
        titles = listOf(
            YouTubeTitleOption(
                id = "yt_t1",
                styleLabel = LocalizedText("हिन्दी / हिंग्लिश • हाई CTR", "Hindi / Hinglish • High CTR"),
                text = LocalizedText(
                    hindi = "Netaji आखिर कहाँ गायब हुए? | 18 August 1945 का पूरा सच (Documentary)",
                    english = "The Mystery of Netaji Subhas Chandra Bose: What Really Happened in 1945?"
                )
            ),
            YouTubeTitleOption(
                id = "yt_t2",
                styleLabel = LocalizedText("रहस्य फोकस्ड", "Mystery Focused"),
                text = LocalizedText(
                    hindi = "Plane Crash या कुछ और? Netaji Subhas Chandra Bose की Mystery Explained",
                    english = "Netaji's Final Chapter: Plane Crash or History's Greatest Unsolved Mystery?"
                )
            ),
            YouTubeTitleOption(
                id = "yt_t3",
                styleLabel = LocalizedText("डॉक्यूमेंट्री स्टाइल", "Documentary Editorial"),
                text = LocalizedText(
                    hindi = "1945 में Netaji Subhas Chandra Bose के साथ क्या हुआ था? | 3 आयोगों की पूरी कहानी",
                    english = "What Actually Happened to Subhas Chandra Bose? | 3 Official Inquiries Explained"
                )
            )
        ),
        thumbnailPresets = listOf(
            ThumbnailPreset(
                id = "thumb_hi",
                label = LocalizedText("हिन्दी थंबनेल", "Hindi Thumbnail"),
                headlineTop = "NETAJI",
                headlineMain = "आखिर कहाँ गायब हुए?",
                badgeText = "18 AUG 1945",
                isHindiStyle = true
            ),
            ThumbnailPreset(
                id = "thumb_en",
                label = LocalizedText("इंग्लिश थंबनेल", "English Thumbnail"),
                headlineTop = "NETAJI • 1945",
                headlineMain = "WHAT REALLY HAPPENED?",
                badgeText = "DECLASSIFIED",
                isHindiStyle = false
            )
        ),
        thumbnailDesignNotes = listOf(
            LocalizedText(
                hindi = "फोरग्राउंड: हाई-कॉन्ट्रास्ट आर्काइवल पोर्ट्रेट / प्रतीक पर हल्की गोल्डन रिम-लाइट रखें ताकि डार्क बैकग्राउंड से उभार आए।",
                english = "Foreground: Apply subtle warm amber/gold rim-light on high-contrast archival focal elements to separate from dark shadows."
            ),
            LocalizedText(
                hindi = "टेक्स्ट नियम: अधिकतम 3–4 शब्द, मोटा पीला/सफ़ेद फ़ॉन्ट और गहरा ड्रॉप शैडो ताकि मोबाइल स्क्रीन पर तुरंत पढ़ा जा सके।",
                english = "Typography rule: Keep to 3–4 bold words in antique gold/ivory with heavy drop shadow for instant mobile readability."
            ),
            LocalizedText(
                hindi = "भाषा तालमेल: हिन्दी वॉइसओवर के साथ हिन्दी थंबनेल (‘NETAJI आखिर कहाँ गायब हुए?’) सबसे अधिक क्लिक-थ्रू रेट देता है।",
                english = "Language alignment: Match the Hindi voiceover with the Hindi headline for highest viewer retention and CTR."
            )
        ),
        description = LocalizedText(
            hindi = """नेताजी सुभाष चंद्र बोस ने ब्रिटिश साम्राज्य को खुली चुनौती दी, आज़ाद हिंद फ़ौज का नेतृत्व किया और अपने अमर नारे “तुम मुझे खून दो, मैं तुम्हें आज़ादी दूँगा!” से करोड़ों भारतीयों को प्रेरित किया।

लेकिन 18 अगस्त 1945 को ताइवान में हुए कथित विमान हादसे के बाद भारत के सबसे बड़े ऐतिहासिक रहस्यों में से एक की शुरुआत हुई। इस 7–8 मिनट की डॉक्यूमेंट्री में जानिए नेताजी के क्रांतिकारी सफ़र, महान पलायन, ताइहोकू विमान हादसे, प्रमुख सिद्धांतों और तीनों जांच आयोगों (शाहनवाज़, खोसला और मुखर्जी आयोग) का पूरा सच।

अध्याय (Chapters):
0:00 – प्रस्तावना: 18 अगस्त 1945 का रहस्य
0:50 – अध्याय 1: क्रांतिकारी का उदय (1897–1939)
2:05 – अध्याय 2: महान पलायन और आज़ाद हिंद फ़ौज
3:35 – अध्याय 3: ताइहोकू का रहस्यमयी विमान हादसा
4:55 – अध्याय 4: सिद्धांत, अफ़वाहें और अनसुलझे सवाल
6:05 – अध्याय 5: जांच आयोग और 2017 का सरकारी रुख
7:00 – उपसंहार: नेताजी की अमर विरासत

आपकी राय में 1945 में वास्तव में क्या हुआ था? कमेंट में सम्मानपूर्वक अपने विचार साझा करें।

जय हिंद!

#NetajiSubhasChandraBose #SubhasChandraBose #AzadHindFauj #IndianHistory #UnsolvedMystery #HindiDocumentary""",
            english = """Netaji Subhas Chandra Bose challenged the British Empire, led the Indian National Army (Azad Hind Fauj), and inspired millions with his iconic call: “Give me blood, and I will give you freedom!”

Yet on 18 August 1945, reports of a plane crash in Taiwan sparked one of India's greatest historical mysteries. In this expanded 7–8 minute documentary, we explore Netaji's revolutionary rise, the Great Escape, the Azad Hind Fauj, the Taihoku crash, major alternative theories, and what the official inquiry commissions and history say today.

Chapters:
0:00 – Prologue: 18 August 1945
0:50 – Chapter 1: Rise of the Revolutionary (1897–1939)
2:05 – Chapter 2: The Great Escape & Indian National Army
3:35 – Chapter 3: The Mysterious Taihoku Plane Crash
4:55 – Chapter 4: Theories, Rumors & Unanswered Questions
6:05 – Chapter 5: Official Inquiries & the 2017 Statement
7:00 – Epilogue: Netaji's Eternal Legacy

What do you think really happened in 1945? Share your thoughts respectfully in the comments below.

Jai Hind!

#NetajiSubhasChandraBose #IndianHistory #AzadHindFauj #UnsolvedMystery #IndiaIndependence #HistoryDocumentary"""
        ),
        seoTags = listOf(
            "Netaji Subhas Chandra Bose",
            "Netaji mystery in Hindi",
            "Subhas Chandra Bose 1945",
            "Netaji plane crash Taiwan",
            "Azad Hind Fauj documentary",
            "Indian National Army",
            "Mukherjee Commission",
            "Khosla Commission",
            "Shah Nawaz Committee",
            "Netaji aakhir kahan gayab hue",
            "Unsolved mysteries of India",
            "Indian freedom struggle",
            "Parakram Diwas"
        ),
        pinnedComment = LocalizedText(
            hindi = "नेताजी सुभाष चंद्र बोस के जीवन का कौन-सा अध्याय आपको सबसे अधिक प्रेरित करता है? और 18 अगस्त 1945 के रहस्य पर आपके क्या विचार हैं? नीचे कमेंट में चर्चा करें! जय हिंद!",
            english = "Which chapter of Netaji Subhas Chandra Bose's journey inspires you the most, and what are your thoughts on the 1945 mystery? Let's discuss respectfully in the comments! Jai Hind!"
        )
    )

    val totalDurationFormatted: String
        get() {
            val totalSeconds = chapters.sumOf { it.estimatedDurationSec }
            val mins = totalSeconds / 60
            val secs = totalSeconds % 60
            return String.format("%d:%02d", mins, secs)
        }
}
