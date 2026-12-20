package com.evbatteryexpert.app

private fun localized(english: String, gujarati: String, hindi: String) =
    LocalizedText(english, gujarati, hindi)

private fun guide(
    principle: LocalizedText,
    tools: LocalizedText,
    readings: LocalizedText,
    interpretation: LocalizedText,
    validation: LocalizedText,
    safety: LocalizedText
) = listOf(
    KnowledgeSection(KnowledgeSectionType.WORKING_PRINCIPLE, listOf(principle)),
    KnowledgeSection(KnowledgeSectionType.TOOLS, listOf(tools)),
    KnowledgeSection(KnowledgeSectionType.SAMPLE_READINGS, listOf(readings)),
    KnowledgeSection(KnowledgeSectionType.INTERPRETATION, listOf(interpretation)),
    KnowledgeSection(KnowledgeSectionType.VALIDATION, listOf(validation)),
    KnowledgeSection(KnowledgeSectionType.SAFETY, listOf(safety))
)

object BatteryPracticalCatalog {
    val sectionsByTopic = mapOf(
        "under-voltage" to guide(
            localized(
                "Under load, cell voltage falls by an amount related to current and internal resistance. The weakest cell may reach its configured low-voltage protection before the pack average looks low.",
                "લોડ વખતે કરંટ અને આંતરિક પ્રતિકારના કારણે સેલ વોલ્ટેજ ઘટે છે. પેકનું સરેરાશ વોલ્ટેજ ઓછું દેખાય તે પહેલાં નબળો સેલ તેની નિર્ધારિત લો-વોલ્ટેજ સુરક્ષા સુધી પહોંચી શકે છે.",
                "लोड पर करंट और आंतरिक प्रतिरोध के कारण सेल वोल्टेज गिरता है। पैक का औसत कम दिखने से पहले कमजोर सेल निर्धारित लो-वोल्टेज सुरक्षा तक पहुँच सकता है।"
            ),
            localized(
                "Use the vehicle/BMS read-only display, approved diagnostic scanner, event log, and a calibrated meter only in the service procedure by a qualified technician.",
                "વાહન/BMSનું રીડ-ઓનલી ડિસ્પ્લે, માન્ય ડાયગ્નોસ્ટિક સ્કેનર અને ઇવેન્ટ લોગ વાપરો. કેલિબ્રેટેડ મીટર માત્ર લાયક ટેક્નિશિયન સર્વિસ પ્રક્રિયા મુજબ વાપરે.",
                "वाहन/BMS का रीड-ओनली डिस्प्ले, स्वीकृत डायग्नोस्टिक स्कैनर और इवेंट लॉग देखें। कैलिब्रेटेड मीटर योग्य तकनीशियन केवल सर्विस प्रक्रिया के अनुसार उपयोग करे।"
            ),
            localized(
                "Illustrative capture, not a limit: a 16-series-cell display shows pack 50.1 V under load, minimum cell 2.95 V and maximum cell 3.16 V; record current, SOC, and temperature with it.",
                "સમજ માટેનો નમૂનો, મર્યાદા નહીં: 16 સીરિઝ સેલના ડિસ્પ્લેમાં લોડ વખતે પેક 50.1 V, ન્યૂનતમ સેલ 2.95 V અને મહત્તમ 3.16 V દેખાય; સાથે કરંટ, SOC અને તાપમાન નોંધો.",
                "केवल उदाहरण, सीमा नहीं: 16 सीरीज़ सेल के डिस्प्ले में लोड पर पैक 50.1 V, न्यूनतम सेल 2.95 V और अधिकतम 3.16 V दिखता है; साथ में करंट, SOC और तापमान लिखें।"
            ),
            localized(
                "Compare the lowest cell with the exact cell datasheet and service criteria at the same load and temperature. A large sag that recovers at rest can point to load, resistance, connection, or sensing issues; one snapshot cannot prove a bad cell.",
                "સમાન લોડ અને તાપમાને સૌથી ઓછા સેલને ચોક્કસ સેલ ડેટાશીટ અને સર્વિસ માપદંડ સાથે સરખાવો. આરામ વખતે પાછું વધતું મોટું વોલ્ટેજ-પતન લોડ, પ્રતિકાર, કનેક્શન અથવા સેન્સિંગની સમસ્યા દર્શાવી શકે; એક રીડિંગથી સેલ ખરાબ સાબિત થતો નથી.",
                "समान लोड और तापमान पर सबसे कम सेल की तुलना सही सेल डेटाशीट और सर्विस मानदंड से करें। आराम पर लौटने वाला बड़ा वोल्टेज-पतन लोड, प्रतिरोध, कनेक्शन या सेंसिंग समस्या दिखा सकता है; एक रीडिंग से सेल खराब सिद्ध नहीं होता।"
            ),
            localized(
                "After an authorized repair, repeat the documented test at its specified SOC, load, and temperature; compare min/max cells and pack voltage, confirm the warning stays cleared, and save before/after logs.",
                "અધિકૃત મરામત પછી દસ્તાવેજિત SOC, લોડ અને તાપમાન પર પરીક્ષણ ફરી કરો; ન્યૂનતમ/મહત્તમ સેલ અને પેક વોલ્ટેજ સરખાવો, ચેતવણી દૂર રહે તેની ખાતરી કરો અને પહેલાં/પછીના લોગ સાચવો.",
                "अधिकृत मरम्मत के बाद दस्तावेज़ित SOC, लोड और तापमान पर परीक्षण दोहराएँ; न्यूनतम/अधिकतम सेल और पैक वोल्टेज मिलाएँ, चेतावनी न लौटने की पुष्टि करें और पहले/बाद के लॉग रखें।"
            ),
            localized(
                "Do not open the pack, probe energized cell taps, bypass BMS protection, or keep driving/charging through a persistent warning. Use qualified EV service.",
                "પેક ખોલશો નહીં, ચાલુ સેલ ટૅપ પર પ્રોબ ન લગાવો, BMS સુરક્ષા બાયપાસ ન કરો અને સતત ચેતવણી હોવા છતાં વાહન ચલાવશો/ચાર્જ કરશો નહીં. લાયક EV સર્વિસ લો.",
                "पैक न खोलें, सक्रिय सेल टैप पर प्रोब न लगाएँ, BMS सुरक्षा बायपास न करें और लगातार चेतावनी में वाहन न चलाएँ/चार्ज न करें। योग्य EV सर्विस लें।"
            )
        ),
        "over-voltage" to guide(
            localized(
                "During charging, the highest cell can reach its configured upper protection before the pack total reaches its expected end voltage. Charging control depends on cell chemistry, temperature, and the approved charger/BMS profile.",
                "ચાર્જિંગ વખતે પેકનું કુલ અંતિમ વોલ્ટેજ આવે તે પહેલાં સૌથી ઊંચો સેલ તેની નિર્ધારિત ઉપરલી સુરક્ષા સુધી પહોંચી શકે છે. ચાર્જ નિયંત્રણ રસાયણ, તાપમાન અને માન્ય ચાર્જર/BMS પ્રોફાઇલ પર આધારિત છે.",
                "चार्जिंग में पैक का कुल अंतिम वोल्टेज आने से पहले सबसे ऊँचा सेल निर्धारित ऊपरी सुरक्षा तक पहुँच सकता है। चार्ज नियंत्रण रसायन, तापमान और स्वीकृत चार्जर/BMS प्रोफ़ाइल पर निर्भर है।"
            ),
            localized(
                "Use the approved charger log, BMS cell-voltage page, pack-current record, and service-grade calibrated instruments operated by authorized personnel.",
                "માન્ય ચાર્જર લોગ, BMS સેલ-વોલ્ટેજ પેજ, પેક-કરંટ રેકોર્ડ અને અધિકૃત કર્મચારી દ્વારા વપરાતા સર્વિસ-ગ્રેડ કેલિબ્રેટેડ સાધનો વાપરો.",
                "स्वीकृत चार्जर लॉग, BMS सेल-वोल्टेज पेज, पैक-करंट रिकॉर्ड और अधिकृत कर्मियों द्वारा चलाए गए सर्विस-ग्रेड कैलिब्रेटेड उपकरण उपयोग करें।"
            ),
            localized(
                "Illustrative capture, not a cutoff: while charging, one displayed cell is 4.18 V and the next-highest is 4.07 V; log charger voltage/current, temperature, SOC, and whether the reading is stable.",
                "સમજ માટેનો નમૂનો, કટ-ઓફ નહીં: ચાર્જિંગ દરમિયાન એક દર્શાવેલો સેલ 4.18 V અને બીજો ઊંચો સેલ 4.07 V છે; ચાર્જર વોલ્ટેજ/કરંટ, તાપમાન, SOC અને રીડિંગ સ્થિર છે કે નહીં નોંધો.",
                "केवल उदाहरण, कट-ऑफ नहीं: चार्जिंग के समय एक दिखा सेल 4.18 V और अगला ऊँचा सेल 4.07 V है; चार्जर वोल्टेज/करंट, तापमान, SOC और रीडिंग स्थिर है या नहीं लिखें।"
            ),
            localized(
                "Compare the highest cell and charger output with that exact battery's charge profile. A single high cell may reflect imbalance, charger control, wiring/sense error, or a genuine cell issue; never infer a safe limit from this example.",
                "સૌથી ઊંચા સેલ અને ચાર્જર આઉટપુટને તે ચોક્કસ બેટરીની ચાર્જ પ્રોફાઇલ સાથે સરખાવો. એક ઊંચો સેલ અસંતુલન, ચાર્જર નિયંત્રણ, સેન્સ-વાયરિંગ ભૂલ અથવા વાસ્તવિક સેલ સમસ્યા હોઈ શકે; આ ઉદાહરણથી સુરક્ષિત મર્યાદા ન નક્કી કરો.",
                "सबसे ऊँचे सेल और चार्जर आउटपुट को उसी बैटरी की चार्ज प्रोफ़ाइल से मिलाएँ। एक ऊँचा सेल असंतुलन, चार्जर नियंत्रण, सेंस-वायरिंग त्रुटि या वास्तविक सेल समस्या हो सकता है; इस उदाहरण से सुरक्षित सीमा न तय करें।"
            ),
            localized(
                "Stop charging with normal controls when warned. After authorized repair, repeat the approved charge test under controlled conditions and confirm the warning, peak cell, and charger log remain within that model's documented criteria.",
                "ચેતવણી આવે ત્યારે સામાન્ય કંટ્રોલથી ચાર્જિંગ બંધ કરો. અધિકૃત મરામત પછી નિયંત્રિત સ્થિતિમાં માન્ય ચાર્જ પરીક્ષણ કરો અને ચેતવણી, મહત્તમ સેલ તથા ચાર્જર લોગ મોડેલના દસ્તાવેજિત માપદંડમાં રહે તેની ખાતરી કરો.",
                "चेतावनी पर सामान्य नियंत्रण से चार्ज रोकें। अधिकृत मरम्मत के बाद नियंत्रित स्थिति में स्वीकृत चार्ज टेस्ट करें और चेतावनी, पीक सेल तथा चार्जर लॉग को मॉडल के दस्तावेज़ित मानदंड में होने की पुष्टि करें।"
            ),
            localized(
                "Do not raise charge limits, retry repeatedly, disconnect high-voltage parts, or bypass a charger/BMS interlock. Escalate persistent over-voltage to qualified service.",
                "ચાર્જ મર્યાદા વધારશો નહીં, વારંવાર ફરી પ્રયાસ ન કરો, હાઈ-વોલ્ટેજ ભાગો ડિસ્કનેક્ટ ન કરો અને ચાર્જર/BMS ઇન્ટરલોક બાયપાસ ન કરો. સતત ઓવર-વોલ્ટેજ માટે લાયક સર્વિસ લો.",
                "चार्ज सीमा न बढ़ाएँ, बार-बार प्रयास न करें, हाई-वोल्टेज भाग न डिस्कनेक्ट करें और चार्जर/BMS इंटरलॉक बायपास न करें। लगातार ओवर-वोल्टेज पर योग्य सर्विस लें।"
            )
        ),
        "delta-v" to guide(
            localized(
                "Cell-voltage spread is commonly calculated as highest cell voltage minus lowest cell voltage at one timestamp. The spread changes with SOC, load, rest time, temperature, and balancing state.",
                "સેલ વોલ્ટેજનો ફેલાવો સામાન્ય રીતે એક જ સમયે સૌથી ઊંચા સેલમાંથી સૌથી નીચો સેલ ઘટાડીને મળે છે. SOC, લોડ, આરામનો સમય, તાપમાન અને બેલેન્સિંગથી ફેલાવો બદલાય છે.",
                "सेल-वोल्टेज फैलाव आमतौर पर एक ही समय पर सबसे ऊँचे सेल में से सबसे कम सेल घटाकर निकाला जाता है। SOC, लोड, विश्राम समय, तापमान और बैलेंसिंग से फैलाव बदलता है।"
            ),
            localized(
                "Use BMS trend export or an approved cell-monitoring tool. A service technician may use a calibrated isolated instrument only under the pack service procedure.",
                "BMS ટ્રેન્ડ એક્સપોર્ટ અથવા માન્ય સેલ-મોનિટરિંગ સાધન વાપરો. સર્વિસ ટેક્નિશિયન પેક પ્રક્રિયા હેઠળ જ કેલિબ્રેટેડ આઇસોલેટેડ સાધન વાપરે.",
                "BMS ट्रेंड एक्सपोर्ट या स्वीकृत सेल-मॉनिटरिंग टूल उपयोग करें। सर्विस तकनीशियन पैक प्रक्रिया के अंतर्गत ही कैलिब्रेटेड आइसोलेटेड उपकरण उपयोग करे।"
            ),
            localized(
                "Illustrative calculation only: highest cell 3.31 V, lowest 3.20 V; Delta V = 3.31 - 3.20 = 0.11 V (110 mV). This is not a pass/fail threshold.",
                "માત્ર ગણતરીનું ઉદાહરણ: સૌથી ઊંચો સેલ 3.31 V, સૌથી નીચો 3.20 V; Delta V = 3.31 - 3.20 = 0.11 V (110 mV). આ પાસ/ફેલ મર્યાદા નથી.",
                "केवल गणना का उदाहरण: सबसे ऊँचा सेल 3.31 V, सबसे कम 3.20 V; Delta V = 3.31 - 3.20 = 0.11 V (110 mV)। यह पास/फेल सीमा नहीं है।"
            ),
            localized(
                "Trend spread at matched SOC, temperature, and load. A stable offset may differ from a spread that grows under load or after rest; verify sensor channels and compare only with the pack maker's service criteria.",
                "સમાન SOC, તાપમાન અને લોડ પર ફેલાવાનો ટ્રેન્ડ જુઓ. સ્થિર તફાવત અને લોડ વખતે અથવા આરામ પછી વધતો ફેલાવો અલગ સંકેત આપે; સેન્સર ચેનલ તપાસો અને માત્ર પેક ઉત્પાદકના માપદંડ સાથે સરખાવો.",
                "समान SOC, तापमान और लोड पर फैलाव का ट्रेंड देखें। स्थिर अंतर और लोड में या विश्राम के बाद बढ़ता फैलाव अलग संकेत देते हैं; सेंसर चैनल जाँचें और केवल पैक निर्माता के मानदंड से तुलना करें।"
            ),
            localized(
                "After an approved balancing or repair procedure, repeat the same logging window and operating conditions. Confirm the spread and any related alarms meet the exact service specification; retain raw cell data.",
                "માન્ય બેલેન્સિંગ અથવા મરામત પછી એ જ લોગિંગ સમય અને કામગીરીની સ્થિતિ ફરી લો. ફેલાવો અને સંબંધિત એલાર્મ ચોક્કસ સર્વિસ સ્પેસિફિકેશન મુજબ છે તેની ખાતરી કરો; મૂળ સેલ ડેટા સાચવો.",
                "स्वीकृत बैलेंसिंग या मरम्मत के बाद वही लॉगिंग अवधि और संचालन स्थिति दोहराएँ। फैलाव और संबंधित अलार्म सही सर्विस विनिर्देश में हैं, पुष्टि करें; मूल सेल डेटा सुरक्षित रखें।"
            ),
            localized(
                "Never manually balance cells, bridge sense wires, or probe exposed cell taps. BMS thresholds and acceptable spread are model-specific.",
                "સેલ જાતે બેલેન્સ ન કરો, સેન્સ વાયર જોડીને બાયપાસ ન કરો અને ખુલ્લા સેલ ટૅપ પર પ્રોબ ન લગાવો. BMS મર્યાદા અને માન્ય ફેલાવો મોડેલ મુજબ છે.",
                "सेल को हाथ से बैलेंस न करें, सेंस तार जोड़कर बायपास न करें और खुले सेल टैप पर प्रोब न लगाएँ। BMS सीमा और स्वीकार्य फैलाव मॉडल-विशिष्ट हैं।"
            )
        ),
        "delta-b" to guide(
            localized(
                "Delta B is not a universal battery quantity. A BMS may use B for a vendor-defined balance, block, or other metric; its unit, calculation, and alarm meaning must come from the exact firmware/service documentation.",
                "Delta B બેટરી માટેનું સર્વમાન્ય માપ નથી. BMSમાં B ઉત્પાદક-નિર્ધારિત બેલેન્સ, બ્લોક અથવા અન્ય માપ હોઈ શકે; એકમ, ગણતરી અને એલાર્મનો અર્થ ચોક્કસ ફર્મવેર/સર્વિસ દસ્તાવેજમાં જ તપાસો.",
                "Delta B बैटरी का सार्वभौमिक माप नहीं है। BMS में B निर्माता-परिभाषित बैलेंस, ब्लॉक या अन्य माप हो सकता है; इकाई, गणना और अलार्म का अर्थ सही फ़र्मवेयर/सर्विस दस्तावेज़ से ही जानें।"
            ),
            localized(
                "Keep the exact machine/vehicle model, BMS firmware ID, user manual, diagnostic export, and service contact available. Do not select a meter until the signal and units are known.",
                "ચોક્કસ મશીન/વાહન મોડેલ, BMS ફર્મવેર ID, વપરાશ માર્ગદર્શિકા, ડાયગ્નોસ્ટિક એક્સપોર્ટ અને સર્વિસ સંપર્ક તૈયાર રાખો. સિગ્નલ અને એકમ જાણીતા ન હોય ત્યાં સુધી મીટર પસંદ ન કરો.",
                "सही मशीन/वाहन मॉडल, BMS फ़र्मवेयर ID, उपयोगकर्ता मैनुअल, डायग्नोस्टिक एक्सपोर्ट और सर्विस संपर्क रखें। सिग्नल और इकाई जाने बिना मीटर न चुनें।"
            ),
            localized(
                "Illustrative display only: the diagnostic screen reports Delta B = 7 units at timestamp 10:32. The number and word 'units' are placeholders, not a real limit or expected value.",
                "માત્ર ડિસ્પ્લેનું ઉદાહરણ: ડાયગ્નોસ્ટિક સ્ક્રીન 10:32 સમયે Delta B = 7 units બતાવે છે. આ આંકડો અને 'units' માત્ર ઉદાહરણ છે, વાસ્તવિક મર્યાદા કે અપેક્ષિત મૂલ્ય નહીં.",
                "केवल डिस्प्ले उदाहरण: डायग्नोस्टिक स्क्रीन 10:32 पर Delta B = 7 units दिखाती है। संख्या और 'units' स्थानापन्न उदाहरण हैं, वास्तविक सीमा या अपेक्षित मान नहीं।"
            ),
            localized(
                "Do not infer that a larger or smaller value is better. Confirm the OEM definition, source channel, unit, alarm text, and whether the value is raw, scaled, or calculated before acting.",
                "મોટું કે નાનું મૂલ્ય સારું છે એવું ન માનો. પગલાં પહેલાં ઉત્પાદકની વ્યાખ્યા, સ્રોત ચેનલ, એકમ, એલાર્મ લખાણ અને મૂલ્ય કાચું, સ્કેલ કરેલું કે ગણતરી કરેલું છે તેની ખાતરી કરો.",
                "बड़ा या छोटा मान बेहतर है, ऐसा न मानें। कार्रवाई से पहले निर्माता की परिभाषा, स्रोत चैनल, इकाई, अलार्म पाठ और मान कच्चा, स्केल किया हुआ या गणना किया हुआ है, पुष्टि करें।"
            ),
            localized(
                "Have authorized service personnel reproduce the same operating state, compare the documented reference channel, and confirm the alarm clears after an approved repair. Record the firmware and test conditions.",
                "અધિકૃત સર્વિસ કર્મચારી એ જ કામગીરી સ્થિતિ ફરી બનાવે, દસ્તાવેજિત રેફરન્સ ચેનલ સરખાવે અને માન્ય મરામત પછી એલાર્મ દૂર થાય તેની ખાતરી કરે. ફર્મવેર અને પરીક્ષણ સ્થિતિ નોંધો.",
                "अधिकृत सर्विस कर्मी वही संचालन स्थिति दोहराएँ, दस्तावेज़ित संदर्भ चैनल मिलाएँ और स्वीकृत मरम्मत के बाद अलार्म हटने की पुष्टि करें। फ़र्मवेयर और टेस्ट स्थिति दर्ज करें।"
            ),
            localized(
                "Do not change BMS thresholds, clear a protection to continue operation, or make assumptions from another vendor's Delta B label.",
                "BMS મર્યાદા બદલશો નહીં, કામગીરી ચાલુ રાખવા પ્રોટેક્શન ક્લિયર ન કરો અને બીજા ઉત્પાદકના Delta B પરથી અનુમાન ન કરો.",
                "BMS सीमा न बदलें, संचालन जारी रखने के लिए सुरक्षा साफ न करें और किसी दूसरे निर्माता के Delta B से अनुमान न लगाएँ।"
            )
        ),
        "delta-t" to guide(
            localized(
                "Delta T is the difference between defined temperature channels; calculate max sensor temperature minus min sensor temperature only when the system's channel set and sampling time are known.",
                "Delta T નિર્ધારિત તાપમાન ચેનલો વચ્ચેનો તફાવત છે; ચેનલ સમૂહ અને સેમ્પલ સમય જાણીતા હોય ત્યારે જ મહત્તમ સેન્સર તાપમાનમાંથી ન્યૂનતમ ઘટાડો.",
                "Delta T निर्धारित तापमान चैनलों का अंतर है; चैनल समूह और सैंपल समय ज्ञात होने पर ही अधिकतम सेंसर तापमान में से न्यूनतम घटाएँ।"
            ),
            localized(
                "Use BMS temperature trends, ambient/thermal-system records, an approved scan tool, and calibrated temperature references in the authorized service procedure.",
                "BMS તાપમાન ટ્રેન્ડ, આસપાસના/થર્મલ સિસ્ટમ રેકોર્ડ, માન્ય સ્કેન સાધન અને અધિકૃત સર્વિસ પ્રક્રિયામાં કેલિબ્રેટેડ તાપમાન રેફરન્સ વાપરો.",
                "BMS तापमान ट्रेंड, परिवेश/थर्मल सिस्टम रिकॉर्ड, स्वीकृत स्कैन टूल और अधिकृत सर्विस प्रक्रिया में कैलिब्रेटेड तापमान संदर्भ उपयोग करें।"
            ),
            localized(
                "Illustrative calculation only: sensor A = 33 C, sensor B = 27 C; Delta T = 6 C. These readings do not define a safe operating range.",
                "માત્ર ગણતરીનું ઉદાહરણ: સેન્સર A = 33 C, સેન્સર B = 27 C; Delta T = 6 C. આ રીડિંગ સુરક્ષિત કામગીરી મર્યાદા નક્કી કરતા નથી.",
                "केवल गणना उदाहरण: सेंसर A = 33 C, सेंसर B = 27 C; Delta T = 6 C। ये रीडिंग सुरक्षित संचालन सीमा तय नहीं करतीं।"
            ),
            localized(
                "Compare sensors at similar ambient conditions and during the same charge/load phase. A single outlier, slow response, or implausible jump may indicate a sensor, wiring, cooling-flow, or placement issue; use the maker's criteria.",
                "સમાન વાતાવરણ અને એક જ ચાર્જ/લોડ તબક્કે સેન્સર સરખાવો. એકલુ અલગ રીડિંગ, ધીમો પ્રતિસાદ અથવા અવિશ્વસનીય ફેરફાર સેન્સર, વાયરિંગ, કૂલિંગ પ્રવાહ અથવા સ્થાનની સમસ્યા હોઈ શકે; ઉત્પાદકના માપદંડ વાપરો.",
                "समान परिवेश और एक ही चार्ज/लोड चरण में सेंसर मिलाएँ। अकेला अलग मान, धीमा प्रतिसाद या अविश्वसनीय बदलाव सेंसर, वायरिंग, कूलिंग प्रवाह या स्थान समस्या हो सकता है; निर्माता के मानदंड अपनाएँ।"
            ),
            localized(
                "After approved cooling or sensor repair, repeat the same temperature logging window. Confirm sensor plausibility, trend response, alarms, and thermal-system operation against the model-specific procedure.",
                "માન્ય કૂલિંગ અથવા સેન્સર મરામત પછી એ જ તાપમાન લોગિંગ સમય ફરી લો. મોડેલ મુજબની પ્રક્રિયા સાથે સેન્સર વિશ્વસનીયતા, ટ્રેન્ડ પ્રતિસાદ, એલાર્મ અને થર્મલ કામગીરી ચકાસો.",
                "स्वीकृत कूलिंग या सेंसर मरम्मत के बाद वही तापमान लॉगिंग अवधि दोहराएँ। मॉडल-विशिष्ट प्रक्रिया से सेंसर विश्वसनीयता, ट्रेंड प्रतिक्रिया, अलार्म और थर्मल संचालन जाँचें।"
            ),
            localized(
                "Do not heat, cool, short, or disconnect a battery sensor to force a reading. Stop if a thermal warning is active and follow the vehicle or lab emergency procedure.",
                "રીડિંગ બદલવા બેટરી સેન્સરને ગરમ, ઠંડુ, શોર્ટ અથવા ડિસ્કનેક્ટ ન કરો. થર્મલ ચેતવણી સક્રિય હોય તો બંધ કરો અને વાહન/લેબની ઇમરજન્સી પ્રક્રિયા અનુસરો.",
                "रीडिंग बदलने के लिए बैटरी सेंसर को गर्म, ठंडा, शॉर्ट या डिस्कनेक्ट न करें। तापमान चेतावनी सक्रिय हो तो रोकें और वाहन/लैब की आपात प्रक्रिया मानें।"
            )
        ),
        "bms-error" to guide(
            localized(
                "The BMS samples cell voltage, current, and temperature, estimates state, and commands contactors/charge limits according to configured protections. A generic fault is not a diagnosis.",
                "BMS સેલ વોલ્ટેજ, કરંટ અને તાપમાન માપે છે, સ્થિતિનો અંદાજ કરે છે અને સુરક્ષા મુજબ કોન્ટેક્ટર/ચાર્જ મર્યાદા નિયંત્રિત કરે છે. સામાન્ય ફોલ્ટ પોતે નિદાન નથી.",
                "BMS सेल वोल्टेज, करंट और तापमान मापता है, स्थिति का अनुमान करता है और सुरक्षा के अनुसार कॉन्टैक्टर/चार्ज सीमा नियंत्रित करता है। सामान्य फॉल्ट स्वयं निदान नहीं है।"
            ),
            localized(
                "Use the approved diagnostic scan tool, BMS event/freeze-frame logs, wiring diagrams, and service information. Electrical instruments are for trained technicians using the OEM procedure.",
                "માન્ય ડાયગ્નોસ્ટિક સ્કેન સાધન, BMS ઇવેન્ટ/ફ્રીઝ-ફ્રેમ લોગ, વાયરિંગ ડાયાગ્રામ અને સર્વિસ માહિતી વાપરો. વિદ્યુત સાધનો માત્ર તાલીમપ્રાપ્ત ટેક્નિશિયન OEM પ્રક્રિયા મુજબ વાપરે.",
                "स्वीकृत डायग्नोस्टिक स्कैन टूल, BMS इवेंट/फ्रीज़-फ्रेम लॉग, वायरिंग आरेख और सर्विस जानकारी उपयोग करें। विद्युत उपकरण प्रशिक्षित तकनीशियन OEM प्रक्रिया से चलाएँ।"
            ),
            localized(
                "Illustrative log: code P-example, auxiliary supply 12.4 V, pack current 0 A, one temperature channel unavailable. The code is fictional and values are observations, not pass limits.",
                "સમજ માટેનો લોગ: કોડ P-example, સહાયક પુરવઠો 12.4 V, પેક કરંટ 0 A, એક તાપમાન ચેનલ ઉપલબ્ધ નથી. કોડ કાલ્પનિક છે; મૂલ્યો નિરીક્ષણ છે, પાસ મર્યાદા નહીં.",
                "उदाहरण लॉग: कोड P-example, सहायक सप्लाई 12.4 V, पैक करंट 0 A, एक तापमान चैनल अनुपलब्ध। कोड काल्पनिक है; मान निरीक्षण हैं, पास सीमा नहीं।"
            ),
            localized(
                "Read the full code, status, timestamp, and freeze frame; correlate related voltage, temperature, contactor, and communication faults. Do not replace a part based only on a generic BMS message.",
                "સંપૂર્ણ કોડ, સ્થિતિ, સમય અને ફ્રીઝ-ફ્રેમ વાંચો; સંબંધિત વોલ્ટેજ, તાપમાન, કોન્ટેક્ટર અને સંચાર ફોલ્ટ જોડીને જુઓ. સામાન્ય BMS સંદેશ પરથી જ ભાગ બદલો નહીં.",
                "पूरा कोड, स्थिति, समय और फ्रीज़-फ्रेम पढ़ें; संबंधित वोल्टेज, तापमान, कॉन्टैक्टर और संचार फॉल्ट जोड़कर देखें। केवल सामान्य BMS संदेश से भाग न बदलें।"
            ),
            localized(
                "After the documented repair, run the OEM self-test/drive-cycle or bench validation, rescan all modules, and confirm the original fault does not return under the specified conditions.",
                "દસ્તાવેજિત મરામત પછી OEM સ્વ-પરીક્ષણ/ડ્રાઇવ-સાયકલ અથવા બેન્ચ ચકાસણી કરો, બધા મોડ્યુલ ફરી સ્કેન કરો અને નિર્ધારિત સ્થિતિમાં મૂળ ફોલ્ટ પાછો ન આવે તેની ખાતરી કરો.",
                "दस्तावेज़ित मरम्मत के बाद OEM स्व-परीक्षण/ड्राइव-साइकिल या बेंच सत्यापन करें, सभी मॉड्यूल फिर स्कैन करें और तय स्थिति में मूल फॉल्ट न लौटने की पुष्टि करें।"
            ),
            localized(
                "Never bypass contactors, interlocks, current limits, or BMS protections. Treat high-voltage and stored-energy components as hazardous even when the display is off.",
                "કોન્ટેક્ટર, ઇન્ટરલોક, કરંટ મર્યાદા અથવા BMS સુરક્ષા ક્યારેય બાયપાસ ન કરો. ડિસ્પ્લે બંધ હોય ત્યારે પણ હાઈ-વોલ્ટેજ અને સંગ્રહિત ઊર્જાવાળા ભાગ જોખમી છે.",
                "कॉन्टैक्टर, इंटरलॉक, करंट सीमा या BMS सुरक्षा कभी बायपास न करें। डिस्प्ले बंद होने पर भी हाई-वोल्टेज और संचित ऊर्जा वाले भाग खतरनाक हैं।"
            )
        ),
        "imd-insulation" to guide(
            localized(
                "An insulation monitoring device estimates electrical isolation between the high-voltage system and chassis. A warning can arise from real leakage, moisture, a connected component, or monitor/sensing error.",
                "ઇન્સ્યુલેશન મોનિટરિંગ ઉપકરણ હાઈ-વોલ્ટેજ સિસ્ટમ અને ચેસિસ વચ્ચેનું વિદ્યુત આઇસોલેશન માપે છે. ચેતવણી વાસ્તવિક લીકેજ, ભેજ, જોડાયેલા ભાગ અથવા મોનિટર/સેન્સિંગ ભૂલથી આવી શકે.",
                "इंसुलेशन मॉनिटर हाई-वोल्टेज सिस्टम और चेसिस के बीच विद्युत आइसोलेशन का अनुमान करता है। चेतावनी वास्तविक लीकेज, नमी, जुड़े भाग या मॉनिटर/सेंसिंग त्रुटि से हो सकती है।"
            ),
            localized(
                "Only a qualified high-voltage technician may use the approved scan tool, lockout/tagout kit, PPE, and model-specific insulation test equipment.",
                "માત્ર લાયક હાઈ-વોલ્ટેજ ટેક્નિશિયન માન્ય સ્કેન સાધન, લોકઆઉટ/ટેગઆઉટ કિટ, PPE અને મોડેલ મુજબનું ઇન્સ્યુલેશન ટેસ્ટ સાધન વાપરે.",
                "केवल योग्य हाई-वोल्टेज तकनीशियन स्वीकृत स्कैन टूल, लॉकआउट/टैगआउट किट, PPE और मॉडल-विशिष्ट इंसुलेशन टेस्ट उपकरण उपयोग करे।"
            ),
            localized(
                "Illustrative display: an IMD reports 'isolation warning' after rain; no resistance value is provided. Do not invent or infer an insulation-resistance pass threshold.",
                "માત્ર ઉદાહરણ: વરસાદ પછી IMD 'isolation warning' બતાવે છે; કોઈ રેઝિસ્ટન્સ મૂલ્ય આપ્યું નથી. ઇન્સ્યુલેશન રેઝિસ્ટન્સની પાસ મર્યાદા અનુમાનથી ન બનાવો.",
                "उदाहरण: बारिश के बाद IMD 'isolation warning' दिखाता है; कोई रेज़िस्टेंस मान नहीं दिया गया। इंसुलेशन रेज़िस्टेंस की पास सीमा अनुमान से न बनाएँ।"
            ),
            localized(
                "Preserve the exact code and conditions, then follow the OEM isolation procedure. Moisture correlation is a clue, not proof; do not touch exposed parts or perform live measurements.",
                "ચોક્કસ કોડ અને સ્થિતિ સાચવો, પછી OEM આઇસોલેશન પ્રક્રિયા અનુસરો. ભેજ સાથેનો સંબંધ સંકેત છે, પુરાવો નહીં; ખુલ્લા ભાગ સ્પર્શો નહીં કે ચાલુ સ્થિતિમાં માપ ન કરો.",
                "सटीक कोड और स्थिति सुरक्षित रखें, फिर OEM आइसोलेशन प्रक्रिया मानें। नमी से संबंध संकेत है, प्रमाण नहीं; खुले भाग न छुएँ और चालू अवस्था में माप न करें।"
            ),
            localized(
                "After qualified repair and required isolation checks, clear faults only as directed, run the prescribed self-test, and document the test instrument, calibration status, and results.",
                "લાયક મરામત અને જરૂરી આઇસોલેશન તપાસ પછી સૂચના મુજબ જ ફોલ્ટ ક્લિયર કરો, નિર્ધારિત સ્વ-પરીક્ષણ કરો અને સાધન, કેલિબ્રેશન સ્થિતિ તથા પરિણામ નોંધો.",
                "योग्य मरम्मत और आवश्यक आइसोलेशन जाँच के बाद निर्देशानुसार ही फॉल्ट साफ करें, निर्धारित स्व-परीक्षण चलाएँ और उपकरण, कैलिब्रेशन स्थिति तथा परिणाम दर्ज करें।"
            ),
            localized(
                "Stop charging/use and keep clear of exposed high-voltage parts. Do not use a generic megohmmeter procedure on a connected battery; the wrong test voltage can damage electronics or injure people.",
                "ચાર્જિંગ/ઉપયોગ બંધ કરો અને ખુલ્લા હાઈ-વોલ્ટેજ ભાગોથી દૂર રહો. જોડાયેલી બેટરી પર સામાન્ય મેગોહ્મમીટર પ્રક્રિયા ન કરો; ખોટું ટેસ્ટ વોલ્ટેજ ઇલેક્ટ્રોનિક્સને નુકસાન અથવા ઇજા કરી શકે.",
                "चार्जिंग/उपयोग रोकें और खुले हाई-वोल्टेज भागों से दूर रहें। जुड़ी बैटरी पर सामान्य मेगोह्ममीटर प्रक्रिया न करें; गलत टेस्ट वोल्टेज इलेक्ट्रॉनिक्स को नुकसान या चोट पहुँचा सकता है।"
            )
        ),
        "soc-error" to guide(
            localized(
                "SOC is an estimate based on current integration, voltage/model data, temperature, and learned capacity. It is not a direct fuel-gauge measurement and can diverge after resets, aging, or sensor errors.",
                "SOC કરંટની ગણતરી, વોલ્ટેજ/મોડેલ ડેટા, તાપમાન અને શીખેલી ક્ષમતા પરથી અંદાજ છે. તે સીધું માપ નથી અને રીસેટ, જૂની બેટરી અથવા સેન્સર ભૂલથી અલગ પડી શકે.",
                "SOC करंट गणना, वोल्टेज/मॉडल डेटा, तापमान और सीखी क्षमता से निकला अनुमान है। यह सीधा माप नहीं और रीसेट, उम्र या सेंसर त्रुटि से अलग हो सकता है।"
            ),
            localized(
                "Compare dashboard and approved-app values, BMS charge/discharge logs, trip energy, and recent service/reset history. Do not use unapproved probes or apps.",
                "ડેશબોર્ડ અને માન્ય એપના મૂલ્યો, BMS ચાર્જ/ડિસ્ચાર્જ લોગ, પ્રવાસ ઊર્જા અને તાજેતરનો સર્વિસ/રીસેટ ઇતિહાસ સરખાવો. અજાણ્યા પ્રોબ અથવા એપ વાપરશો નહીં.",
                "डैशबोर्ड और स्वीकृत ऐप मान, BMS चार्ज/डिस्चार्ज लॉग, यात्रा ऊर्जा और हाल का सर्विस/रीसेट इतिहास मिलाएँ। अनधिकृत प्रोब या ऐप न उपयोग करें।"
            ),
            localized(
                "Illustrative observation: dashboard 45%, approved app 42%, after a recent 12 km drive. These readings alone do not establish which estimate is correct.",
                "સમજ માટેનું નિરીક્ષણ: તાજેતરની 12 km મુસાફરી પછી ડેશબોર્ડ 45%, માન્ય એપ 42% બતાવે છે. માત્ર આથી કયો અંદાજ સાચો તે નક્કી થતું નથી.",
                "उदाहरण निरीक्षण: हाल की 12 km यात्रा के बाद डैशबोर्ड 45%, स्वीकृत ऐप 42% दिखाता है। केवल इससे सही अनुमान तय नहीं होता।"
            ),
            localized(
                "Compare trend and energy use over repeated, similar conditions. Sudden jumps suggest estimation, sensing, communications, or configuration issues; use only the maker's calibration method.",
                "સમાન સ્થિતિમાં વારંવારના ટ્રેન્ડ અને ઊર્જા વપરાશ સરખાવો. અચાનક ફેરફાર અંદાજ, સેન્સિંગ, સંચાર અથવા કન્ફિગરેશન સમસ્યા હોઈ શકે; ઉત્પાદકની કેલિબ્રેશન રીત જ વાપરો.",
                "समान स्थितियों में बार-बार के ट्रेंड और ऊर्जा उपयोग मिलाएँ। अचानक बदलाव अनुमान, सेंसिंग, संचार या कॉन्फ़िगरेशन समस्या हो सकता है; निर्माता की कैलिब्रेशन विधि ही अपनाएँ।"
            ),
            localized(
                "After documented calibration or repair, complete the specified learning/charge cycle only if the manufacturer directs it; compare displays, logs, and usable energy without deliberate deep discharge.",
                "દસ્તાવેજિત કેલિબ્રેશન/મરામત પછી ઉત્પાદક કહે ત્યારે જ નિર્ધારિત લર્નિંગ/ચાર્જ ચક્ર કરો; ઇરાદાપૂર્વક ઊંડું ડિસ્ચાર્જ કર્યા વિના ડિસ્પ્લે, લોગ અને ઉપયોગી ઊર્જા સરખાવો.",
                "दस्तावेज़ित कैलिब्रेशन/मरम्मत के बाद निर्माता कहे तभी निर्धारित लर्निंग/चार्ज चक्र करें; जानबूझकर गहरा डिस्चार्ज किए बिना डिस्प्ले, लॉग और उपयोगी ऊर्जा मिलाएँ।"
            ),
            localized(
                "Do not repeatedly reset the BMS or fully discharge the pack to force recalibration. Stop if SOC errors accompany shutdown, voltage, or temperature warnings.",
                "SOC સુધારવા BMS વારંવાર રીસેટ ન કરો અને પેક સંપૂર્ણ ખાલી ન કરો. SOC સાથે શટડાઉન, વોલ્ટેજ અથવા તાપમાન ચેતવણી હોય તો બંધ કરો.",
                "SOC ठीक करने के लिए BMS बार-बार रीसेट न करें और पैक पूरा खाली न करें। SOC के साथ शटडाउन, वोल्टेज या तापमान चेतावनी हो तो रोकें।"
            )
        ),
        "capacity-low" to guide(
            localized(
                "Usable capacity is the charge or energy delivered over a defined test window and conditions. Range estimates also depend on route, speed, load, weather, and vehicle energy use.",
                "ઉપયોગી ક્ષમતા નિર્ધારિત પરીક્ષણ સમય અને સ્થિતિમાં મળતો ચાર્જ અથવા ઊર્જા છે. રેન્જ માર્ગ, ગતિ, લોડ, હવામાન અને વાહન ઊર્જા વપરાશ પર પણ આધારિત છે.",
                "उपयोगी क्षमता तय परीक्षण अवधि और स्थितियों में मिली चार्ज या ऊर्जा है। रेंज मार्ग, गति, लोड, मौसम और वाहन ऊर्जा उपयोग पर भी निर्भर है।"
            ),
            localized(
                "Use OEM battery-health diagnostics or a qualified lab cycler, calibrated current/voltage measurement, temperature logging, and the exact cell/pack test procedure.",
                "OEM બેટરી-હેલ્થ નિદાન અથવા લાયક લેબ સાયક્લર, કેલિબ્રેટેડ કરંટ/વોલ્ટેજ માપ, તાપમાન લોગ અને ચોક્કસ સેલ/પેક પરીક્ષણ પ્રક્રિયા વાપરો.",
                "OEM बैटरी-हेल्थ निदान या योग्य लैब साइकलर, कैलिब्रेटेड करंट/वोल्टेज माप, तापमान लॉग और सही सेल/पैक परीक्षण प्रक्रिया उपयोग करें।"
            ),
            localized(
                "Illustrative calculation only: a hypothetical 50 Ah rated cell returns 41 Ah under its specified test; ratio = 41/50 x 100 = 82%. This is not a state-of-health threshold.",
                "માત્ર ગણતરીનું ઉદાહરણ: કલ્પિત 50 Ah રેટેડ સેલ નિર્ધારિત પરીક્ષણમાં 41 Ah આપે; ગુણોત્તર = 41/50 x 100 = 82%. આ હેલ્થ મર્યાદા નથી.",
                "केवल गणना उदाहरण: काल्पनिक 50 Ah रेटेड सेल तय टेस्ट में 41 Ah देता है; अनुपात = 41/50 x 100 = 82%। यह स्वास्थ्य सीमा नहीं है।"
            ),
            localized(
                "Compare only tests with matching temperature, rest, current, and voltage endpoints. A changed route or cold weather can reduce range without proving capacity loss; compare repeatable capacity-test records.",
                "સમાન તાપમાન, આરામ, કરંટ અને વોલ્ટેજ અંતબિંદુવાળા પરીક્ષણો જ સરખાવો. બદલાયેલ માર્ગ કે ઠંડીથી રેન્જ ઘટી શકે, ક્ષમતા ઘટી હોવાનું સાબિત થતું નથી; પુનરાવર્તિત ક્ષમતા ટેસ્ટ સરખાવો.",
                "समान तापमान, विश्राम, करंट और वोल्टेज अंतिम बिंदु वाले टेस्ट ही मिलाएँ। बदला मार्ग या ठंड रेंज घटा सकती है, क्षमता हानि सिद्ध नहीं करती; दोहराए जा सकने वाले क्षमता टेस्ट मिलाएँ।"
            ),
            localized(
                "Repeat the maker's capacity procedure with calibrated equipment and a stable thermal condition; confirm the result is repeatable and review imbalance, self-discharge, and measurement uncertainty before repair decisions.",
                "કેલિબ્રેટેડ સાધન અને સ્થિર તાપમાનમાં ઉત્પાદકની ક્ષમતા પ્રક્રિયા ફરી કરો; પરિણામ પુનરાવર્તિત છે તેની ખાતરી કરો અને મરામત પહેલાં અસંતુલન, સ્વ-ડિસ્ચાર્જ તથા માપ અનિશ્ચિતતા તપાસો.",
                "कैलिब्रेटेड उपकरण और स्थिर ताप स्थिति में निर्माता की क्षमता प्रक्रिया दोहराएँ; परिणाम दोहराने योग्य हो और मरम्मत निर्णय से पहले असंतुलन, स्व-डिस्चार्ज और माप अनिश्चितता देखें।"
            ),
            localized(
                "Do not intentionally over-discharge a vehicle pack or use a charger to force a capacity test. Pack testing belongs to trained personnel with the correct protection and emergency controls.",
                "ક્ષમતા તપાસવા વાહન પેકને ઇરાદાપૂર્વક ઓવર-ડિસ્ચાર્જ ન કરો અને ચાર્જરથી દબાણપૂર્વક ટેસ્ટ ન કરો. યોગ્ય સુરક્ષા અને ઇમરજન્સી નિયંત્રણ સાથે તાલીમપ્રાપ્ત કર્મચારી જ પેક ટેસ્ટ કરે.",
                "क्षमता जाँचने के लिए वाहन पैक को जानबूझकर ओवर-डिस्चार्ज न करें और चार्जर से जबरन टेस्ट न करें। सही सुरक्षा और आपात नियंत्रण के साथ प्रशिक्षित कर्मी ही पैक टेस्ट करें।"
            )
        ),
        "temperature-ntc" to guide(
            localized(
                "An NTC thermistor's resistance decreases as its temperature rises; the BMS converts a measured signal using a sensor curve. Wrong curve, open/short wiring, placement, or poor thermal contact can distort temperature.",
                "NTC થર્મિસ્ટરનું તાપમાન વધે ત્યારે તેનો પ્રતિકાર ઘટે છે; BMS સેન્સર વળાંકથી સિગ્નલને તાપમાનમાં ફેરવે છે. ખોટો વળાંક, ખુલ્લું/શોર્ટ વાયરિંગ, સ્થાન અથવા નબળો સંપર્ક રીડિંગ બગાડી શકે.",
                "ताप बढ़ने पर NTC थर्मिस्टर का प्रतिरोध घटता है; BMS सेंसर कर्व से सिग्नल को तापमान में बदलता है। गलत कर्व, खुली/शॉर्ट वायरिंग, स्थान या खराब संपर्क रीडिंग बिगाड़ सकते हैं।"
            ),
            localized(
                "Use BMS sensor trends, the correct wiring diagram, an approved scan tool, and a traceable temperature reference. Resistance tests are technician-only and require the sensor curve.",
                "BMS સેન્સર ટ્રેન્ડ, યોગ્ય વાયરિંગ ડાયાગ્રામ, માન્ય સ્કેન સાધન અને ટ્રેસેબલ તાપમાન રેફરન્સ વાપરો. રેઝિસ્ટન્સ ટેસ્ટ માત્ર ટેક્નિશિયન કરે અને સેન્સર વળાંક જરૂરી છે.",
                "BMS सेंसर ट्रेंड, सही वायरिंग आरेख, स्वीकृत स्कैन टूल और ट्रेसेबल तापमान संदर्भ उपयोग करें। रेज़िस्टेंस टेस्ट तकनीशियन ही करे और सेंसर कर्व आवश्यक है।"
            ),
            localized(
                "Illustrative readings at one stable condition: three channels show 27.1 C, 27.3 C, and 27.2 C; another reports an open-circuit flag. These are sample observations, not acceptance limits.",
                "એક સ્થિર સ્થિતિના નમૂના રીડિંગ: ત્રણ ચેનલ 27.1 C, 27.3 C અને 27.2 C બતાવે; બીજી open-circuit flag આપે. આ નિરીક્ષણના ઉદાહરણ છે, સ્વીકાર મર્યાદા નહીં.",
                "एक स्थिर स्थिति के उदाहरण: तीन चैनल 27.1 C, 27.3 C और 27.2 C दिखाएँ; एक अन्य open-circuit flag दे। ये नमूना निरीक्षण हैं, स्वीकृति सीमा नहीं।"
            ),
            localized(
                "Compare channels with ambient and neighboring sensors over time. An extreme fixed value, jump, or slow response may be wiring, conversion, or placement related; confirm with the correct sensor curve and service criteria.",
                "સમય સાથે ચેનલોને આસપાસના અને નજીકના સેન્સર સાથે સરખાવો. સ્થિર અતિશય મૂલ્ય, અચાનક ફેરફાર અથવા ધીમો પ્રતિસાદ વાયરિંગ, રૂપાંતર અથવા સ્થાન સમસ્યા હોઈ શકે; યોગ્ય સેન્સર વળાંક અને સર્વિસ માપદંડથી ખાતરી કરો.",
                "समय के साथ चैनलों को परिवेश और पास के सेंसर से मिलाएँ। स्थिर चरम मान, अचानक बदलाव या धीमा प्रतिसाद वायरिंग, रूपांतरण या स्थान समस्या हो सकता है; सही सेंसर कर्व और सर्विस मानदंड से पुष्टि करें।"
            ),
            localized(
                "After sensor/wiring repair, compare the sensor with a traceable reference at the documented test points, verify plausible live response, and confirm the BMS thermal fault remains cleared.",
                "સેન્સર/વાયરિંગ મરામત પછી દસ્તાવેજિત પરીક્ષણ બિંદુએ ટ્રેસેબલ રેફરન્સ સાથે સરખાવો, જીવંત પ્રતિસાદ વિશ્વસનીય છે તેની ખાતરી કરો અને BMS થર્મલ ફોલ્ટ દૂર રહે તે ચકાસો.",
                "सेंसर/वायरिंग मरम्मत के बाद दस्तावेज़ित परीक्षण बिंदु पर ट्रेसेबल संदर्भ से मिलाएँ, लाइव प्रतिक्रिया विश्वसनीय हो और BMS तापमान फॉल्ट न लौटे, पुष्टि करें।"
            ),
            localized(
                "Do not heat or cool a battery to test a sensor, short sensor pins, or open a sealed pack. Follow thermal stop instructions and use qualified service.",
                "સેન્સર તપાસવા બેટરી ગરમ/ઠંડી ન કરો, સેન્સર પિન શોર્ટ ન કરો અને સીલ કરેલો પેક ખોલશો નહીં. તાપમાન અંગેની રોક સૂચનાઓ અનુસરો અને લાયક સર્વિસ લો.",
                "सेंसर जाँचने के लिए बैटरी गर्म/ठंडी न करें, सेंसर पिन शॉर्ट न करें और सीलबंद पैक न खोलें। तापमान रोक निर्देश मानें और योग्य सर्विस लें।"
            )
        ),
        "eol-testing" to guide(
            localized(
                "End-of-line testing verifies a product against a controlled, model-specific production sequence. Station, fixture, software revision, and calibration status are part of the measurement system.",
                "EOL પરીક્ષણ નિયંત્રિત, મોડેલ-વિશિષ્ટ ઉત્પાદન ક્રમ સામે ઉત્પાદન ચકાસે છે. સ્ટેશન, ફિક્સચર, સોફ્ટવેર આવૃત્તિ અને કેલિબ્રેશન માપન વ્યવસ્થાનો ભાગ છે.",
                "EOL परीक्षण नियंत्रित, मॉडल-विशिष्ट उत्पादन क्रम के विरुद्ध उत्पाद जाँचता है। स्टेशन, फिक्सचर, सॉफ़्टवेयर संस्करण और कैलिब्रेशन मापन व्यवस्था का हिस्सा हैं।"
            ),
            localized(
                "Use the released work instruction, calibrated station/fixture, traceable reference artifacts, barcode/serial traceability, and authorized result database.",
                "મંજૂર વર્ક સૂચના, કેલિબ્રેટેડ સ્ટેશન/ફિક્સચર, ટ્રેસેબલ રેફરન્સ, બારકોડ/સીરિયલ ટ્રેસેબિલિટી અને અધિકૃત પરિણામ ડેટાબેઝ વાપરો.",
                "जारी कार्य निर्देश, कैलिब्रेटेड स्टेशन/फिक्सचर, ट्रेसेबल संदर्भ, बारकोड/सीरियल ट्रेसबिलिटी और अधिकृत परिणाम डेटाबेस उपयोग करें।"
            ),
            localized(
                "Illustrative record: unit U-001, step 'voltage channel check', measured 3.31 V, expected window from controlled spec, outcome FAIL. The example deliberately supplies no universal acceptance window.",
                "સમજ માટેનો રેકોર્ડ: યુનિટ U-001, પગલું 'વોલ્ટેજ ચેનલ તપાસ', માપ 3.31 V, નિયંત્રિત સ્પેસિફિકેશન મુજબ અપેક્ષિત રેન્જ, પરિણામ FAIL. ઉદાહરણમાં સર્વમાન્ય સ્વીકાર રેન્જ નથી.",
                "उदाहरण रिकॉर्ड: यूनिट U-001, चरण 'वोल्टेज चैनल जाँच', माप 3.31 V, नियंत्रित विनिर्देश की अपेक्षित सीमा, परिणाम FAIL। उदाहरण में कोई सार्वभौमिक स्वीकृति सीमा नहीं है।"
            ),
            localized(
                "Check sequence/version, fixture contact, instrument status, communication, and raw data before classifying a unit fault. Preserve the first failure; never force PASS or compare to an obsolete limit.",
                "યુનિટ ફોલ્ટ નક્કી કરતાં પહેલાં ક્રમ/આવૃત્તિ, ફિક્સચર સંપર્ક, સાધનની સ્થિતિ, સંચાર અને મૂળ ડેટા તપાસો. પ્રથમ નિષ્ફળતા સાચવો; PASS દબાણથી ન આપો અને જૂની મર્યાદા ન વાપરો.",
                "यूनिट फॉल्ट तय करने से पहले क्रम/संस्करण, फिक्सचर संपर्क, उपकरण स्थिति, संचार और मूल डेटा जाँचें। पहली विफलता सुरक्षित रखें; जबरन PASS न करें और पुरानी सीमा न लें।"
            ),
            localized(
                "After a confirmed station or product correction, rerun only the released test steps under valid calibration. Link retest data to the original serial/lot and verify all mandatory records are complete.",
                "સ્ટેશન અથવા ઉત્પાદનની ખાતરી થયેલી સુધારણા પછી માન્ય કેલિબ્રેશન હેઠળ મંજૂર ટેસ્ટ પગલાં જ ફરી કરો. ફરી ટેસ્ટ ડેટા મૂળ સીરિયલ/લોટ સાથે જોડો અને બધા જરૂરી રેકોર્ડ પૂર્ણ છે તેની ખાતરી કરો.",
                "स्टेशन या उत्पाद सुधार की पुष्टि के बाद वैध कैलिब्रेशन में जारी टेस्ट चरण ही दोहराएँ। रीटेस्ट डेटा मूल सीरियल/लॉट से जोड़ें और सभी आवश्यक रिकॉर्ड पूरे हों, पुष्टि करें।"
            ),
            localized(
                "Follow production lockout, electrical, pressure, and interlock rules. Do not bypass guards, defeat a test limit, or rework a battery outside the approved quality process.",
                "ઉત્પાદન લોકઆઉટ, વિદ્યુત, દબાણ અને ઇન્ટરલોક નિયમો અનુસરો. ગાર્ડ બાયપાસ ન કરો, ટેસ્ટ મર્યાદા હરાવો નહીં અને મંજૂર ગુણવત્તા પ્રક્રિયા બહાર બેટરી રીવર્ક ન કરો.",
                "उत्पादन लॉकआउट, विद्युत, दबाव और इंटरलॉक नियम मानें। गार्ड बायपास न करें, टेस्ट सीमा निष्क्रिय न करें और स्वीकृत गुणवत्ता प्रक्रिया के बाहर बैटरी रीवर्क न करें।"
            )
        )
    )

    val additionalEntries = listOf(
        BatteryErrorEntry(
            id = "cell-chemistry",
            title = localized("Cell Chemistry: LFP and NMC", "સેલ રસાયણ: LFP અને NMC", "सेल रसायन: LFP और NMC"),
            aliases = listOf("LFP", "LiFePO4", "lithium iron phosphate", "NMC", "NCM", "nickel manganese cobalt", "cell types", "રસાયણ", "रसायन"),
            meaning = localized(
                "LFP (lithium iron phosphate) and NMC (nickel-manganese-cobalt) are different lithium-ion cathode chemistries. They differ in voltage curves, energy density, thermal behavior, and charge limits; the exact cell datasheet governs.",
                "LFP (લિથિયમ આયર્ન ફોસ્ફેટ) અને NMC (નિકલ-મેંગેનીઝ-કોબાલ્ટ) અલગ લિથિયમ-આયન રસાયણ છે. વોલ્ટેજ વળાંક, ઊર્જા ઘનતા, થર્મલ વર્તન અને ચાર્જ મર્યાદા અલગ હોય છે; ચોક્કસ સેલ ડેટાશીટ જ માન્ય છે.",
                "LFP (लिथियम आयरन फॉस्फेट) और NMC (निकेल-मैंगनीज़-कोबाल्ट) अलग लिथियम-आयन रसायन हैं। वोल्टेज कर्व, ऊर्जा घनत्व, तापीय व्यवहार और चार्ज सीमाएँ अलग होती हैं; सही सेल डेटाशीट निर्णायक है।"
            ),
            causes = listOf(
                localized("Mixing chemistries, models, ages, or charge profiles can cause imbalance and unsafe operation.", "અલગ રસાયણ, મોડેલ, ઉંમર અથવા ચાર્જ પ્રોફાઇલ ભેળવવાથી અસંતુલન અને જોખમી કામગીરી થઈ શકે.", "अलग रसायन, मॉडल, उम्र या चार्ज प्रोफ़ाइल मिलाने से असंतुलन और असुरक्षित संचालन हो सकता है।"),
                localized("A flat LFP voltage plateau can make voltage-only SOC estimates uncertain; NMC voltage also varies with load and temperature.", "LFPનો સપાટ વોલ્ટેજ પટ્ટો માત્ર વોલ્ટેજથી SOC અંદાજ અનિશ્ચિત બનાવે; NMC વોલ્ટેજ પણ લોડ અને તાપમાનથી બદલાય.", "LFP का सपाट वोल्टेज क्षेत्र केवल वोल्टेज से SOC अनुमान कठिन करता है; NMC वोल्टेज भी लोड और तापमान से बदलता है।")
            ),
            checks = listOf(
                localized("Read the cell label, exact model, chemistry, datasheet revision, and pack/BMS configuration before selecting a charger or test profile.", "ચાર્જર અથવા ટેસ્ટ પ્રોફાઇલ પસંદ કરતાં પહેલાં સેલ લેબલ, ચોક્કસ મોડેલ, રસાયણ, ડેટાશીટ આવૃત્તિ અને પેક/BMS કન્ફિગરેશન વાંચો.", "चार्जर या टेस्ट प्रोफ़ाइल चुनने से पहले सेल लेबल, सही मॉडल, रसायन, डेटाशीट संस्करण और पैक/BMS कॉन्फ़िगरेशन पढ़ें।"),
                localized("Compare voltage only at recorded SOC, current, temperature, and rest time; inspect trend data instead of treating one reading as chemistry identification.", "નોંધેલા SOC, કરંટ, તાપમાન અને આરામ સમયે જ વોલ્ટેજ સરખાવો; એક રીડિંગથી રસાયણ ઓળખવાને બદલે ટ્રેન્ડ તપાસો.", "दर्ज SOC, करंट, तापमान और विश्राम समय पर ही वोल्टेज मिलाएँ; एक रीडिंग से रसायन पहचानने के बजाय ट्रेंड देखें।"),
                localized("Confirm chemistry and series count with the manufacturer documentation and qualified pack technician.", "ઉત્પાદક દસ્તાવેજ અને લાયક પેક ટેક્નિશિયનથી રસાયણ અને સીરિઝ ગણતરી ખાતરી કરો.", "निर्माता दस्तावेज़ और योग्य पैक तकनीशियन से रसायन और सीरीज़ संख्या की पुष्टि करें।")
            ),
            troubleshooting = listOf(localized("If a profile or label conflicts with the BMS configuration, quarantine the work and resolve identity from traceable records; do not guess chemistry from voltage.", "પ્રોફાઇલ અથવા લેબલ BMS કન્ફિગરેશનથી જુદું હોય તો કામ રોકી ટ્રેસેબલ રેકોર્ડથી ઓળખ ઉકેલો; વોલ્ટેજ પરથી રસાયણ અનુમાનશો નહીં.", "प्रोफ़ाइल या लेबल BMS कॉन्फ़िगरेशन से अलग हो तो काम रोककर ट्रेसेबल रिकॉर्ड से पहचान स्पष्ट करें; वोल्टेज से रसायन न अनुमानें।")),
            correctiveActions = listOf(localized("Use only a charger, BMS, and operating window explicitly approved for the exact cell and pack; never mix LFP and NMC in one series string.", "ચોક્કસ સેલ અને પેક માટે સ્પષ્ટ મંજૂર ચાર્જર, BMS અને કામગીરી વિન્ડો જ વાપરો; એક સીરિઝમાં LFP અને NMC ભેળવશો નહીં.", "सही सेल और पैक के लिए स्पष्ट रूप से स्वीकृत चार्जर, BMS और संचालन विंडो ही अपनाएँ; एक सीरीज़ में LFP और NMC न मिलाएँ।")),
            practicalSections = guide(
                localized("Both chemistries store energy by reversible lithium-ion movement, but electrode materials produce different voltage/temperature behavior and require chemistry-matched control.", "બંને રસાયણો પુનઃપ્રવર્તી લિથિયમ-આયન ગતિથી ઊર્જા સંગ્રહે છે, પરંતુ ઇલેક્ટ્રોડ સામગ્રીથી વોલ્ટેજ/તાપમાન વર્તન જુદું થાય છે અને મેળ ખાતું નિયંત્રણ જરૂરી છે.", "दोनों रसायन प्रतिवर्ती लिथियम-आयन गति से ऊर्जा रखते हैं, पर इलेक्ट्रोड सामग्री से वोल्टेज/ताप व्यवहार बदलता है और उसी के अनुरूप नियंत्रण चाहिए।"),
                localized("Cell datasheet, chemistry-specific approved cycler/charger, calibrated voltage/current logger, thermal chamber where specified, and traceability records.", "સેલ ડેટાશીટ, રસાયણ-વિશિષ્ટ મંજૂર સાયક્લર/ચાર્જર, કેલિબ્રેટેડ વોલ્ટેજ/કરંટ લોગર, જરૂરી હોય તો થર્મલ ચેમ્બર અને ટ્રેસેબિલિટી રેકોર્ડ.", "सेल डेटाशीट, रसायन-विशिष्ट स्वीकृत साइकलर/चार्जर, कैलिब्रेटेड वोल्टेज/करंट लॉगर, जहाँ तय हो ताप कक्ष और ट्रेसबिलिटी रिकॉर्ड।"),
                localized("Illustrative resting observations: one identified LFP cell reads 3.23 V; one identified NMC cell reads 3.72 V. These examples neither define full/empty voltage nor identify an unknown cell.", "સમજ માટેના આરામ રીડિંગ: ઓળખાયેલ LFP સેલ 3.23 V અને ઓળખાયેલ NMC સેલ 3.72 V બતાવે. આ પૂર્ણ/ખાલી વોલ્ટેજ નથી અને અજાણ્યો સેલ ઓળખતા નથી.", "उदाहरण विश्राम रीडिंग: पहचाना LFP सेल 3.23 V और पहचाना NMC सेल 3.72 V दिखाता है। ये पूर्ण/खाली वोल्टेज तय नहीं करते और अज्ञात सेल की पहचान नहीं करते।"),
                localized("LFP often has a flatter mid-SOC voltage curve; NMC typically shows a more sloped curve. Neither voltage alone establishes SOC, health, or a safe limit.", "LFPનો મધ્ય SOC વોલ્ટેજ વળાંક ઘણીવાર વધુ સપાટ હોય છે; NMCનો વળાંક સામાન્ય રીતે વધુ ઢાળવાળો હોય છે. માત્ર વોલ્ટેજથી SOC, હેલ્થ કે સુરક્ષિત મર્યાદા નક્કી થતી નથી.", "LFP का मध्य-SOC वोल्टेज कर्व अक्सर अधिक सपाट होता है; NMC कर्व आमतौर पर अधिक ढलानदार होता है। केवल वोल्टेज से SOC, स्वास्थ्य या सुरक्षित सीमा तय नहीं होती।"),
                localized("Verify identity, compare matched-condition traces with the exact datasheet, and confirm the intended BMS and charger profile before release.", "ઓળખ ખાતરી કરો, સમાન સ્થિતિના ટ્રેસ ચોક્કસ ડેટાશીટ સાથે સરખાવો અને રિલીઝ પહેલાં યોગ્ય BMS/ચાર્જર પ્રોફાઇલ ખાતરી કરો.", "पहचान जाँचें, समान स्थिति के ट्रेस सही डेटाशीट से मिलाएँ और रिलीज़ से पहले सही BMS/चार्जर प्रोफ़ाइल की पुष्टि करें।"),
                localized("Do not charge an unidentified, damaged, swollen, hot, or leaking cell. Chemistry labels and example voltages are not permission to build or service a pack.", "અજાણ્યો, નુકસાન પામેલો, ફૂલેલો, ગરમ અથવા લીક થતો સેલ ચાર્જ ન કરો. રસાયણ લેબલ અને ઉદાહરણ વોલ્ટેજ પેક બનાવવાની/સર્વિસ કરવાની મંજૂરી નથી.", "अज्ञात, क्षतिग्रस्त, फूले, गर्म या रिसते सेल को चार्ज न करें। रसायन लेबल और उदाहरण वोल्टेज पैक बनाने/सर्विस की अनुमति नहीं हैं।")
            )
        ),
        BatteryErrorEntry(
            id = "cell-voltage",
            title = localized("Cell, Charge and Cut-off Voltage", "સેલ, ચાર્જ અને કટ-ઓફ વોલ્ટેજ", "सेल, चार्ज और कट-ऑफ वोल्टेज"),
            aliases = listOf("cell voltage", "charge voltage", "cutoff voltage", "cut-off", "upper limit", "lower limit", "ચાર્જ વોલ્ટેજ", "चार्ज वोल्टेज"),
            meaning = localized("Cell voltage is measured across one cell; charge voltage is the controlled charger target and cut-off is the documented protection/test endpoint. These values depend on exact chemistry and model.", "સેલ વોલ્ટેજ એક સેલ પર માપાય છે; ચાર્જ વોલ્ટેજ નિયંત્રિત ચાર્જર લક્ષ્ય અને કટ-ઓફ દસ્તાવેજિત સુરક્ષા/ટેસ્ટ અંતબિંદુ છે. મૂલ્યો ચોક્કસ રસાયણ અને મોડેલ પર આધારિત છે.", "सेल वोल्टेज एक सेल पर मापा जाता है; चार्ज वोल्टेज नियंत्रित चार्जर लक्ष्य और कट-ऑफ दस्तावेज़ित सुरक्षा/टेस्ट अंतिम बिंदु है। मान सही रसायन और मॉडल पर निर्भर हैं।"),
            causes = listOf(localized("Wrong chemistry/profile, calibration error, sensor wiring, or charger/BMS mismatch can cause apparent or real over/under-voltage.", "ખોટું રસાયણ/પ્રોફાઇલ, કેલિબ્રેશન ભૂલ, સેન્સર વાયરિંગ અથવા ચાર્જર/BMS અસંગતતા ખોટું કે વાસ્તવિક ઓવર/અંડર વોલ્ટેજ સર્જે.", "गलत रसायन/प्रोफ़ाइल, कैलिब्रेशन त्रुटि, सेंसर वायरिंग या चार्जर/BMS असंगति गलत या वास्तविक ओवर/अंडर-वोल्टेज दे सकती है।")),
            checks = listOf(localized("Identify exact cell model and use the datasheet revision applicable to that lot.", "ચોક્કસ સેલ મોડેલ ઓળખી તે લોટ માટેની ડેટાશીટ આવૃત્તિ વાપરો.", "सही सेल मॉडल पहचानें और उस लॉट पर लागू डेटाशीट संस्करण लें।"), localized("Record voltage, current, temperature, SOC, rest time, and measurement instrument status.", "વોલ્ટેજ, કરંટ, તાપમાન, SOC, આરામ સમય અને માપ સાધનની સ્થિતિ નોંધો.", "वोल्टेज, करंट, तापमान, SOC, विश्राम समय और मापन उपकरण स्थिति दर्ज करें।"), localized("Have an authorized technician compare charger/BMS settings with the documented cell and pack profile.", "અધિકૃત ટેક્નિશિયન પાસે ચાર્જર/BMS સેટિંગ દસ્તાવેજિત સેલ અને પેક પ્રોફાઇલ સાથે સરખાવો.", "अधिकृत तकनीशियन से चार्जर/BMS सेटिंग दस्तावेज़ित सेल और पैक प्रोफ़ाइल से मिलवाएँ।")),
            troubleshooting = listOf(localized("Use datasheet endpoints and the approved test method; a reading taken under load is not directly comparable with a rested reading.", "ડેટાશીટના અંતબિંદુ અને મંજૂર ટેસ્ટ પદ્ધતિ વાપરો; લોડ હેઠળનું રીડિંગ આરામ પછીના રીડિંગ સાથે સીધું સરખાવી શકાય નહીં.", "डेटाशीट अंतिम बिंदु और स्वीकृत टेस्ट विधि अपनाएँ; लोड पर रीडिंग को विश्राम रीडिंग से सीधे न मिलाएँ।")),
            correctiveActions = listOf(localized("Correct configuration only through authorized service. Never increase a cut-off to suppress an alarm or use a generic internet value as a charger setting.", "કન્ફિગરેશન માત્ર અધિકૃત સર્વિસથી સુધારો. એલાર્મ દબાવવા કટ-ઓફ વધારશો નહીં કે ઇન્ટરનેટનો સામાન્ય આંકડો ચાર્જર સેટિંગ તરીકે વાપરશો નહીં.", "कॉन्फ़िगरेशन केवल अधिकृत सर्विस से सुधारें। अलार्म दबाने के लिए कट-ऑफ न बढ़ाएँ और इंटरनेट का सामान्य मान चार्जर सेटिंग न बनाएँ।")),
            practicalSections = guide(
                localized("The charger regulates current/voltage while the BMS supervises cell limits; pack voltage is the sum of series-cell voltages, but cell-level protection still matters.", "ચાર્જર કરંટ/વોલ્ટેજ નિયંત્રિત કરે છે અને BMS સેલ મર્યાદા જુએ છે; પેક વોલ્ટેજ સીરિઝ સેલનો સરવાળો છે, છતાં સેલ-સ્તરની સુરક્ષા જરૂરી છે.", "चार्जर करंट/वोल्टेज नियंत्रित करता है और BMS सेल सीमाएँ देखता है; पैक वोल्टेज सीरीज़ सेल का योग है, फिर भी सेल-स्तर सुरक्षा जरूरी है।"),
                localized("Exact cell datasheet, approved charger, BMS logs, calibrated isolated logger, and manufacturer service procedure.", "ચોક્કસ સેલ ડેટાશીટ, મંજૂર ચાર્જર, BMS લોગ, કેલિબ્રેટેડ આઇસોલેટેડ લોગર અને ઉત્પાદક સર્વિસ પ્રક્રિયા.", "सही सेल डेटाशीट, स्वीकृत चार्जर, BMS लॉग, कैलिब्रेटेड आइसोलेटेड लॉगर और निर्माता सर्विस प्रक्रिया।"),
                localized("Hypothetical datasheet example only: a test profile lists 2.80 V lower and 4.20 V upper endpoint; measured cell is 4.16 V during charge. These assumed values are not recommendations or universal cut-offs.", "માત્ર કલ્પિત ડેટાશીટ ઉદાહરણ: ટેસ્ટ પ્રોફાઇલમાં 2.80 V નીચું અને 4.20 V ઉપરનું અંતબિંદુ છે; ચાર્જ વખતે સેલ 4.16 V માપાય. આ ધારેલા મૂલ્યો ભલામણ કે સર્વમાન્ય કટ-ઓફ નથી.", "केवल काल्पनिक डेटाशीट उदाहरण: टेस्ट प्रोफ़ाइल में 2.80 V निचला और 4.20 V ऊपरी बिंदु है; चार्ज पर सेल 4.16 V मापा गया। ये मान सुझाव या सार्वभौमिक कट-ऑफ नहीं हैं।"),
                localized("For an N-series pack, nominal/endpoint pack voltage is approximately N times the matching single-cell value; tolerances, transient behavior, and weak cells require the maker's design limits.", "N-સીરિઝ પેક માટે નામમાત્ર/અંતબિંદુ પેક વોલ્ટેજ લગભગ N ગુણ્યા મેળ ખાતા એક સેલનું મૂલ્ય છે; ટોલરન્સ, ક્ષણિક વર્તન અને નબળા સેલ માટે ઉત્પાદકની ડિઝાઇન મર્યાદા જરૂરી છે.", "N-सीरीज़ पैक का नाममात्र/अंतिम पैक वोल्टेज लगभग N गुणा संबंधित एक सेल मान है; टॉलरेंस, क्षणिक व्यवहार और कमजोर सेल के लिए निर्माता की डिजाइन सीमा चाहिए।"),
                localized("Check calibrated reading against the named datasheet endpoint under the specified temperature/current, then verify charger termination and BMS log in the approved test.", "નિર્ધારિત તાપમાન/કરંટે કેલિબ્રેટેડ રીડિંગ નામિત ડેટાશીટ અંતબિંદુ સાથે સરખાવો, પછી મંજૂર ટેસ્ટમાં ચાર્જર સમાપ્તિ અને BMS લોગ ચકાસો.", "तय तापमान/करंट पर कैलिब्रेटेड रीडिंग नामित डेटाशीट बिंदु से मिलाएँ, फिर स्वीकृत टेस्ट में चार्जर समाप्ति और BMS लॉग जाँचें।"),
                localized("Never set a charger or BMS from the hypothetical sample. Avoid live terminal probing; use qualified service and approved electrical isolation.", "કલ્પિત ઉદાહરણ પરથી ચાર્જર/BMS સેટ ન કરો. ચાલુ ટર્મિનલ પર પ્રોબ ન લગાવો; લાયક સર્વિસ અને માન્ય વિદ્યુત આઇસોલેશન વાપરો.", "काल्पनिक उदाहरण से चार्जर/BMS सेट न करें। सक्रिय टर्मिनल पर प्रोब न लगाएँ; योग्य सर्विस और स्वीकृत विद्युत आइसोलेशन अपनाएँ।")
            )
        ),
        BatteryErrorEntry(
            id = "series-parallel-pack",
            title = localized("Series, Parallel and Pack Calculations", "સીરિઝ, પેરેલલ અને પેક ગણતરી", "सीरीज़, पैरेलल और पैक गणना"),
            aliases = listOf("series parallel", "S P configuration", "pack voltage calculation", "Ah calculation", "kWh calculation", "series count", "parallel count", "સીરિઝ પેરેલલ", "सीरीज़ पैरेलल"),
            meaning = localized("Series-connected cells add voltage; parallel-connected matched strings add amp-hour capacity and current capability subject to design. A pack is not safely designed by arithmetic alone.", "સીરિઝ જોડાયેલા સેલ વોલ્ટેજ ઉમેરે છે; મેળ ખાતી પેરેલલ સ્ટ્રિંગ Ah ક્ષમતા અને ડિઝાઇન મુજબ કરંટ ક્ષમતા ઉમેરે છે. માત્ર ગણિતથી સુરક્ષિત પેક ડિઝાઇન થતો નથી.", "सीरीज़ जुड़े सेल वोल्टेज जोड़ते हैं; मेल खाते पैरेलल स्ट्रिंग Ah क्षमता और डिजाइनानुसार करंट क्षमता जोड़ते हैं। केवल गणित से सुरक्षित पैक नहीं बनता।"),
            causes = listOf(localized("Wrong S/P count, mixed cells, reversed polarity, weak joints, or inconsistent module wiring can create imbalance, excess current, or hazardous voltage.", "ખોટી S/P ગણતરી, ભેળવેલા સેલ, ઊંધી પોલારિટી, નબળા જોડાણ અથવા અસંગત મોડ્યુલ વાયરિંગ અસંતુલન, વધુ કરંટ કે જોખમ સર્જે.", "गलत S/P संख्या, मिले-जुले सेल, उलटी ध्रुवता, कमजोर जोड़ या असंगत मॉड्यूल वायरिंग असंतुलन, अधिक करंट या खतरा बना सकती है।")),
            checks = listOf(localized("Draw and independently review a cell-level series/parallel diagram before assembly.", "એસેમ્બલી પહેલાં સેલ-સ્તરનું સીરિઝ/પેરેલલ ચિત્ર દોરી સ્વતંત્ર સમીક્ષા કરો.", "असेंबली से पहले सेल-स्तर सीरीज़/पैरेलल आरेख बनाकर स्वतंत्र समीक्षा करें।"), localized("Verify cell identity, polarity, voltage, capacity/impedance grouping, busbar specification, and BMS sense order.", "સેલ ઓળખ, પોલારિટી, વોલ્ટેજ, ક્ષમતા/ઇમ્પીડન્સ જૂથ, બસબાર સ્પેસિફિકેશન અને BMS સેન્સ ક્રમ ચકાસો.", "सेल पहचान, ध्रुवता, वोल्टेज, क्षमता/इम्पीडेंस समूह, बसबार विनिर्देश और BMS सेंस क्रम जाँचें।"), localized("Use a qualified pack designer to review current paths, fusing, isolation, thermal, and mechanical design.", "લાયક પેક ડિઝાઇનર પાસે કરંટ માર્ગ, ફ્યુઝિંગ, આઇસોલેશન, થર્મલ અને યાંત્રિક ડિઝાઇન સમીક્ષા કરાવો.", "योग्य पैक डिजाइनर से करंट पथ, फ्यूज़िंग, आइसोलेशन, तापीय और यांत्रिक डिजाइन की समीक्षा कराएँ।")),
            troubleshooting = listOf(localized("Recalculate from the released drawing and actual cell data; do not assume parallel cells share current equally without validated design.", "મંજૂર ચિત્ર અને વાસ્તવિક સેલ ડેટાથી ફરી ગણો; માન્ય ડિઝાઇન વિના પેરેલલ સેલ કરંટ સરખો વહેંચે છે એવું ન માનો.", "जारी ड्राइंग और वास्तविक सेल डेटा से फिर गणना करें; प्रमाणित डिजाइन बिना पैरेलल सेल समान करंट बाँटते हैं, न मानें।")),
            correctiveActions = listOf(localized("Correct assembly only under the approved build procedure; isolate and quarantine any pack with reversed, mismatched, or undocumented connections.", "એસેમ્બલી માત્ર મંજૂર પ્રક્રિયા હેઠળ સુધારો; ઊંધી, અસંગત અથવા દસ્તાવેજ વિનાની જોડાણવાળો પેક અલગ રાખો.", "असेंबली केवल स्वीकृत प्रक्रिया में सुधारें; उलटे, असंगत या बिना दस्तावेज़ वाले कनेक्शन का पैक अलग रखें।")),
            practicalSections = guide(
                localized("For Ns in series and Np identical parallel cells: nominal V = Ns x cell nominal V; Ah = Np x cell Ah; approximate nominal Wh = V x Ah. This ignores losses and design limits.", "Ns સીરિઝ અને Np સમાન પેરેલલ સેલ માટે: નામમાત્ર V = Ns x સેલ નામમાત્ર V; Ah = Np x સેલ Ah; અંદાજિત નામમાત્ર Wh = V x Ah. નુકસાન અને ડિઝાઇન મર્યાદા તેમાં સામેલ નથી.", "Ns सीरीज़ और Np समान पैरेलल सेल के लिए: नाममात्र V = Ns x सेल नाममात्र V; Ah = Np x सेल Ah; अनुमानित नाममात्र Wh = V x Ah। हानि और डिजाइन सीमा इसमें शामिल नहीं।"),
                localized("Released pack drawing, cell datasheets, insulated/torque-controlled tools, approved weld/busbar process, BMS documentation, and qualified electrical/thermal review.", "મંજૂર પેક ચિત્ર, સેલ ડેટાશીટ, ઇન્સ્યુલેટેડ/ટોર્ક-નિયંત્રિત સાધનો, મંજૂર વેલ્ડ/બસબાર પ્રક્રિયા, BMS દસ્તાવેજ અને લાયક વિદ્યુત/થર્મલ સમીક્ષા.", "जारी पैक ड्राइंग, सेल डेटाशीट, इंसुलेटेड/टॉर्क-नियंत्रित औज़ार, स्वीकृत वेल्ड/बसबार प्रक्रिया, BMS दस्तावेज़ और योग्य विद्युत/तापीय समीक्षा।"),
                localized("Illustrative design arithmetic: 16S3P using assumed 3.2 V, 50 Ah cells gives 16 x 3.2 = 51.2 V nominal, 3 x 50 = 150 Ah, and about 7.68 kWh nominal. These are assumptions, not a build specification.", "ગણતરીનું ઉદાહરણ: ધારેલા 3.2 V, 50 Ah સેલના 16S3P માટે 16 x 3.2 = 51.2 V નામમાત્ર, 3 x 50 = 150 Ah અને લગભગ 7.68 kWh નામમાત્ર. આ ધારણા છે, બિલ્ડ સ્પેસિફિકેશન નહીં.", "गणना उदाहरण: माने गए 3.2 V, 50 Ah सेल के 16S3P में 16 x 3.2 = 51.2 V नाममात्र, 3 x 50 = 150 Ah और लगभग 7.68 kWh नाममात्र। ये धारणाएँ हैं, निर्माण विनिर्देश नहीं।"),
                localized("Voltage scales with series count; capacity scales with parallel count only for matched cells and validated current sharing. Energy is approximate and actual usable energy depends on limits, temperature, and losses.", "વોલ્ટેજ સીરિઝ સંખ્યા સાથે અને ક્ષમતા પેરેલલ સંખ્યા સાથે વધે છે, માત્ર મેળ ખાતા સેલ અને માન્ય કરંટ વહેંચણીમાં. ઊર્જા અંદાજિત છે; વાસ્તવિક ઉપયોગ મર્યાદા, તાપમાન અને નુકસાન પર આધારિત છે.", "वोल्टेज सीरीज़ संख्या से और क्षमता पैरेलल संख्या से बढ़ती है, केवल मेल खाते सेल और प्रमाणित करंट साझाकरण में। ऊर्जा अनुमान है; उपयोग सीमा, तापमान और हानि पर निर्भर है।"),
                localized("Independently verify the cell map, polarity, series count, parallel group data, isolation, continuity, BMS channel order, and documented low-energy commissioning results before service release.", "સર્વિસ રિલીઝ પહેલાં સેલ નકશો, પોલારિટી, સીરિઝ ગણતરી, પેરેલલ જૂથ ડેટા, આઇસોલેશન, કન્ટિન્યુઇટી, BMS ચેનલ ક્રમ અને દસ્તાવેજિત લો-એનર્જી કમિશનિંગ પરિણામ સ્વતંત્ર રીતે ચકાસો.", "सेवा रिलीज़ से पहले सेल मैप, ध्रुवता, सीरीज़ संख्या, पैरेलल समूह डेटा, आइसोलेशन, कंटिन्यूटी, BMS चैनल क्रम और दस्तावेज़ित लो-एनर्जी कमीशनिंग परिणाम स्वतंत्र रूप से जाँचें।"),
                localized("Pack assembly is hazardous high-energy work for trained personnel only. Use approved PPE, isolation, fusing, lifting, torque, welding, and emergency procedures; never improvise busbars or cell connections.", "પેક એસેમ્બલી માત્ર તાલીમપ્રાપ્ત કર્મચારી માટેનું જોખમી ઊર્જાવાળું કામ છે. મંજૂર PPE, આઇસોલેશન, ફ્યુઝ, લિફ્ટિંગ, ટોર્ક, વેલ્ડ અને ઇમરજન્સી પ્રક્રિયા વાપરો; બસબાર/સેલ જોડાણ જાતે ન બનાવો.", "पैक असेंबली केवल प्रशिक्षित कर्मियों का खतरनाक उच्च-ऊर्जा कार्य है। स्वीकृत PPE, आइसोलेशन, फ्यूज़, लिफ्टिंग, टॉर्क, वेल्ड और आपात प्रक्रिया अपनाएँ; बसबार/सेल कनेक्शन मनमाने न बनाएँ।")
            )
        ),
        BatteryErrorEntry(
            id = "bms-selection",
            title = localized("BMS Selection and Protection", "BMS પસંદગી અને સુરક્ષા", "BMS चयन और सुरक्षा"),
            aliases = listOf("BMS sizing", "BMS current rating", "battery protection", "cell monitor", "contactor", "BMS selection", "BMS પસંદગી", "BMS चयन"),
            meaning = localized("A BMS must match chemistry, series count, sensing arrangement, continuous/peak current, temperature inputs, contactors, charger interface, and safety requirements of the exact pack.", "BMS ચોક્કસ પેકના રસાયણ, સીરિઝ ગણતરી, સેન્સિંગ, સતત/પીક કરંટ, તાપમાન ઇનપુટ, કોન્ટેક્ટર, ચાર્જર ઇન્ટરફેસ અને સુરક્ષા જરૂરિયાત સાથે મેળ ખાતું હોવું જોઈએ.", "BMS को सही पैक के रसायन, सीरीज़ संख्या, सेंसिंग, लगातार/पीक करंट, ताप इनपुट, कॉन्टैक्टर, चार्जर इंटरफ़ेस और सुरक्षा जरूरत से मेल खाना चाहिए।"),
            causes = listOf(localized("Wrong series count or chemistry, undersized current path, incompatible sensors/firmware, poor harness mapping, or unverified protection settings.", "ખોટી સીરિઝ ગણતરી/રસાયણ, ઓછા કરંટનું માર્ગ, અસંગત સેન્સર/ફર્મવેર, ખોટું હાર્નેસ મેપિંગ અથવા અચકાસેલી સુરક્ષા સેટિંગ.", "गलत सीरीज़ संख्या/रसायन, कम करंट पथ, असंगत सेंसर/फ़र्मवेयर, गलत हार्नेस मैपिंग या अप्रमाणित सुरक्षा सेटिंग।")),
            checks = listOf(localized("Confirm cell chemistry/count and each protection requirement from the pack design and exact cell/vehicle documentation.", "પેક ડિઝાઇન અને ચોક્કસ સેલ/વાહન દસ્તાવેજથી રસાયણ/ગણતરી અને દરેક સુરક્ષા જરૂરિયાત ખાતરી કરો.", "पैक डिजाइन और सही सेल/वाहन दस्तावेज़ से रसायन/संख्या और हर सुरक्षा आवश्यकता पुष्टि करें।"), localized("Review current profile including continuous, transient, regenerative, thermal, fuse, and contactor coordination with a qualified engineer.", "લાયક ઇજનેર સાથે સતત, ક્ષણિક, રિજનરેટિવ, થર્મલ, ફ્યુઝ અને કોન્ટેક્ટર સંકલન સહિત કરંટ પ્રોફાઇલ સમીક્ષા કરો.", "योग्य इंजीनियर के साथ लगातार, क्षणिक, रीजनरेटिव, तापीय, फ्यूज़ और कॉन्टैक्टर समन्वय सहित करंट प्रोफ़ाइल जाँचें।"), localized("Verify sensor type, connector pinout, communications, configuration checksum, and fault response using the approved commissioning plan.", "મંજૂર કમિશનિંગ યોજના વડે સેન્સર પ્રકાર, કનેક્ટર પિનઆઉટ, સંચાર, કન્ફિગરેશન ચેકસમ અને ફોલ્ટ પ્રતિસાદ ચકાસો.", "स्वीकृत कमीशनिंग योजना से सेंसर प्रकार, कनेक्टर पिनआउट, संचार, कॉन्फ़िगरेशन चेकसम और फॉल्ट प्रतिक्रिया जाँचें।")),
            troubleshooting = listOf(localized("If a protection test does not respond as designed, stop commissioning, preserve the configuration/logs, and trace the signal path with the BMS maker's procedure.", "સુરક્ષા પરીક્ષણ ડિઝાઇન મુજબ ન થાય તો કમિશનિંગ બંધ કરો, કન્ફિગરેશન/લોગ સાચવો અને BMS ઉત્પાદકની પ્રક્રિયા વડે સિગ્નલ માર્ગ તપાસો.", "सुरक्षा टेस्ट डिजाइन के अनुसार न हो तो कमीशनिंग रोकें, कॉन्फ़िगरेशन/लॉग सुरक्षित रखें और BMS निर्माता प्रक्रिया से सिग्नल पथ जाँचें।")),
            correctiveActions = listOf(localized("Select and configure a certified/approved BMS through the pack design authority; never raise thresholds or rely on software protection without correctly rated hardware protections.", "પેક ડિઝાઇન સત્તા દ્વારા પ્રમાણિત/મંજૂર BMS પસંદ અને કન્ફિગર કરો; મર્યાદા વધારશો નહીં કે યોગ્ય હાર્ડવેર સુરક્ષા વિના સોફ્ટવેર પર આધાર ન રાખો.", "पैक डिजाइन प्राधिकरण से प्रमाणित/स्वीकृत BMS चुनें और कॉन्फ़िगर करें; सीमा न बढ़ाएँ और सही हार्डवेयर सुरक्षा बिना सॉफ़्टवेयर पर निर्भर न रहें।")),
            practicalSections = guide(
                localized("The BMS monitors cell/pack voltage, current and temperature, estimates state, records faults, and commands approved charge/discharge controls; it cannot compensate for incorrect pack design.", "BMS સેલ/પેક વોલ્ટેજ, કરંટ અને તાપમાન જુએ છે, સ્થિતિનો અંદાજ કરે છે, ફોલ્ટ નોંધે છે અને મંજૂર ચાર્જ/ડિસ્ચાર્જ નિયંત્રણ આપે છે; ખોટી પેક ડિઝાઇન સુધારી શકતું નથી.", "BMS सेल/पैक वोल्टेज, करंट और तापमान देखता, स्थिति अनुमानित करता, फॉल्ट दर्ज करता और स्वीकृत चार्ज/डिस्चार्ज नियंत्रण देता है; गलत पैक डिजाइन ठीक नहीं कर सकता।"),
                localized("Cell datasheets, load profile, fuse/contactor specs, BMS design manual, wiring diagram, calibrated commissioning instruments, and qualified electrical design review.", "સેલ ડેટાશીટ, લોડ પ્રોફાઇલ, ફ્યુઝ/કોન્ટેક્ટર સ્પેસિફિકેશન, BMS ડિઝાઇન માર્ગદર્શિકા, વાયરિંગ ચિત્ર, કેલિબ્રેટેડ કમિશનિંગ સાધન અને લાયક વિદ્યુત ડિઝાઇન સમીક્ષા.", "सेल डेटाशीट, लोड प्रोफ़ाइल, फ्यूज़/कॉन्टैक्टर विनिर्देश, BMS डिजाइन मैनुअल, वायरिंग आरेख, कैलिब्रेटेड कमीशनिंग उपकरण और योग्य विद्युत डिजाइन समीक्षा।"),
                localized("Illustrative arithmetic: a hypothetical 1.5 kW load on a nominal 48 V bus is 1500/48 = 31.25 A before losses/transients. This does not select a BMS rating or fuse.", "ગણતરીનું ઉદાહરણ: ધારેલા નામમાત્ર 48 V બસ પર 1.5 kW લોડ માટે 1500/48 = 31.25 A, નુકસાન/ક્ષણિક કરંટ પહેલાં. આ BMS કે ફ્યુઝ રેટિંગ પસંદ કરતું નથી.", "गणना उदाहरण: काल्पनिक नाममात्र 48 V बस पर 1.5 kW लोड के लिए 1500/48 = 31.25 A, हानि/क्षणिक करंट से पहले। यह BMS या फ्यूज़ रेटिंग नहीं चुनता।"),
                localized("Check worst-case normal and fault conditions, bidirectional/regenerative current, thermal derating, conductor/fuse coordination, and safe state on lost sensor/communication.", "સામાન્ય અને ફોલ્ટની ખરાબ સ્થિતિ, દ્વિદિશ/રિજનરેટિવ કરંટ, થર્મલ ડિરેટિંગ, તાર/ફ્યુઝ સંકલન અને સેન્સર/સંચાર ગુમાય ત્યારે સુરક્ષિત સ્થિતિ તપાસો.", "सामान्य और फॉल्ट की खराब स्थिति, द्विदिश/रीजनरेटिव करंट, तापीय डिरेटिंग, तार/फ्यूज़ समन्वय और सेंसर/संचार खोने पर सुरक्षित स्थिति जाँचें।"),
                localized("Run the approved commissioning checklist with simulated/controlled fault inputs, verify alarms and contactor response, then retain versioned configuration and signed results.", "નિયંત્રિત/સિમ્યુલેટેડ ફોલ્ટ ઇનપુટ સાથે મંજૂર કમિશનિંગ ચેકલિસ્ટ ચલાવો, એલાર્મ અને કોન્ટેક્ટર પ્રતિસાદ ચકાસો અને આવૃત્તિવાળી કન્ફિગરેશન/સહીવાળા પરિણામ સાચવો.", "नियंत्रित/सिम्युलेटेड फॉल्ट इनपुट से स्वीकृत कमीशनिंग सूची चलाएँ, अलार्म और कॉन्टैक्टर प्रतिक्रिया जाँचें और संस्करणयुक्त कॉन्फ़िगरेशन/हस्ताक्षरित परिणाम रखें।"),
                localized("BMS configuration and fault injection are engineering/service tasks. Do not bypass contactors, defeat fuses, or work on an energized pack.", "BMS કન્ફિગરેશન અને ફોલ્ટ ઇન્જેક્શન ઇજનેરી/સર્વિસ કામ છે. કોન્ટેક્ટર/ફ્યુઝ સુરક્ષા બાયપાસ ન કરો અને ચાલુ પેક પર કામ ન કરો.", "BMS कॉन्फ़िगरेशन और फॉल्ट इंजेक्शन इंजीनियरिंग/सर्विस कार्य हैं। कॉन्टैक्टर/फ्यूज़ सुरक्षा निष्क्रिय न करें और सक्रिय पैक पर काम न करें।")
            )
        ),
        BatteryErrorEntry(
            id = "air-leak-test",
            title = localized("Battery Enclosure Air-Leak Testing", "બેટરી એન્ક્લોઝર એર-લીક પરીક્ષણ", "बैटरी एनक्लोज़र एयर-लीक परीक्षण"),
            aliases = listOf("air leak", "leak test", "pressure decay", "leak tester", "airtightness", "હવા લીક", "लीक टेस्ट"),
            meaning = localized("An enclosure leak test checks whether a defined housing boundary meets a specified leak-rate/pressure-decay requirement using a controlled fixture and approved test medium.", "એન્ક્લોઝર લીક ટેસ્ટ નિયંત્રિત ફિક્સચર અને મંજૂર માધ્યમથી નિર્ધારિત હાઉસિંગ સીમા સ્પેસિફાઇડ લીક-રેટ/પ્રેશર-ડિકે માપદંડ પૂરો કરે છે કે નહીં તપાસે છે.", "एनक्लोज़र लीक टेस्ट नियंत्रित फिक्सचर और स्वीकृत माध्यम से तय हाउसिंग सीमा की निर्दिष्ट लीकेज-दर/प्रेशर-डिके आवश्यकता जाँचता है।"),
            causes = listOf(localized("Seal damage, uneven gasket compression, connector/interface leak, fixture seal fault, temperature drift, or unstable supply.", "સીલ નુકસાન, ગાસ્કેટ દબાણ અસમાન, કનેક્ટર/ઇન્ટરફેસ લીક, ફિક્સચર સીલ ખામી, તાપમાન ફેરફાર અથવા અસ્થિર સપ્લાય.", "सील क्षति, गैस्केट दबाव असमान, कनेक्टर/इंटरफ़ेस लीकेज, फिक्सचर सील दोष, ताप बदलाव या अस्थिर सप्लाई।")),
            checks = listOf(localized("Confirm the exact enclosure variant, test boundary, approved medium, fixture ID, recipe revision, calibration due date, and allowed pressure from the controlled work instruction.", "ચોક્કસ એન્ક્લોઝર પ્રકાર, ટેસ્ટ સીમા, મંજૂર માધ્યમ, ફિક્સચર ID, રેસિપી આવૃત્તિ, કેલિબ્રેશન તારીખ અને નિયંત્રિત સૂચનાનો મંજૂર દબાણ ખાતરી કરો.", "सही एनक्लोज़र प्रकार, टेस्ट सीमा, स्वीकृत माध्यम, फिक्सचर ID, रेसिपी संस्करण, कैलिब्रेशन तिथि और नियंत्रित निर्देश का दबाव पुष्टि करें।"), localized("Inspect external seals and fixture seating without opening or modifying the battery housing.", "બેટરી હાઉસિંગ ખોલ્યા/બદલ્યા વિના બહારની સીલ અને ફિક્સચર બેસાણ તપાસો.", "बैटरी हाउसिंग खोले/बदले बिना बाहरी सील और फिक्सचर बैठना देखें।"), localized("Run the released automatic test and save pressure/flow trace, stabilization time, ambient temperature, and station result.", "મંજૂર આપમેળે ટેસ્ટ ચલાવી દબાણ/પ્રવાહ ટ્રેસ, સ્થિરતા સમય, આસપાસનું તાપમાન અને સ્ટેશન પરિણામ સાચવો.", "जारी स्वचालित टेस्ट चलाकर दबाव/प्रवाह ट्रेस, स्थिरता समय, परिवेश तापमान और स्टेशन परिणाम रखें।")),
            troubleshooting = listOf(localized("If the trace is unstable, first separate fixture/supply/leak-tester issues from product leakage with the station's approved reference artifact; do not increase test pressure.", "ટ્રેસ અસ્થિર હોય તો પહેલા મંજૂર રેફરન્સથી ફિક્સચર/સપ્લાય/લીક-ટેસ્ટર સમસ્યા અને ઉત્પાદન લીક અલગ કરો; ટેસ્ટ દબાણ વધારશો નહીં.", "ट्रेस अस्थिर हो तो पहले स्वीकृत संदर्भ से फिक्सचर/सप्लाई/लीक-टेस्टर समस्या और उत्पाद लीकेज अलग करें; टेस्ट दबाव न बढ़ाएँ।")),
            correctiveActions = listOf(localized("Repair only the identified external seal/fixture fault under the released process. Quarantine a product fail and route it to authorized quality/service review.", "મંજૂર પ્રક્રિયા હેઠળ ઓળખાયેલી બહારની સીલ/ફિક્સચર ખામી જ સુધારો. ઉત્પાદન ફેલ અલગ રાખી અધિકૃત ગુણવત્તા/સર્વિસ સમીક્ષા માટે મોકલો.", "जारी प्रक्रिया में पहचानी बाहरी सील/फिक्सचर खराबी ही सुधारें। उत्पाद फेल अलग रखकर अधिकृत गुणवत्ता/सर्विस समीक्षा को भेजें।")),
            practicalSections = guide(
                localized("The tester applies a controlled pressure or vacuum to a defined fixture volume and observes pressure decay or flow after stabilization; product pass criteria belong to the exact approved recipe.", "ટેસ્ટર નિર્ધારિત ફિક્સચર વોલ્યુમમાં નિયંત્રિત દબાણ/વેક્યૂમ આપે અને સ્થિરતા પછી પ્રેશર ડિકે/પ્રવાહ જુએ; ઉત્પાદન પાસ માપદંડ ચોક્કસ મંજૂર રેસિપીના છે.", "टेस्टर तय फिक्सचर आयतन में नियंत्रित दबाव/वैक्यूम देता और स्थिरता के बाद प्रेशर डिके/प्रवाह देखता है; उत्पाद पास मानदंड सही स्वीकृत रेसिपी के हैं।"),
                localized("Calibrated leak tester, matched fixture and seals, approved adapter, traceable reference leak, current recipe, and environmental record.", "કેલિબ્રેટેડ લીક ટેસ્ટર, મેળ ખાતું ફિક્સચર/સીલ, મંજૂર એડેપ્ટર, ટ્રેસેબલ રેફરન્સ લીક, વર્તમાન રેસિપી અને પર્યાવરણ રેકોર્ડ.", "कैलिब्रेटेड लीक टेस्टर, मेल खाता फिक्सचर/सील, स्वीकृत अडैप्टर, ट्रेसेबल संदर्भ लीकेज, वर्तमान रेसिपी और वातावरण रिकॉर्ड।"),
                localized("Illustrative trace only: recipe target 1.00 kPa, stabilized reading 1.00 kPa, then 0.96 kPa after the example interval (0.04 kPa change). This does not define a safe pressure or pass limit.", "માત્ર ટ્રેસ ઉદાહરણ: રેસિપી લક્ષ્ય 1.00 kPa, સ્થિર રીડિંગ 1.00 kPa અને ઉદાહરણ સમય પછી 0.96 kPa (0.04 kPa ફેરફાર). આ સુરક્ષિત દબાણ કે પાસ મર્યાદા નથી.", "केवल ट्रेस उदाहरण: रेसिपी लक्ष्य 1.00 kPa, स्थिर रीडिंग 1.00 kPa और उदाहरण अवधि बाद 0.96 kPa (0.04 kPa बदलाव)। यह सुरक्षित दबाव या पास सीमा नहीं।"),
                localized("Separate fill/stabilization from measurement; temperature, trapped volume, hose compliance, fixture seal, and product boundary can change decay. Compare with the controlled recipe and reference leak.", "ભરાવ/સ્થિરતા અને માપ અલગ રાખો; તાપમાન, ફસાયેલ વોલ્યુમ, હોઝ લચીલાપણું, ફિક્સચર સીલ અને ઉત્પાદન સીમા ડિકે બદલી શકે. નિયંત્રિત રેસિપી/રેફરન્સ સરખાવો.", "भराव/स्थिरता और माप अलग रखें; तापमान, फँसा आयतन, होज़ लचीलापन, फिक्सचर सील और उत्पाद सीमा डिके बदल सकते हैं। नियंत्रित रेसिपी/संदर्भ से तुलना करें।"),
                localized("Repeat only after confirming fixture zero/reference and recipe revision; retain the full trace and serial number. A retest must not overwrite the original failure.", "ફિક્સચર ઝીરો/રેફરન્સ અને રેસિપી આવૃત્તિ ખાતરી કર્યા પછી જ ફરી કરો; સંપૂર્ણ ટ્રેસ/સીરિયલ સાચવો. ફરી ટેસ્ટ મૂળ નિષ્ફળતા પર લખી ન નાખે.", "फिक्सचर ज़ीरो/संदर्भ और रेसिपी संस्करण पुष्टि के बाद ही दोहराएँ; पूरा ट्रेस/सीरियल रखें। रीटेस्ट मूल विफलता को मिटाए नहीं।"),
                localized("Never pressurize a battery enclosure unless the exact manufacturer test procedure permits it. Use approved pressure limits, guarding, relief, and trained operators; never inject air into cells.", "ચોક્કસ ઉત્પાદક પ્રક્રિયા મંજૂરી આપે ત્યારે જ બેટરી એન્ક્લોઝરને દબાણ આપો. મંજૂર દબાણ મર્યાદા, ગાર્ડ, રિલીફ અને તાલીમપ્રાપ્ત ઓપરેટર જરૂરી; સેલમાં હવા ક્યારેય ન ભરો.", "सही निर्माता प्रक्रिया अनुमति दे तभी बैटरी एनक्लोज़र पर दबाव दें। स्वीकृत दबाव सीमा, गार्ड, रिलीफ और प्रशिक्षित ऑपरेटर जरूरी; सेल में हवा कभी न भरें।")
            )
        ),
        BatteryErrorEntry(
            id = "neware-cycle-test",
            title = localized("Neware Battery Cycle Testing", "Neware બેટરી સાયકલ પરીક્ષણ", "Neware बैटरी साइकल परीक्षण"),
            aliases = listOf("Neware", "cycler", "cycle test", "channel alarm", "channel fault", "charge discharge test", "battery tester", "ચેનલ એલાર્મ", "चैनल अलार्म"),
            meaning = localized("A battery cycler applies programmed charge/rest/discharge steps and records voltage, current, capacity, energy, time, and alarms. Exact control names and recipes vary by tester model/software.", "બેટરી સાયક્લર પ્રોગ્રામ કરેલા ચાર્જ/વિશ્રામ/ડિસ્ચાર્જ પગલાં ચલાવી વોલ્ટેજ, કરંટ, ક્ષમતા, ઊર્જા, સમય અને એલાર્મ નોંધે છે. કંટ્રોલ નામ/રેસિપી મશીન મોડેલ અને સોફ્ટવેર મુજબ બદલાય.", "बैटरी साइकलर प्रोग्राम किए चार्ज/विश्राम/डिस्चार्ज चरण चलाकर वोल्टेज, करंट, क्षमता, ऊर्जा, समय और अलार्म दर्ज करता है। नियंत्रण/रेसिपी मॉडल और सॉफ़्टवेयर पर निर्भर हैं।"),
            causes = listOf(localized("Wrong wiring/polarity, channel assignment, current range, recipe/step, contact resistance, calibration, interlock, or temperature condition.", "ખોટું વાયરિંગ/પોલારિટી, ચેનલ ફાળવણી, કરંટ રેન્જ, રેસિપી/પગલું, સંપર્ક પ્રતિકાર, કેલિબ્રેશન, ઇન્ટરલોક અથવા તાપમાન.", "गलत वायरिंग/ध्रुवता, चैनल आवंटन, करंट रेंज, रेसिपी/चरण, संपर्क प्रतिरोध, कैलिब्रेशन, इंटरलॉक या ताप स्थिति।")),
            checks = listOf(localized("Read the exact Neware model/software manual; verify channel status, device calibration, recipe revision, test fixture, and approved channel wiring.", "ચોક્કસ Neware મોડેલ/સોફ્ટવેર માર્ગદર્શિકા વાંચો; ચેનલ સ્થિતિ, સાધન કેલિબ્રેશન, રેસિપી આવૃત્તિ, ફિક્સચર અને મંજૂર વાયરિંગ ચકાસો.", "सही Neware मॉडल/सॉफ़्टवेयर मैनुअल पढ़ें; चैनल स्थिति, उपकरण कैलिब्रेशन, रेसिपी संस्करण, फिक्सचर और स्वीकृत वायरिंग जाँचें।"), localized("Record alarm text/code, channel number, time, command vs measured values, device temperature, and neighboring channel behavior.", "એલાર્મ લખાણ/કોડ, ચેનલ નંબર, સમય, કમાન્ડ સામે માપ મૂલ્યો, સાધન તાપમાન અને બાજુની ચેનલનું વર્તન નોંધો.", "अलार्म पाठ/कोड, चैनल नंबर, समय, कमांड बनाम माप मान, उपकरण तापमान और पास की चैनल प्रतिक्रिया दर्ज करें।"), localized("Compare with an approved reference load/cell and independent calibrated check only as specified by the equipment manual.", "સાધન માર્ગદર્શિકા કહે તેમ જ મંજૂર રેફરન્સ લોડ/સેલ અને સ્વતંત્ર કેલિબ્રેટેડ તપાસ સાથે સરખાવો.", "उपकरण मैनुअल के अनुसार ही स्वीकृत संदर्भ लोड/सेल और स्वतंत्र कैलिब्रेटेड जाँच से तुलना करें।")),
            troubleshooting = listOf(localized("If one channel differs, stop that test and inspect channel mapping, leads, connectors, fixture contact, and calibration record. If multiple channels fail together, investigate shared supply, communication, software, or environment.", "એક ચેનલ જુદી હોય તો ટેસ્ટ બંધ કરી મેપિંગ, લીડ, કનેક્ટર, ફિક્સચર સંપર્ક અને કેલિબ્રેશન રેકોર્ડ તપાસો. ઘણી ચેનલ એકસાથે નિષ્ફળ થાય તો સામાન્ય સપ્લાય, સંચાર, સોફ્ટવેર અથવા વાતાવરણ તપાસો.", "एक चैनल अलग हो तो टेस्ट रोककर मैपिंग, लीड, कनेक्टर, फिक्सचर संपर्क और कैलिब्रेशन रिकॉर्ड देखें। कई चैनल साथ विफल हों तो साझा सप्लाई, संचार, सॉफ़्टवेयर या वातावरण जाँचें।")),
            correctiveActions = listOf(localized("Correct setup only by the approved machine procedure; quarantine suspect data/cells and contact authorized Neware service for persistent hardware/calibration alarms.", "મશીનની મંજૂર પ્રક્રિયા મુજબ જ સેટઅપ સુધારો; શંકાસ્પદ ડેટા/સેલ અલગ રાખો અને સતત હાર્ડવેર/કેલિબ્રેશન એલાર્મ માટે અધિકૃત Neware સર્વિસનો સંપર્ક કરો.", "मशीन की स्वीकृत प्रक्रिया से ही सेटअप सुधारें; संदिग्ध डेटा/सेल अलग रखें और लगातार हार्डवेयर/कैलिब्रेशन अलार्म पर अधिकृत Neware सर्विस लें।")),
            practicalSections = guide(
                localized("The cycler executes a profile such as constant-current charge, optional constant-voltage hold, rest, and discharge, integrating current over time to calculate Ah/Wh.", "સાયક્લર સતત-કરંટ ચાર્જ, જરૂરી હોય તો સતત-વોલ્ટેજ હોલ્ડ, આરામ અને ડિસ્ચાર્જ ચલાવે છે; સમય સાથે કરંટનું ઇન્ટિગ્રેશન કરીને Ah/Wh ગણે છે.", "साइकलर स्थिर-करंट चार्ज, आवश्यकता पर स्थिर-वोल्टेज होल्ड, विश्राम और डिस्चार्ज चलाता है; समय के साथ करंट जोड़कर Ah/Wh निकालता है।"),
                localized("Correct Neware model/user manual, calibrated cycler channels, guarded fixture, approved cables, temperature logger/chamber if specified, and validated test recipe.", "યોગ્ય Neware મોડેલ માર્ગદર્શિકા, કેલિબ્રેટેડ સાયક્લર ચેનલ, ગાર્ડવાળું ફિક્સચર, મંજૂર કેબલ, જરૂરી તાપમાન લોગર/ચેમ્બર અને માન્ય રેસિપી.", "सही Neware मॉडल मैनुअल, कैलिब्रेटेड साइकलर चैनल, गार्ड वाला फिक्सचर, स्वीकृत केबल, जहाँ तय हो ताप लॉगर/कक्ष और प्रमाणित रेसिपी।"),
                localized("Illustrative profile only: a hypothetical 2.0 Ah cell is tested at 1.0 A; discharge returns 1.96 Ah, so sample capacity = 1.96 Ah. Profile endpoints and current must come from the cell test specification.", "માત્ર ઉદાહરણ પ્રોફાઇલ: કલ્પિત 2.0 Ah સેલ 1.0 A પર તપાસાય; ડિસ્ચાર્જ 1.96 Ah આપે, એટલે નમૂના ક્ષમતા 1.96 Ah. અંતબિંદુ/કરંટ સેલ ટેસ્ટ સ્પેસિફિકેશનથી જ લો.", "केवल उदाहरण प्रोफ़ाइल: काल्पनिक 2.0 Ah सेल 1.0 A पर जाँचा; डिस्चार्ज 1.96 Ah देता है, इसलिए नमूना क्षमता 1.96 Ah। अंतिम बिंदु/करंट सेल टेस्ट विनिर्देश से लें।"),
                localized("Plot voltage vs time and capacity, note abrupt voltage changes, early termination, temperature drift, and step transitions. Compare repeat cycles and channels only under matching recipes and calibration status.", "વોલ્ટેજ સામે સમય/ક્ષમતા ગ્રાફ જુઓ; અચાનક ફેરફાર, વહેલી સમાપ્તિ, તાપમાન ફેરફાર અને પગલાં નોંધો. સમાન રેસિપી/કેલિબ્રેશનમાં જ ચક્ર અને ચેનલ સરખાવો.", "वोल्टेज बनाम समय/क्षमता ग्राफ देखें; अचानक बदलाव, जल्दी समाप्ति, ताप बदलाव और चरण परिवर्तन नोट करें। समान रेसिपी/कैलिब्रेशन में ही चक्र और चैनल मिलाएँ।"),
                localized("After correcting a setup fault, repeat a low-risk channel verification with the approved reference, then rerun the released recipe only if cell condition and procedure allow; attach alarm and raw-data logs.", "સેટઅપ ખામી પછી મંજૂર રેફરન્સથી ઓછા જોખમની ચેનલ ચકાસણી કરો; સેલ સ્થિતિ/પ્રક્રિયા મંજૂરી આપે તો જ મંજૂર રેસિપી ફરી ચલાવો અને એલાર્મ/મૂળ ડેટા જોડો.", "सेटअप दोष सुधारकर स्वीकृत संदर्भ से कम-जोखिम चैनल जाँचें; सेल स्थिति/प्रक्रिया अनुमति दे तभी जारी रेसिपी दोहराएँ और अलार्म/मूल डेटा जोड़ें।"),
                localized("Use chamber interlocks, fire controls, cell spacing, and PPE per lab rules. Stop on swelling, odor, abnormal heat, voltage runaway, or repeated alarms; do not defeat current/voltage/temperature limits.", "લેબ નિયમ મુજબ ચેમ્બર ઇન્ટરલોક, આગ નિયંત્રણ, સેલ અંતર અને PPE વાપરો. ફૂલવું, ગંધ, અસામાન્ય ગરમી, વોલ્ટેજ બેકાબૂ અથવા વારંવાર એલાર્મે બંધ કરો; મર્યાદા બાયપાસ ન કરો.", "लैब नियम अनुसार कक्ष इंटरलॉक, आग नियंत्रण, सेल दूरी और PPE अपनाएँ। फूलना, गंध, असामान्य गर्मी, वोल्टेज अनियंत्रण या बार-बार अलार्म पर रोकें; सीमा बायपास न करें।")
            )
        ),
        BatteryErrorEntry(
            id = "cell-ageing-assembly",
            title = localized("Cell Ageing, Sorting and Pack Assembly", "સેલ એજિંગ, સોર્ટિંગ અને પેક એસેમ્બલી", "सेल एजिंग, छँटाई और पैक असेंबली"),
            aliases = listOf("cell ageing", "cell aging", "cell sorting", "matching cells", "module making", "pack assembly", "cell grading", "સેલ સોર્ટિંગ", "सेल छँटाई"),
            meaning = localized("Ageing changes capacity, resistance, self-discharge, and thermal response. Sorting groups traceable cells using defined tests; module/pack assembly follows a released design and process, not voltage matching alone.", "એજિંગથી ક્ષમતા, પ્રતિકાર, સ્વ-ડિસ્ચાર્જ અને થર્મલ પ્રતિસાદ બદલાય છે. સોર્ટિંગ નિર્ધારિત ટેસ્ટથી ટ્રેસેબલ સેલ ગોઠવે છે; મોડ્યુલ/પેક એસેમ્બલી મંજૂર ડિઝાઇનથી થાય, માત્ર વોલ્ટેજ મેળથી નહીં.", "उम्र से क्षमता, प्रतिरोध, स्व-डिस्चार्ज और ताप प्रतिक्रिया बदलती है। छँटाई तय टेस्ट से ट्रेसेबल सेल समूहित करती है; मॉड्यूल/पैक असेंबली जारी डिजाइन से होती है, केवल वोल्टेज मिलान से नहीं।"),
            causes = listOf(localized("Mixed lot/age, inconsistent storage history, poor weld/contact, capacity or resistance spread, contamination, or process variation.", "ભેળવેલો લોટ/ઉંમર, અસંગત સંગ્રહ ઇતિહાસ, નબળું વેલ્ડ/સંપર્ક, ક્ષમતા/પ્રતિકાર ફેલાવો, દૂષણ અથવા પ્રક્રિયા ફેરફાર.", "मिले-जुले लॉट/उम्र, असंगत भंडारण इतिहास, खराब वेल्ड/संपर्क, क्षमता/प्रतिरोध फैलाव, दूषण या प्रक्रिया बदलाव।")),
            checks = listOf(localized("Verify cell model, lot, date code, storage and incoming inspection record; quarantine damaged or undocumented cells.", "સેલ મોડેલ, લોટ, તારીખ કોડ, સંગ્રહ અને આવક તપાસ રેકોર્ડ ખાતરી કરો; નુકસાન/દસ્તાવેજ વિનાના સેલ અલગ રાખો.", "सेल मॉडल, लॉट, तारीख कोड, भंडारण और आवक निरीक्षण रिकॉर्ड जाँचें; क्षतिग्रस्त/बिना दस्तावेज़ सेल अलग रखें।"), localized("Measure capacity, DC resistance/impedance, self-discharge, voltage and temperature only with approved, calibrated procedures.", "મંજૂર કેલિબ્રેટેડ પ્રક્રિયાથી જ ક્ષમતા, DC પ્રતિકાર/ઇમ્પીડન્સ, સ્વ-ડિસ્ચાર્જ, વોલ્ટેજ અને તાપમાન માપો.", "स्वीकृत कैलिब्रेटेड प्रक्रिया से ही क्षमता, DC प्रतिरोध/इम्पीडेंस, स्व-डिस्चार्ज, वोल्टेज और तापमान मापें।"), localized("Review matching criteria, traceability, fixture/weld settings, torque, insulation, and module drawing with the process engineer.", "પ્રક્રિયા ઇજનેર સાથે મેળ માપદંડ, ટ્રેસેબિલિટી, ફિક્સચર/વેલ્ડ સેટિંગ, ટોર્ક, ઇન્સ્યુલેશન અને મોડ્યુલ ચિત્ર સમીક્ષા કરો.", "प्रक्रिया इंजीनियर के साथ मिलान मानदंड, ट्रेसबिलिटी, फिक्सचर/वेल्ड सेटिंग, टॉर्क, इंसुलेशन और मॉड्यूल ड्राइंग जाँचें।")),
            troubleshooting = listOf(localized("A voltage match at rest does not prove equal capacity or resistance. Compare cells using the same SOC, temperature, rest, and test current; investigate outliers before grouping.", "આરામ વખતે વોલ્ટેજ મેળ ક્ષમતા/પ્રતિકાર સરખા હોવાનો પુરાવો નથી. સમાન SOC, તાપમાન, આરામ અને ટેસ્ટ કરંટ પર સરખાવો; જૂથ કરતાં પહેલાં અલગ મૂલ્યો તપાસો.", "विश्राम में वोल्टेज मिलना समान क्षमता/प्रतिरोध का प्रमाण नहीं। समान SOC, तापमान, विश्राम और टेस्ट करंट पर तुलना करें; समूह बनाने से पहले अलग मान जाँचें।")),
            correctiveActions = listOf(localized("Use only approved matching bins and assembly travelers; rework welds/modules only under the qualified process and record every cell-to-position mapping.", "મંજૂર મેચિંગ જૂથ અને એસેમ્બલી રેકોર્ડ જ વાપરો; વેલ્ડ/મોડ્યુલ માત્ર લાયક પ્રક્રિયામાં સુધારો અને દરેક સેલ-સ્થાન નકશો નોંધો.", "स्वीकृत मिलान समूह और असेंबली रिकॉर्ड ही लें; वेल्ड/मॉड्यूल योग्य प्रक्रिया में सुधारें और हर सेल-स्थान मैप दर्ज करें।")),
            practicalSections = guide(
                localized("Ageing is tracked by repeated capacity, resistance, and self-discharge tests under controlled conditions. Cell matching reduces mismatch but cannot remove manufacturing variation or replace BMS/design safeguards.", "નિયંત્રિત સ્થિતિમાં વારંવાર ક્ષમતા, પ્રતિકાર અને સ્વ-ડિસ્ચાર્જ ટેસ્ટથી એજિંગ જોવાય છે. સેલ મેચિંગ અસંગતતા ઘટાડે, પરંતુ ઉત્પાદન ફેરફાર દૂર કરતું નથી કે BMS/ડિઝાઇન સુરક્ષાનું સ્થાન લેતું નથી.", "नियंत्रित स्थिति में बार-बार क्षमता, प्रतिरोध और स्व-डिस्चार्ज टेस्ट से उम्र देखी जाती है। सेल मिलान अंतर घटाता है, पर निर्माण विविधता नहीं हटाता और BMS/डिजाइन सुरक्षा का विकल्प नहीं।"),
                localized("Traceable cycler, calibrated impedance instrument, controlled storage/thermal environment, approved matching software, insulated tools, weld/torque station, and released drawings.", "ટ્રેસેબલ સાયક્લર, કેલિબ્રેટેડ ઇમ્પીડન્સ સાધન, નિયંત્રિત સંગ્રહ/તાપાવરણ, મંજૂર મેચિંગ સોફ્ટવેર, ઇન્સ્યુલેટેડ સાધનો, વેલ્ડ/ટોર્ક સ્ટેશન અને મંજૂર ચિત્ર.", "ट्रेसेबल साइकलर, कैलिब्रेटेड इम्पीडेंस उपकरण, नियंत्रित भंडारण/ताप वातावरण, स्वीकृत मिलान सॉफ़्टवेयर, इंसुलेटेड औज़ार, वेल्ड/टॉर्क स्टेशन और जारी ड्राइंग।"),
                localized("Illustrative capacity group: 4.99 Ah, 5.00 Ah, 5.01 Ah; mean = 5.00 Ah and range = 0.02 Ah. This small sample does not define a matching tolerance or prove equal resistance.", "ક્ષમતા જૂથનું ઉદાહરણ: 4.99 Ah, 5.00 Ah, 5.01 Ah; સરેરાશ 5.00 Ah અને ફેલાવો 0.02 Ah. આ નમૂનો મેચિંગ ટોલરન્સ નક્કી કરતો નથી કે પ્રતિકાર સમાન સાબિત કરતો નથી.", "क्षमता समूह उदाहरण: 4.99 Ah, 5.00 Ah, 5.01 Ah; औसत 5.00 Ah और फैलाव 0.02 Ah। यह नमूना मिलान सहनशीलता तय नहीं करता और समान प्रतिरोध सिद्ध नहीं करता।"),
                localized("Plot capacity and resistance versus lot/position/cycle count; inspect outliers and trends, not just average. Store data with cell ID, method, temperature, current, and instrument calibration.", "લોટ/સ્થાન/ચક્ર સામે ક્ષમતા અને પ્રતિકાર ગ્રાફ કરો; માત્ર સરેરાશ નહીં, અલગ મૂલ્ય/ટ્રેન્ડ તપાસો. સેલ ID, પદ્ધતિ, તાપમાન, કરંટ અને સાધન કેલિબ્રેશન સાથે ડેટા રાખો.", "लॉट/स्थान/चक्र के विरुद्ध क्षमता और प्रतिरोध ग्राफ करें; केवल औसत नहीं, अलग मान/ट्रेंड देखें। सेल ID, विधि, तापमान, करंट और उपकरण कैलिब्रेशन सहित डेटा रखें।"),
                localized("After assembly, independently verify cell-position map, polarity, weld/torque records, insulation, harness routing, BMS sensing order, and controlled commissioning checks before release.", "એસેમ્બલી પછી રિલીઝ પહેલાં સેલ સ્થાન નકશો, પોલારિટી, વેલ્ડ/ટોર્ક રેકોર્ડ, ઇન્સ્યુલેશન, હાર્નેસ માર્ગ, BMS સેન્સ ક્રમ અને નિયંત્રિત કમિશનિંગ તપાસ સ્વતંત્ર રીતે ચકાસો.", "असेंबली के बाद रिलीज़ से पहले सेल-स्थान मैप, ध्रुवता, वेल्ड/टॉर्क रिकॉर्ड, इंसुलेशन, हार्नेस मार्ग, BMS सेंस क्रम और नियंत्रित कमीशनिंग जाँच स्वतंत्र रूप से जाँचें।"),
                localized("Cell sorting and pack assembly are trained-personnel tasks. Isolate terminals, prevent short circuits, use eye/hand protection and fire controls, and quarantine swollen, hot, damaged, or leaking cells.", "સેલ સોર્ટિંગ અને પેક એસેમ્બલી તાલીમપ્રાપ્ત કર્મચારીનું કામ છે. ટર્મિનલ આઇસોલેટ કરો, શોર્ટ અટકાવો, આંખ/હાથ સુરક્ષા અને આગ નિયંત્રણ વાપરો; ફૂલેલા/ગરમ/નુકસાન/લીક સેલ અલગ રાખો.", "सेल छँटाई और पैक असेंबली प्रशिक्षित कर्मियों का कार्य है। टर्मिनल आइसोलेट करें, शॉर्ट रोकें, आँख/हाथ सुरक्षा और आग नियंत्रण अपनाएँ; फूले/गर्म/क्षतिग्रस्त/रिसते सेल अलग रखें।")
            )
        ),
        BatteryErrorEntry(
            id = "brilliance-aging-calibration",
            title = localized("Brilliance Technology Ageing-Machine Calibration", "Brilliance Technology એજિંગ મશીન કેલિબ્રેશન", "Brilliance Technology एजिंग मशीन कैलिब्रेशन"),
            aliases = listOf("Brilliance", "aging machine", "ageing machine", "channel calibration", "battery ageing equipment", "calibration drift", "એજિંગ મશીન", "एजिंग मशीन"),
            meaning = localized("Ageing-machine calibration verifies measurement and control channels against traceable references. Exact menus, fixtures, intervals, adjustment steps, and tolerances depend on machine model and its current Brilliance Technology procedure.", "એજિંગ મશીન કેલિબ્રેશન ટ્રેસેબલ રેફરન્સ સામે માપન અને નિયંત્રણ ચેનલ ચકાસે છે. મેનુ, ફિક્સચર, અંતરાલ, એડજસ્ટમેન્ટ અને ટોલરન્સ ચોક્કસ મોડેલ તથા વર્તમાન Brilliance Technology પ્રક્રિયા પર આધારિત છે.", "एजिंग मशीन कैलिब्रेशन ट्रेसेबल संदर्भ से मापन और नियंत्रण चैनल जाँचता है। मेनू, फिक्सचर, अंतराल, समायोजन और टॉलरेंस सही मॉडल और वर्तमान Brilliance Technology प्रक्रिया पर निर्भर हैं।"),
            causes = listOf(localized("Reference drift, expired calibration, wiring/fixture resistance, channel damage, incorrect range, software/configuration change, or thermal instability.", "રેફરન્સ ડ્રિફ્ટ, સમાપ્ત કેલિબ્રેશન, વાયરિંગ/ફિક્સચર પ્રતિકાર, ચેનલ નુકસાન, ખોટી રેન્જ, સોફ્ટવેર ફેરફાર અથવા થર્મલ અસ્થિરતા.", "संदर्भ ड्रिफ्ट, समाप्त कैलिब्रेशन, वायरिंग/फिक्सचर प्रतिरोध, चैनल क्षति, गलत रेंज, सॉफ़्टवेयर बदलाव या तापीय अस्थिरता।")),
            checks = listOf(localized("Record exact model, serial, channel, software/firmware, calibration label, manual revision, and service history.", "ચોક્કસ મોડેલ, સીરિયલ, ચેનલ, સોફ્ટવેર/ફર્મવેર, કેલિબ્રેશન લેબલ, માર્ગદર્શિકા આવૃત્તિ અને સર્વિસ ઇતિહાસ નોંધો.", "सही मॉडल, सीरियल, चैनल, सॉफ़्टवेयर/फ़र्मवेयर, कैलिब्रेशन लेबल, मैनुअल संस्करण और सर्विस इतिहास दर्ज करें।"), localized("Use only traceable reference instruments and the Brilliance procedure for that exact model; inspect connectors and fixture without opening energized equipment.", "ચોક્કસ મોડેલની Brilliance પ્રક્રિયા અને ટ્રેસેબલ રેફરન્સ સાધન જ વાપરો; ચાલુ સાધન ખોલ્યા વિના કનેક્ટર/ફિક્સચર તપાસો.", "सही मॉडल की Brilliance प्रक्रिया और ट्रेसेबल संदर्भ उपकरण ही लें; सक्रिय उपकरण खोले बिना कनेक्टर/फिक्सचर देखें।"), localized("Have authorized calibration personnel record as-found data before any adjustment and as-left data afterward.", "કોઈ એડજસ્ટમેન્ટ પહેલાં અધિકૃત કેલિબ્રેશન કર્મચારી as-found ડેટા અને પછી as-left ડેટા નોંધે.", "किसी समायोजन से पहले अधिकृत कैलिब्रेशन कर्मी as-found डेटा और बाद में as-left डेटा दर्ज करे।")),
            troubleshooting = listOf(localized("If a channel is out of the calibration plan, stop using it for product decisions, label/quarantine the channel, and distinguish reference, lead, fixture, and instrument faults.", "ચેનલ કેલિબ્રેશન યોજનાથી બહાર હોય તો ઉત્પાદન નિર્ણય માટે વાપરવાનું બંધ કરો, લેબલ/અલગ રાખો અને રેફરન્સ, લીડ, ફિક્સચર તથા સાધન ખામી અલગ ઓળખો.", "चैनल कैलिब्रेशन योजना से बाहर हो तो उत्पाद निर्णय के लिए उपयोग रोकें, लेबल/अलग रखें और संदर्भ, लीड, फिक्सचर तथा उपकरण दोष अलग करें।")),
            correctiveActions = listOf(localized("Only authorized calibration staff may adjust the machine using the controlled procedure. Contact Brilliance Technology support for model-specific steps; do not guess offsets or tolerances.", "મંજૂર પ્રક્રિયા મુજબ માત્ર અધિકૃત કેલિબ્રેશન કર્મચારી મશીન એડજસ્ટ કરે. મોડેલ પગલાં માટે Brilliance Technology સપોર્ટ લો; ઓફસેટ/ટોલરન્સ અનુમાનશો નહીં.", "नियंत्रित प्रक्रिया से केवल अधिकृत कैलिब्रेशन कर्मी मशीन समायोजित करे। मॉडल-विशिष्ट चरणों के लिए Brilliance Technology सहायता लें; ऑफ़सेट/टॉलरेंस न अनुमानें।")),
            practicalSections = guide(
                localized("Calibration compares commanded/measured voltage, current, and time channels with traceable references to quantify measurement error; calibration is not the same as repairing a failed channel.", "કેલિબ્રેશન કમાન્ડ/માપેલા વોલ્ટેજ, કરંટ અને સમય ચેનલને ટ્રેસેબલ રેફરન્સ સાથે સરખાવી માપ ભૂલ ગણે છે; કેલિબ્રેશન ખામીયુક્ત ચેનલની મરામત સમાન નથી.", "कैलिब्रेशन कमांड/मापे वोल्टेज, करंट और समय चैनल को ट्रेसेबल संदर्भ से मिलाकर माप त्रुटि बताता है; कैलिब्रेशन खराब चैनल की मरम्मत नहीं है।"),
                localized("Exact machine manual and model-specific calibration kit, in-date traceable volt/current references, approved leads, environmental record, and authorized calibration technician.", "ચોક્કસ મશીન માર્ગદર્શિકા/મોડેલ કિટ, માન્ય ટ્રેસેબલ વોલ્ટ/કરંટ રેફરન્સ, મંજૂર લીડ, પર્યાવરણ રેકોર્ડ અને અધિકૃત કેલિબ્રેશન ટેક્નિશિયન.", "सही मशीन मैनुअल/मॉडल किट, वैध ट्रेसेबल वोल्ट/करंट संदर्भ, स्वीकृत लीड, वातावरण रिकॉर्ड और अधिकृत कैलिब्रेशन तकनीशियन।"),
                localized("Illustrative observation only: traceable reference 1.000 A, channel displays 1.003 A, difference +0.003 A. Whether this is acceptable can only be decided from that model's calibration plan.", "માત્ર ઉદાહરણ નિરીક્ષણ: ટ્રેસેબલ રેફરન્સ 1.000 A, ચેનલ 1.003 A, તફાવત +0.003 A. સ્વીકાર્યતા તે મોડેલની કેલિબ્રેશન યોજનાથી જ નક્કી થાય.", "केवल उदाहरण निरीक्षण: ट्रेसेबल संदर्भ 1.000 A, चैनल 1.003 A, अंतर +0.003 A। स्वीकार्यता उसी मॉडल की कैलिब्रेशन योजना तय करेगी।"),
                localized("Review as-found/as-left error by channel and range; look for consistent offset, gain error, drift, noise, and warm-up effects. Never call a channel PASS from one point alone.", "ચેનલ/રેન્જ મુજબ as-found/as-left ભૂલ જુઓ; સ્થિર ઓફસેટ, ગેઇન ભૂલ, ડ્રિફ્ટ, અવાજ અને વોર્મ-અપ અસર તપાસો. એક બિંદુથી ચેનલ PASS ન કહો.", "चैनल/रेंज अनुसार as-found/as-left त्रुटि देखें; स्थिर ऑफ़सेट, गेन त्रुटि, ड्रिफ्ट, शोर और वार्म-अप प्रभाव जाँचें। एक बिंदु से चैनल PASS न कहें।"),
                localized("After authorized calibration, repeat the complete model-prescribed points/ranges with independent references, verify records and due date, and release the channel only when the approved plan permits.", "અધિકૃત કેલિબ્રેશન પછી મોડેલના બધા નિર્ધારિત બિંદુ/રેન્જ સ્વતંત્ર રેફરન્સથી ફરી લો, રેકોર્ડ/તારીખ ચકાસો અને મંજૂર યોજના કહે ત્યારે જ ચેનલ રિલીઝ કરો.", "अधिकृत कैलिब्रेशन के बाद मॉडल के सभी निर्धारित बिंदु/रेंज स्वतंत्र संदर्भ से दोहराएँ, रिकॉर्ड/तिथि जाँचें और स्वीकृत योजना अनुमति दे तभी चैनल रिलीज़ करें।"),
                localized("Do not enter service menus, alter offsets, or connect references to an energized channel without the controlled Brilliance procedure. Follow electrical isolation and equipment safety rules.", "નિયંત્રિત Brilliance પ્રક્રિયા વિના સર્વિસ મેનુ ખોલશો નહીં, ઓફસેટ બદલશો નહીં અને ચાલુ ચેનલ સાથે રેફરન્સ ન જોડો. વિદ્યુત આઇસોલેશન/સાધન સુરક્ષા અનુસરો.", "नियंत्रित Brilliance प्रक्रिया बिना सर्विस मेनू न खोलें, ऑफ़सेट न बदलें और सक्रिय चैनल से संदर्भ न जोड़ें। विद्युत आइसोलेशन/उपकरण सुरक्षा मानें।")
            )
        )
    )
}
