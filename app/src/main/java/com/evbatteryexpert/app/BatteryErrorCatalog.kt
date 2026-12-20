package com.evbatteryexpert.app

import java.util.Locale

enum class SearchLanguage(val displayName: String) {
    ENGLISH("English"),
    GUJARATI("ગુજરાતી"),
    HINDI("हिन्दी")
}

enum class KnowledgeSectionType {
    WORKING_PRINCIPLE,
    TOOLS,
    SAMPLE_READINGS,
    INTERPRETATION,
    VALIDATION,
    SAFETY
}

data class LocalizedText(
    val english: String,
    val gujarati: String,
    val hindi: String
) {
    fun forLanguage(language: SearchLanguage): String = when (language) {
        SearchLanguage.ENGLISH -> english
        SearchLanguage.GUJARATI -> gujarati
        SearchLanguage.HINDI -> hindi
    }

    fun allLanguages(): List<String> = listOf(english, gujarati, hindi)
}

data class KnowledgeSection(
    val type: KnowledgeSectionType,
    val items: List<LocalizedText>
)

data class BatteryErrorEntry(
    val id: String,
    val title: LocalizedText,
    val aliases: List<String>,
    val meaning: LocalizedText,
    val causes: List<LocalizedText>,
    val checks: List<LocalizedText>,
    val troubleshooting: List<LocalizedText>,
    val correctiveActions: List<LocalizedText>,
    val practicalSections: List<KnowledgeSection> = emptyList()
) {
    fun searchText(): String = (
        listOf(id.replace('-', ' ')) + aliases + title.allLanguages() + meaning.allLanguages() +
            causes.flatMap { it.allLanguages() } + checks.flatMap { it.allLanguages() } +
            troubleshooting.flatMap { it.allLanguages() } +
            correctiveActions.flatMap { it.allLanguages() } +
            practicalSections.flatMap { section -> section.items.flatMap { it.allLanguages() } }
        ).joinToString(" ").lowercase(Locale.ROOT)
}

data class SearchUiCopy(
    val title: String,
    val subtitle: String,
    val languageLabel: String,
    val searchHint: String,
    val searchButton: String,
    val initialMessage: String,
    val emptyMessage: String,
    val noMatchMessage: String,
    val noMatchHint: String,
    val viewDetails: String,
    val closeButton: String,
    val resultCount: (Int) -> String,
    val meaningHeading: String,
    val causesHeading: String,
    val checkingProcedureHeading: String,
    val troubleshootingHeading: String,
    val correctiveActionsHeading: String,
    val workingPrincipleHeading: String,
    val toolsHeading: String,
    val sampleReadingsHeading: String,
    val interpretationHeading: String,
    val validationHeading: String,
    val safetyHeading: String,
    val stopHeading: String,
    val safetyGuidance: String,
    val stopGuidance: String
)

object BatteryErrorCatalog {
    private fun text(english: String, gujarati: String, hindi: String) =
        LocalizedText(english, gujarati, hindi)

    private val existingEntries = listOf(
        BatteryErrorEntry(
            id = "under-voltage",
            title = text("Under Voltage", "અંડર વોલ્ટેજ", "अंडर वोल्टेज"),
            aliases = listOf("UV", "low voltage", "cell voltage low", "undervoltage"),
            meaning = text(
                "One or more cells or the battery pack are reporting voltage below the limit defined by the battery manufacturer.",
                "એક અથવા વધુ સેલ અથવા બેટરી પેકનું વોલ્ટેજ ઉત્પાદક દ્વારા નક્કી કરેલી મર્યાદાથી ઓછું દર્શાવે છે.",
                "एक या अधिक सेल या बैटरी पैक का वोल्टेज निर्माता द्वारा तय सीमा से कम दिख रहा है।"
            ),
            causes = listOf(
                text("Low state of charge, cell imbalance, cell ageing, or a high load.", "ચાર્જ ઓછો હોવો, સેલમાં અસંતુલન, સેલ જૂના થવા અથવા વધુ લોડ.", "कम चार्ज, सेल असंतुलन, सेल का पुराना होना या अधिक लोड।"),
                text("A loose or damaged connection, or an inaccurate voltage sensor reading.", "ઢીલો અથવા નુકસાન પામેલો કનેક્શન, અથવા વોલ્ટેજ સેન્સરનું ખોટું રીડિંગ.", "ढीला या खराब कनेक्शन, या वोल्टेज सेंसर की गलत रीडिंग।")
            ),
            checks = listOf(
                text("Record the exact warning, time, charge level, and what the vehicle was doing.", "ચોક્કસ ચેતવણી, સમય, ચાર્જનું સ્તર અને વાહન શું કરતું હતું તે નોંધો.", "सटीक चेतावनी, समय, चार्ज स्तर और वाहन की स्थिति लिखें।"),
                text("Review only the driver display or approved app for cell/pack readings and recent fault history.", "સેલ/પેક રીડિંગ અને તાજેતરના ફોલ્ટ માટે માત્ર વાહનના ડિસ્પ્લે અથવા માન્ય એપ તપાસો.", "सेल/पैक रीडिंग और हाल के फॉल्ट केवल वाहन डिस्प्ले या स्वीकृत ऐप में देखें।"),
                text("Have a qualified technician compare measurements with the cell datasheet and battery specifications.", "લાયક ટેક્નિશિયન પાસે માપ સેલ ડેટાશીટ અને બેટરી સ્પેસિફિકેશન સાથે સરખાવો.", "योग्य तकनीशियन से मापों की तुलना सेल डेटाशीट और बैटरी विनिर्देशों से करवाएँ।")
            ),
            troubleshooting = listOf(
                text("Compare readings with the specified range for the reported operating condition; do not infer a failed cell from one isolated reading.", "રીડિંગને સંબંધિત કામગીરીની સ્થિતિ માટેની નિર્દિષ્ટ મર્યાદા સાથે સરખાવો; એક જ રીડિંગ પરથી સેલ નિષ્ફળ હોવાનું ન માનો.", "रीडिंग को उस संचालन स्थिति की तय सीमा से मिलाएँ; केवल एक रीडिंग से सेल को खराब न मानें।"),
                text("If the warning persists, avoid heavy load and arrange qualified diagnosis.", "ચેતવણી ચાલુ રહે તો વધુ લોડ ટાળો અને લાયક ટેક્નિશિયનથી તપાસ કરાવો.", "चेतावनी बनी रहे तो अधिक लोड से बचें और योग्य तकनीशियन से जाँच करवाएँ।")
            ),
            correctiveActions = listOf(
                text("Use only the vehicle's approved charging procedure if the manual permits; have imbalance, sensing, or cell faults repaired by an authorized technician.", "માર્ગદર્શિકા મંજૂરી આપે ત્યારે જ વાહનની માન્ય ચાર્જિંગ પ્રક્રિયા વાપરો; અસંતુલન, સેન્સિંગ અથવા સેલ ફોલ્ટ અધિકૃત ટેક્નિશિયન પાસે સુધરાવો.", "मैनुअल अनुमति दे तभी वाहन की स्वीकृत चार्जिंग प्रक्रिया अपनाएँ; असंतुलन, सेंसिंग या सेल फॉल्ट अधिकृत तकनीशियन से ठीक करवाएँ।")
            )
        ),
        BatteryErrorEntry(
            id = "over-voltage",
            title = text("Over Voltage", "ઓવર વોલ્ટેજ", "ओवर वोल्टेज"),
            aliases = listOf("OV", "high voltage", "cell voltage high", "overvoltage"),
            meaning = text(
                "One or more cells or the pack are reporting voltage above the limit specified for the battery.",
                "એક અથવા વધુ સેલ અથવા પેકનું વોલ્ટેજ બેટરી માટે નિર્દિષ્ટ મર્યાદાથી વધુ દર્શાવે છે.",
                "एक या अधिक सेल या पैक का वोल्टेज बैटरी के लिए तय सीमा से अधिक दिख रहा है।"
            ),
            causes = listOf(
                text("A charging setting or charger output that does not match the battery specifications.", "ચાર્જિંગ સેટિંગ અથવા ચાર્જરનું આઉટપુટ બેટરી સ્પેસિફિકેશન સાથે ન મળવું.", "चार्जिंग सेटिंग या चार्जर आउटपुट का बैटरी विनिर्देशों से मेल न खाना।"),
                text("Cell imbalance, a charger/BMS fault, or an inaccurate voltage sensor.", "સેલ અસંતુલન, ચાર્જર/BMS ફોલ્ટ અથવા વોલ્ટેજ સેન્સરનું ખોટું રીડિંગ.", "सेल असंतुलन, चार्जर/BMS फॉल्ट या वोल्टेज सेंसर की गलत रीडिंग।")
            ),
            checks = listOf(
                text("Stop charging using the normal controls if the warning is active; do not disconnect high-voltage parts.", "ચેતવણી સક્રિય હોય તો સામાન્ય કંટ્રોલથી ચાર્જિંગ બંધ કરો; હાઈ-વોલ્ટેજ ભાગો ડિસ્કનેક્ટ ન કરો.", "चेतावनी सक्रिय हो तो सामान्य नियंत्रण से चार्जिंग रोकें; हाई-वोल्टेज हिस्से डिस्कनेक्ट न करें।"),
                text("Check the charger model and user-visible settings against the battery/vehicle manual; do not change protection limits.", "ચાર્જર મોડેલ અને વપરાશકર્તાને દેખાતી સેટિંગ બેટરી/વાહન માર્ગદર્શિકા સાથે સરખાવો; સુરક્ષા મર્યાદા ન બદલો.", "चार्जर मॉडल और दिखने वाली सेटिंग बैटरी/वाहन मैनुअल से मिलाएँ; सुरक्षा सीमाएँ न बदलें।"),
                text("Ask a qualified technician to review cell readings, charger operation, and sensor data.", "લાયક ટેક્નિશિયન પાસે સેલ રીડિંગ, ચાર્જર કામગીરી અને સેન્સર ડેટા તપાસાવો.", "योग्य तकनीशियन से सेल रीडिंग, चार्जर संचालन और सेंसर डेटा जाँच करवाएँ।")
            ),
            troubleshooting = listOf(
                text("Stop charging with the normal controls and preserve any charger/BMS warning details. Do not retry repeatedly or alter charge limits.", "સામાન્ય કંટ્રોલથી ચાર્જિંગ બંધ કરો અને ચાર્જર/BMS ચેતવણીની વિગતો નોંધો. વારંવાર ફરી પ્રયાસ કે ચાર્જ મર્યાદામાં ફેરફાર ન કરો.", "सामान्य नियंत्रण से चार्जिंग रोकें और चार्जर/BMS चेतावनी का विवरण सुरक्षित रखें। बार-बार प्रयास या चार्ज सीमा में बदलाव न करें।")
            ),
            correctiveActions = listOf(
                text("Have the charger, BMS readings, and sensing circuit checked against the exact battery specification by a qualified technician before charging again.", "ફરી ચાર્જ કરતાં પહેલાં લાયક ટેક્નિશિયન પાસે ચાર્જર, BMS રીડિંગ અને સેન્સિંગ સર્કિટ ચોક્કસ બેટરી સ્પેસિફિકેશન મુજબ તપાસાવો.", "दोबारा चार्ज करने से पहले योग्य तकनीशियन से चार्जर, BMS रीडिंग और सेंसिंग सर्किट की जाँच बैटरी विनिर्देशों के अनुसार करवाएँ।")
            )
        ),
        BatteryErrorEntry(
            id = "delta-v",
            title = text("Delta V", "ડેલ્ટા V", "डेल्टा V"),
            aliases = listOf("DV", "delta voltage", "voltage difference", "cell imbalance", "delta-v"),
            meaning = text(
                "Delta V usually describes a voltage difference, such as the spread between cells. The exact calculation and allowed range depend on the battery manufacturer.",
                "ડેલ્ટા V સામાન્ય રીતે વોલ્ટેજનો તફાવત દર્શાવે છે, જેમ કે સેલ વચ્ચેનો તફાવત. ચોક્કસ ગણતરી અને માન્ય મર્યાદા ઉત્પાદક પર આધારિત છે.",
                "डेल्टा V आमतौर पर वोल्टेज का अंतर, जैसे सेल के बीच का अंतर, बताता है। सटीक गणना और स्वीकार्य सीमा निर्माता पर निर्भर करती है।"
            ),
            causes = listOf(
                text("Cell imbalance, different cell ageing, or a change in load or temperature.", "સેલ અસંતુલન, સેલનું અલગ-અલગ જૂનું થવું, અથવા લોડ/તાપમાનમાં ફેરફાર.", "सेल असंतुलन, सेल का अलग-अलग पुराना होना, या लोड/तापमान में बदलाव।"),
                text("A voltage sensing, wiring, or BMS reporting problem.", "વોલ્ટેજ સેન્સિંગ, વાયરિંગ અથવા BMS રિપોર્ટિંગની સમસ્યા.", "वोल्टेज सेंसिंग, वायरिंग या BMS रिपोर्टिंग की समस्या।")
            ),
            checks = listOf(
                text("Note the displayed Delta V, operating condition, and any related cell or BMS warnings.", "દર્શાવેલ ડેલ્ટા V, કામગીરીની સ્થિતિ અને સંબંધિત સેલ/BMS ચેતવણીઓ નોંધો.", "दिखाया गया डेल्टा V, संचालन की स्थिति और संबंधित सेल/BMS चेतावनियाँ लिखें।"),
                text("Use only manufacturer-provided monitoring screens; do not probe cells or terminals.", "માત્ર ઉત્પાદકની મોનિટરિંગ સ્ક્રીન વાપરો; સેલ અથવા ટર્મિનલ પર પ્રોબ ન લગાવો.", "केवल निर्माता की मॉनिटरिंग स्क्रीन देखें; सेल या टर्मिनल पर प्रोब न लगाएँ।"),
                text("Have a technician assess the reading using the battery specifications and service procedure.", "ટેક્નિશિયન પાસે બેટરી સ્પેસિફિકેશન અને સર્વિસ પ્રક્રિયા મુજબ રીડિંગનું મૂલ્યાંકન કરાવો.", "तकनीशियन से बैटरी विनिर्देशों और सर्विस प्रक्रिया के अनुसार रीडिंग का आकलन करवाएँ।")
            ),
            troubleshooting = listOf(
                text("Compare the cell spread at similar charge and load conditions over time. A changing spread or related warning needs technician review.", "સમાન ચાર્જ અને લોડ સ્થિતિમાં સમયાંતરે સેલનો તફાવત સરખાવો. તફાવત બદલાય અથવા સંબંધિત ચેતવણી આવે તો ટેક્નિશિયનને બતાવો.", "समान चार्ज और लोड स्थिति में समय के साथ सेल अंतर की तुलना करें। अंतर बदले या संबंधित चेतावनी आए तो तकनीशियन से जाँच करवाएँ।")
            ),
            correctiveActions = listOf(
                text("Use only the battery maker's approved balancing or service procedure; do not manually balance cells or change BMS limits.", "માત્ર બેટરી ઉત્પાદકની માન્ય બેલેન્સિંગ અથવા સર્વિસ પ્રક્રિયા વાપરો; સેલ જાતે બેલેન્સ કે BMS મર્યાદા ન બદલો.", "केवल बैटरी निर्माता की स्वीकृत बैलेंसिंग या सर्विस प्रक्रिया अपनाएँ; सेल स्वयं बैलेंस न करें और BMS सीमा न बदलें।")
            )
        ),
        BatteryErrorEntry(
            id = "delta-t",
            title = text("Delta T", "ડેલ્ટા T", "डेल्टा T"),
            aliases = listOf("DT", "delta temperature", "temperature difference", "thermal spread", "delta-t"),
            meaning = text(
                "Delta T describes a temperature difference between monitored points; the definition and permitted range are manufacturer-specific.",
                "ડેલ્ટા T મોનિટર કરેલા બિંદુઓ વચ્ચેનો તાપમાન તફાવત દર્શાવે છે; વ્યાખ્યા અને માન્ય મર્યાદા ઉત્પાદક મુજબ બદલાય છે.",
                "डेल्टा T मॉनिटर किए गए बिंदुओं के बीच तापमान का अंतर बताता है; परिभाषा और सीमा निर्माता के अनुसार बदलती है।"
            ),
            causes = listOf(
                text("Uneven cooling/heating, a blocked cooling path, or different cell loading.", "અસમાન ઠંડક/ગરમી, અવરોધિત કૂલિંગ માર્ગ અથવા સેલ પર અલગ લોડ.", "असमान कूलिंग/हीटिंग, अवरुद्ध कूलिंग मार्ग या सेल पर अलग लोड।"),
                text("A temperature sensor fault, wiring issue, or uneven environment.", "તાપમાન સેન્સર ફોલ્ટ, વાયરિંગ સમસ્યા અથવા અસમાન આસપાસનું વાતાવરણ.", "तापमान सेंसर फॉल्ट, वायरिंग समस्या या असमान वातावरण।")
            ),
            checks = listOf(
                text("Record the displayed temperatures, Delta T, and whether the vehicle was charging or in use.", "દર્શાવેલ તાપમાન, ડેલ્ટા T અને વાહન ચાર્જિંગમાં હતું કે ઉપયોગમાં તે નોંધો.", "दिखाए गए तापमान, डेल्टा T और वाहन चार्ज हो रहा था या चल रहा था, यह लिखें।"),
                text("Check only user-accessible cooling alerts and keep external vents clear as the manual directs.", "માત્ર વપરાશકર્તાને ઉપલબ્ધ કૂલિંગ ચેતવણીઓ તપાસો અને માર્ગદર્શિકા મુજબ બહારના વેન્ટ ખુલ્લા રાખો.", "केवल उपयोगकर्ता को दिखने वाली कूलिंग चेतावनियाँ देखें और मैनुअल के अनुसार बाहरी वेंट खुले रखें।"),
                text("Ask a technician to check sensor readings and cooling performance against battery specifications.", "ટેક્નિશિયન પાસે સેન્સર રીડિંગ અને કૂલિંગ કામગીરી બેટરી સ્પેસિફિકેશન મુજબ તપાસાવો.", "तकनीशियन से सेंसर रीडिंग और कूलिंग प्रदर्शन बैटरी विनिर्देशों के अनुसार जँचवाएँ।")
            ),
            troubleshooting = listOf(
                text("Compare readings at similar ambient temperature and operating conditions; follow any vehicle warning about thermal limits.", "સમાન આસપાસના તાપમાન અને કામગીરીની સ્થિતિમાં રીડિંગ સરખાવો; તાપમાન મર્યાદા અંગે વાહનની ચેતવણી અનુસરો.", "समान बाहरी तापमान और संचालन स्थिति में रीडिंग की तुलना करें; तापमान सीमा की वाहन चेतावनी मानें।")
            ),
            correctiveActions = listOf(
                text("Keep user-accessible vents clear as directed. Have cooling, sensor, or wiring faults repaired using the manufacturer's service procedure.", "સૂચના મુજબ વપરાશકર્તાને ઉપલબ્ધ વેન્ટ ખુલ્લા રાખો. કૂલિંગ, સેન્સર અથવા વાયરિંગ ફોલ્ટ ઉત્પાદકની સર્વિસ પ્રક્રિયા મુજબ સુધરાવો.", "निर्देशानुसार उपयोगकर्ता के लिए उपलब्ध वेंट खुले रखें। कूलिंग, सेंसर या वायरिंग फॉल्ट निर्माता की सर्विस प्रक्रिया से ठीक करवाएँ।")
            )
        ),
        BatteryErrorEntry(
            id = "delta-b",
            title = text("Delta B", "ડેલ્ટા B", "डेल्टा B"),
            aliases = listOf("DB", "delta-b", "battery delta b"),
            meaning = text(
                "Delta B has no universal definition across battery systems. Its meaning, calculation, and limits must be confirmed in the specific BMS or vehicle service documentation.",
                "બેટરી સિસ્ટમોમાં Delta B ની કોઈ સર્વમાન્ય વ્યાખ્યા નથી. તેનો અર્થ, ગણતરી અને મર્યાદા સંબંધિત BMS અથવા વાહનની સર્વિસ માર્ગદર્શિકામાંથી ખાતરી કરો.",
                "बैटरी प्रणालियों में Delta B की कोई सार्वभौमिक परिभाषा नहीं है। इसका अर्थ, गणना और सीमा संबंधित BMS या वाहन सर्विस दस्तावेज़ से पुष्टि करें।"
            ),
            causes = listOf(
                text("A manufacturer-specific imbalance or battery metric has crossed its configured threshold.", "ઉત્પાદક-વિશિષ્ટ અસંતુલન અથવા બેટરી માપ તેની નિર્ધારિત મર્યાદા પાર કરી ગયું હોઈ શકે.", "निर्माता-विशिष्ट असंतुलन या बैटरी माप अपनी तय सीमा पार कर गया हो सकता है।"),
                text("A sensor, communications, configuration, or BMS reporting issue.", "સેન્સર, સંચાર, કન્ફિગરેશન અથવા BMS રિપોર્ટિંગની સમસ્યા.", "सेंसर, संचार, कॉन्फ़िगरेशन या BMS रिपोर्टिंग की समस्या।")
            ),
            checks = listOf(
                text("Record the exact label, code, device/app, and surrounding warnings; do not assume what B means.", "ચોક્કસ લેબલ, કોડ, ઉપકરણ/એપ અને અન્ય ચેતવણીઓ નોંધો; B નો અર્થ અનુમાનથી ન નક્કી કરો.", "सटीक लेबल, कोड, डिवाइस/ऐप और अन्य चेतावनियाँ लिखें; B का अर्थ अनुमान से न लगाएँ।"),
                text("Look up the term in the exact battery/BMS documentation for that model.", "તે મોડેલની ચોક્કસ બેટરી/BMS માર્ગદર્શિકામાં આ શબ્દ શોધો.", "उस मॉडल के सटीक बैटरी/BMS दस्तावेज़ में यह शब्द देखें।"),
                text("Have an authorized technician interpret the data and check the system configuration.", "અધિકૃત ટેક્નિશિયન પાસે ડેટાનો અર્થ સમજાવો અને સિસ્ટમ કન્ફિગરેશન તપાસાવો.", "अधिकृत तकनीशियन से डेटा का अर्थ समझें और सिस्टम कॉन्फ़िगरेशन जँचवाएँ।")
            ),
            troubleshooting = listOf(
                text("Confirm the exact model-specific definition and compare the reported value only with its approved service criteria.", "ચોક્કસ મોડેલ મુજબનો અર્થ ખાતરી કરો અને દર્શાવેલ મૂલ્ય માત્ર માન્ય સર્વિસ માપદંડ સાથે સરખાવો.", "सटीक मॉडल-विशिष्ट अर्थ की पुष्टि करें और दिखाए गए मान को केवल स्वीकृत सर्विस मानदंड से मिलाएँ।")
            ),
            correctiveActions = listOf(
                text("Follow the documented service action for that battery/BMS model; do not alter thresholds or assume Delta B has a universal meaning.", "તે બેટરી/BMS મોડેલ માટે દસ્તાવેજિત સર્વિસ પગલાં અનુસરો; મર્યાદા ન બદલો અને Delta B નો એક જ સર્વમાન્ય અર્થ છે એવું ન માનો.", "उस बैटरी/BMS मॉडल की दस्तावेज़ित सर्विस कार्रवाई अपनाएँ; सीमा न बदलें और Delta B का सार्वभौमिक अर्थ न मानें।")
            )
        ),
        BatteryErrorEntry(
            id = "bms-error",
            title = text("BMS Error", "BMS ભૂલ", "BMS त्रुटि"),
            aliases = listOf("BMS", "battery management system", "battery controller", "bms fault", "BMS Fault"),
            meaning = text(
                "The Battery Management System has reported a fault. This general message does not identify which protection, sensor, or component is involved.",
                "બેટરી મેનેજમેન્ટ સિસ્ટમે ફોલ્ટ દર્શાવ્યો છે. આ સામાન્ય સંદેશ કયું પ્રોટેક્શન, સેન્સર અથવા ભાગ સંકળાયેલ છે તે જણાવતો નથી.",
                "बैटरी मैनेजमेंट सिस्टम ने फॉल्ट बताया है। यह सामान्य संदेश नहीं बताता कि कौन-सा प्रोटेक्शन, सेंसर या भाग प्रभावित है।"
            ),
            causes = listOf(
                text("A cell, voltage/temperature sensor, contactor, or communication fault.", "સેલ, વોલ્ટેજ/તાપમાન સેન્સર, કોન્ટેક્ટર અથવા સંચાર ફોલ્ટ.", "सेल, वोल्टेज/तापमान सेंसर, कॉन्टैक्टर या संचार फॉल्ट।"),
                text("Low auxiliary supply, software/configuration issue, or another protection event.", "ઓછી સહાયક વીજ પુરવઠા, સોફ્ટવેર/કન્ફિગરેશન સમસ્યા અથવા અન્ય પ્રોટેક્શન ઘટના.", "कम सहायक बिजली, सॉफ़्टवेयर/कॉन्फ़िगरेशन समस्या या कोई अन्य प्रोटेक्शन घटना।")
            ),
            checks = listOf(
                text("Write down the full BMS code and all warnings shown by the vehicle or approved app.", "વાહન અથવા માન્ય એપમાં દર્શાવેલો સંપૂર્ણ BMS કોડ અને બધી ચેતવણીઓ નોંધો.", "वाहन या स्वीकृत ऐप में दिखा पूरा BMS कोड और सभी चेतावनियाँ लिखें।"),
                text("Check the owner manual for the exact code and any safe user-level action.", "ચોક્કસ કોડ અને સુરક્ષિત વપરાશકર્તા-સ્તરની કાર્યવાહી માટે માલિક માર્ગદર્શિકા જુઓ.", "सटीक कोड और सुरक्षित उपयोगकर्ता-स्तर की कार्रवाई के लिए मालिक मैनुअल देखें।"),
                text("Request a qualified technician to read diagnostic logs; never bypass a BMS protection.", "લાયક ટેક્નિશિયન પાસે ડાયગ્નોસ્ટિક લોગ વાંચાવો; BMS પ્રોટેક્શન ક્યારેય બાયપાસ ન કરો.", "योग्य तकनीशियन से डायग्नोस्टिक लॉग पढ़वाएँ; BMS प्रोटेक्शन कभी बायपास न करें।")
            ),
            troubleshooting = listOf(
                text("Record whether the fault is persistent or intermittent and note any related voltage, temperature, or communication warnings.", "ફોલ્ટ સતત છે કે વચ્ચે-વચ્ચે આવે છે તે નોંધો અને સંબંધિત વોલ્ટેજ, તાપમાન અથવા સંચાર ચેતવણીઓ લખો.", "फॉल्ट लगातार है या रुक-रुककर आता है, लिखें और संबंधित वोल्टेज, तापमान या संचार चेतावनियाँ नोट करें।")
            ),
            correctiveActions = listOf(
                text("Have an authorized technician retrieve diagnostic codes and repair the reported cause. Never reset protections to keep operating.", "અધિકૃત ટેક્નિશિયન પાસે ડાયગ્નોસ્ટિક કોડ વાંચાવી મૂળ કારણ સુધરાવો. વાહન ચલાવવા માટે સુરક્ષા રીસેટ ન કરો.", "अधिकृत तकनीशियन से डायग्नोस्टिक कोड पढ़वाकर कारण ठीक करवाएँ। वाहन चलाते रहने के लिए सुरक्षा रीसेट न करें।")
            )
        ),
        BatteryErrorEntry(
            id = "imd-insulation",
            title = text("IMD / Insulation Fault", "IMD / ઇન્સ્યુલેશન ફોલ્ટ", "IMD / इंसुलेशन फॉल्ट"),
            aliases = listOf("IMD", "IMD fault", "insulation fault", "isolation fault", "ground fault", "leakage"),
            meaning = text(
                "The insulation monitoring system has detected or suspects an insulation/isolation problem in a high-voltage system. Treat this as a serious electrical safety warning.",
                "ઇન્સ્યુલેશન મોનિટરિંગ સિસ્ટમે હાઈ-વોલ્ટેજ સિસ્ટમમાં ઇન્સ્યુલેશન/આઇસોલેશનની સમસ્યા શોધી છે અથવા શંકા દર્શાવી છે. આ ગંભીર વિદ્યુત સુરક્ષા ચેતવણી છે.",
                "इंसुलेशन मॉनिटरिंग सिस्टम ने हाई-वोल्टेज सिस्टम में इंसुलेशन/आइसोलेशन समस्या का संकेत दिया है। इसे गंभीर विद्युत सुरक्षा चेतावनी मानें।"
            ),
            causes = listOf(
                text("Damaged insulation, moisture/contamination, or a damaged high-voltage component.", "નુકસાન પામેલું ઇન્સ્યુલેશન, ભેજ/ગંદકી અથવા નુકસાન પામેલો હાઈ-વોલ્ટેજ ભાગ.", "क्षतिग्रस्त इंसुलेशन, नमी/गंदगी या क्षतिग्रस्त हाई-वोल्टेज भाग।"),
                text("An IMD sensor, wiring, or monitoring-system fault.", "IMD સેન્સર, વાયરિંગ અથવા મોનિટરિંગ સિસ્ટમનો ફોલ્ટ.", "IMD सेंसर, वायरिंग या मॉनिटरिंग सिस्टम का फॉल्ट।")
            ),
            checks = listOf(
                text("Stop charging and follow the vehicle manual's fault instructions; do not touch or inspect high-voltage parts.", "ચાર્જિંગ બંધ કરો અને વાહન માર્ગદર્શિકાની સૂચનાઓ અનુસરો; હાઈ-વોલ્ટેજ ભાગોને સ્પર્શો કે તપાસો નહીં.", "चार्जिंग रोकें और वाहन मैनुअल के निर्देश मानें; हाई-वोल्टेज हिस्सों को न छुएँ, न जाँचें।"),
                text("Record the warning and whether it appeared during charging, after rain, or after service.", "ચેતવણી અને તે ચાર્જિંગ વખતે, વરસાદ પછી કે સર્વિસ પછી દેખાઈ તે નોંધો.", "चेतावनी और यह चार्जिंग के दौरान, बारिश के बाद या सर्विस के बाद आई, यह लिखें।"),
                text("Arrange inspection by a qualified high-voltage EV technician before using or charging again.", "ફરી ઉપયોગ અથવા ચાર્જ કરતા પહેલાં લાયક હાઈ-વોલ્ટેજ EV ટેક્નિશિયનથી તપાસ કરાવો.", "दोबारा उपयोग या चार्ज करने से पहले योग्य हाई-वोल्टेज EV तकनीशियन से जाँच करवाएँ।")
            ),
            troubleshooting = listOf(
                text("Treat an active IMD/isolation warning as a serious high-voltage safety issue. Do not touch the vehicle's exposed electrical parts or attempt measurements.", "સક્રિય IMD/આઇસોલેશન ચેતવણીને ગંભીર હાઈ-વોલ્ટેજ જોખમ માનો. ખુલ્લા વિદ્યુત ભાગો સ્પર્શો નહીં કે માપવાનો પ્રયાસ ન કરો.", "सक्रिय IMD/आइसोलेशन चेतावनी को गंभीर हाई-वोल्टेज जोखिम मानें। खुले विद्युत हिस्से न छुएँ और मापने का प्रयास न करें।")
            ),
            correctiveActions = listOf(
                text("Keep the vehicle out of service and arrange qualified high-voltage inspection. Resume use only after the manufacturer-approved repair and safety checks.", "વાહનનો ઉપયોગ બંધ રાખો અને લાયક હાઈ-વોલ્ટેજ તપાસ કરાવો. ઉત્પાદક માન્ય મરામત અને સુરક્ષા તપાસ પછી જ ફરી વાપરો.", "वाहन का उपयोग रोकें और योग्य हाई-वोल्टेज जाँच करवाएँ। निर्माता-अनुमोदित मरम्मत और सुरक्षा जाँच के बाद ही फिर उपयोग करें।")
            )
        ),
        BatteryErrorEntry(
            id = "soc-error",
            title = text("SOC Error", "SOC ભૂલ", "SOC त्रुटि"),
            aliases = listOf("SOC", "state of charge", "charge percentage wrong", "state-of-charge"),
            meaning = text(
                "The displayed State of Charge may be missing, implausible, or inconsistent with the battery's reported condition.",
                "દર્શાવેલ State of Charge ગાયબ, અવિશ્વસનીય અથવા બેટરીની સ્થિતિ સાથે અસંગત હોઈ શકે છે.",
                "दिखाया गया State of Charge अनुपलब्ध, अविश्वसनीय या बैटरी की स्थिति से असंगत हो सकता है।"
            ),
            causes = listOf(
                text("Cell imbalance, sensor/estimation error, a recent BMS reset, or ageing.", "સેલ અસંતુલન, સેન્સર/અંદાજની ભૂલ, તાજેતરનું BMS રીસેટ અથવા જૂની બેટરી.", "सेल असंतुलन, सेंसर/अनुमान त्रुटि, हाल का BMS रीसेट या पुरानी बैटरी।"),
                text("A display or communication problem between the BMS and vehicle.", "BMS અને વાહન વચ્ચે ડિસ્પ્લે અથવા સંચાર સમસ્યા.", "BMS और वाहन के बीच डिस्प्ले या संचार समस्या।")
            ),
            checks = listOf(
                text("Compare the dashboard reading with the approved app and note sudden jumps or unexpected shutdowns.", "ડેશબોર્ડ રીડિંગ માન્ય એપ સાથે સરખાવો અને અચાનક ફેરફાર અથવા અનપેક્ષિત બંધ થવું નોંધો.", "डैशबोर्ड रीडिंग को स्वीकृत ऐप से मिलाएँ और अचानक बदलाव या अनपेक्षित बंद होना लिखें।"),
                text("Record recent charging/use conditions and any related voltage or BMS warnings.", "તાજેતરની ચાર્જિંગ/ઉપયોગની સ્થિતિ અને સંબંધિત વોલ્ટેજ/BMS ચેતવણીઓ નોંધો.", "हाल की चार्जिंग/उपयोग स्थिति और संबंधित वोल्टेज/BMS चेतावनियाँ लिखें।"),
                text("Follow only the manufacturer’s SOC calibration instructions; ask a technician if readings remain inconsistent.", "માત્ર ઉત્પાદકની SOC કેલિબ્રેશન સૂચનાઓ અનુસરો; રીડિંગ અસંગત રહે તો ટેક્નિશિયનનો સંપર્ક કરો.", "केवल निर्माता के SOC कैलिब्रेशन निर्देश मानें; रीडिंग असंगत रहे तो तकनीशियन से संपर्क करें।")
            ),
            troubleshooting = listOf(
                text("Compare displayed SOC with the approved app and recent energy use; sudden jumps can indicate estimation, sensing, or communication issues.", "દર્શાવેલ SOC ને માન્ય એપ અને તાજેતરના ઊર્જા વપરાશ સાથે સરખાવો; અચાનક ફેરફાર અંદાજ, સેન્સિંગ અથવા સંચારની સમસ્યા હોઈ શકે.", "दिखाए गए SOC को स्वीकृत ऐप और हाल की ऊर्जा खपत से मिलाएँ; अचानक बदलाव अनुमान, सेंसिंग या संचार समस्या हो सकता है।")
            ),
            correctiveActions = listOf(
                text("Use only manufacturer-documented calibration steps. If readings remain inconsistent, have the BMS, sensors, and vehicle communication checked by a technician.", "માત્ર ઉત્પાદકના દસ્તાવેજિત કેલિબ્રેશન પગલાં વાપરો. રીડિંગ અસંગત રહે તો ટેક્નિશિયન પાસે BMS, સેન્સર અને વાહન સંચાર તપાસાવો.", "केवल निर्माता के दस्तावेज़ित कैलिब्रेशन चरण अपनाएँ। रीडिंग असंगत रहे तो तकनीशियन से BMS, सेंसर और वाहन संचार जँचवाएँ।")
            )
        ),
        BatteryErrorEntry(
            id = "capacity-low",
            title = text("Capacity Failure", "બેટરી ક્ષમતા નિષ્ફળતા", "बैटरी क्षमता विफलता"),
            aliases = listOf("capacity low", "low capacity", "reduced range", "battery range low", "capacity loss", "capacity failure", "battery capacity failure"),
            meaning = text(
                "The battery reports less usable energy or range than expected. This message alone does not determine battery health or remaining life.",
                "બેટરી અપેક્ષા કરતાં ઓછી ઉપયોગી ઊર્જા અથવા રેન્જ દર્શાવે છે. આ સંદેશથી બેટરીની તંદુરસ્તી અથવા બાકી આયુષ્ય નક્કી થતું નથી.",
                "बैटरी अपेक्षा से कम उपयोगी ऊर्जा या रेंज बता रही है। केवल इस संदेश से बैटरी की सेहत या शेष आयु तय नहीं होती।"
            ),
            causes = listOf(
                text("Normal ageing, temperature, driving/load conditions, or a recent change in usage.", "સામાન્ય જૂની થવાની પ્રક્રિયા, તાપમાન, ડ્રાઇવિંગ/લોડની સ્થિતિ અથવા ઉપયોગમાં ફેરફાર.", "सामान्य पुरानापन, तापमान, ड्राइविंग/लोड की स्थिति या उपयोग में बदलाव।"),
                text("Cell imbalance, a sensor/SOC estimate issue, or a battery fault.", "સેલ અસંતુલન, સેન્સર/SOC અંદાજની સમસ્યા અથવા બેટરી ફોલ્ટ.", "सेल असंतुलन, सेंसर/SOC अनुमान समस्या या बैटरी फॉल्ट।")
            ),
            checks = listOf(
                text("Note the displayed range, charge level, ambient conditions, and recent driving/charging pattern.", "દર્શાવેલી રેન્જ, ચાર્જ સ્તર, આસપાસનું તાપમાન અને તાજેતરની ડ્રાઇવિંગ/ચાર્જિંગ રીત નોંધો.", "दिखाई गई रेंज, चार्ज स्तर, आसपास की स्थिति और हाल का ड्राइविंग/चार्जिंग पैटर्न लिखें।"),
                text("Compare performance over time under similar conditions with the vehicle manual's guidance.", "વાહન માર્ગદર્શિકા મુજબ સમાન પરિસ્થિતિમાં સમય સાથે કામગીરી સરખાવો.", "वाहन मैनुअल के अनुसार समान परिस्थितियों में समय के साथ प्रदर्शन की तुलना करें।"),
                text("Ask a qualified technician for a battery health assessment; do not deliberately over-discharge the pack to test it.", "બેટરી આરોગ્ય મૂલ્યાંકન માટે લાયક ટેક્નિશિયનનો સંપર્ક કરો; પરીક્ષણ માટે પેકને જાણીજોઈને વધુ ડિસ્ચાર્જ ન કરો.", "बैटरी स्वास्थ्य जाँच के लिए योग्य तकनीशियन से संपर्क करें; जाँच हेतु पैक को जानबूझकर अधिक डिस्चार्ज न करें।")
            ),
            troubleshooting = listOf(
                text("Check whether reduced range follows temperature, route, load, or charging changes before concluding that capacity has failed.", "ક્ષમતા નિષ્ફળ છે એવું માનતા પહેલાં રેન્જમાં ઘટાડો તાપમાન, માર્ગ, લોડ અથવા ચાર્જિંગ ફેરફાર સાથે સંબંધિત છે કે નહીં તપાસો.", "क्षमता विफल मानने से पहले देखें कि कम रेंज तापमान, मार्ग, लोड या चार्जिंग बदलाव से जुड़ी है या नहीं।")
            ),
            correctiveActions = listOf(
                text("Request a manufacturer-approved battery health/capacity assessment. Replace or repair components only when confirmed by the prescribed diagnostic procedure.", "ઉત્પાદક માન્ય બેટરી આરોગ્ય/ક્ષમતા તપાસ કરાવો. નિર્ધારિત ડાયગ્નોસ્ટિક પ્રક્રિયા ખાતરી કરે ત્યારે જ ભાગ બદલો અથવા સુધરાવો.", "निर्माता-अनुमोदित बैटरी स्वास्थ्य/क्षमता जाँच करवाएँ। निर्धारित डायग्नोस्टिक प्रक्रिया पुष्टि करे तभी पुर्जे बदलें या मरम्मत करें।")
            )
        ),
        BatteryErrorEntry(
            id = "temperature-ntc",
            title = text("Temperature / NTC Fault", "તાપમાન / NTC ફોલ્ટ", "तापमान / NTC फॉल्ट"),
            aliases = listOf("temperature", "NTC", "thermistor", "temperature sensor", "overheating", "temperature fault"),
            meaning = text(
                "A battery temperature reading may be outside its specified range, or a temperature sensor (often called NTC) may be reporting a fault.",
                "બેટરીનું તાપમાન નિર્દિષ્ટ મર્યાદાથી બહાર હોઈ શકે છે અથવા તાપમાન સેન્સર (ઘણીવાર NTC) ફોલ્ટ દર્શાવતું હોઈ શકે છે.",
                "बैटरी का तापमान तय सीमा से बाहर हो सकता है, या तापमान सेंसर (अक्सर NTC) फॉल्ट बता सकता है।"
            ),
            causes = listOf(
                text("Actual heating/cooling conditions, restricted cooling, or a sensor/wiring fault.", "વાસ્તવિક ગરમી/ઠંડકની સ્થિતિ, અવરોધિત કૂલિંગ અથવા સેન્સર/વાયરિંગ ફોલ્ટ.", "वास्तविक गर्मी/ठंड की स्थिति, अवरुद्ध कूलिंग या सेंसर/वायरिंग फॉल्ट।"),
                text("A sensor reading or BMS communication problem.", "સેન્સર રીડિંગ અથવા BMS સંચારની સમસ્યા.", "सेंसर रीडिंग या BMS संचार समस्या।")
            ),
            checks = listOf(
                text("Record the exact warning and temperature shown; compare only with the battery specifications.", "ચોક્કસ ચેતવણી અને દર્શાવેલું તાપમાન નોંધો; માત્ર બેટરી સ્પેસિફિકેશન સાથે સરખાવો.", "सटीक चेतावनी और दिखा तापमान लिखें; केवल बैटरी विनिर्देशों से तुलना करें।"),
                text("Check user-accessible cooling alerts and follow the vehicle manual; do not open covers or touch cables.", "વપરાશકર્તાને દેખાતી કૂલિંગ ચેતવણીઓ તપાસો અને વાહન માર્ગદર્શિકા અનુસરો; કવર ખોલો કે કેબલ સ્પર્શો નહીં.", "दिखने वाली कूलिंग चेतावनियाँ देखें और वाहन मैनुअल मानें; कवर न खोलें, केबल न छुएँ।"),
                text("Have a technician verify the sensor and thermal system using the correct service procedure.", "યોગ્ય સર્વિસ પ્રક્રિયા વડે ટેક્નિશિયન પાસે સેન્સર અને થર્મલ સિસ્ટમ તપાસાવો.", "सही सर्विस प्रक्रिया से तकनीशियन द्वारा सेंसर और थर्मल सिस्टम जँचवाएँ।")
            ),
            troubleshooting = listOf(
                text("Compare the displayed reading with other approved vehicle information and note whether the temperature warning persists after following the manual.", "દર્શાવેલ રીડિંગને વાહનની અન્ય માન્ય માહિતી સાથે સરખાવો અને માર્ગદર્શિકા અનુસર્યા પછી ચેતવણી ચાલુ રહે છે કે નહીં નોંધો.", "दिखाई गई रीडिंग की वाहन की अन्य स्वीकृत जानकारी से तुलना करें और मैनुअल मानने के बाद चेतावनी बनी रहती है या नहीं देखें।")
            ),
            correctiveActions = listOf(
                text("Follow the vehicle's thermal warning instructions and arrange technician diagnosis of the sensor, wiring, or cooling system; do not bypass the warning.", "વાહનની થર્મલ ચેતવણીની સૂચનાઓ અનુસરો અને સેન્સર, વાયરિંગ અથવા કૂલિંગ સિસ્ટમનું નિદાન કરાવો; ચેતવણી બાયપાસ ન કરો.", "वाहन की तापमान चेतावनी के निर्देश मानें और सेंसर, वायरिंग या कूलिंग सिस्टम की जाँच करवाएँ; चेतावनी बायपास न करें।")
            )
        ),
        BatteryErrorEntry(
            id = "eol-testing",
            title = text("EOL Testing", "EOL અંતિમ ઉત્પાદન પરીક્ષણ", "EOL अंतिम उत्पादन परीक्षण"),
            aliases = listOf(
                "EOL",
                "EOL test",
                "EOL testing",
                "end of line",
                "end-of-line",
                "end of line test",
                "end of line testing",
                "production test",
                "battery end of line"
            ),
            meaning = text(
                "End-of-line (EOL) testing is the final manufacturer-defined production check of a battery or battery system before it leaves the production line. It is not a universal test; the required sequence and pass limits depend on the exact product and approved test specification.",
                "End-of-line (EOL) પરીક્ષણ ઉત્પાદન લાઇનમાંથી બેટરી અથવા બેટરી સિસ્ટમ બહાર જાય તે પહેલાંનું ઉત્પાદક દ્વારા નિર્ધારિત અંતિમ ઉત્પાદન પરીક્ષણ છે. આ કોઈ એક સર્વમાન્ય પરીક્ષણ નથી; પગલાં અને પાસ મર્યાદા ચોક્કસ ઉત્પાદન અને માન્ય પરીક્ષણ સ્પેસિફિકેશન પર આધારિત છે.",
                "End-of-line (EOL) परीक्षण उत्पादन लाइन से बैटरी या बैटरी सिस्टम निकलने से पहले निर्माता द्वारा तय अंतिम उत्पादन जाँच है। यह कोई सार्वभौमिक परीक्षण नहीं है; चरण और पास सीमाएँ उत्पाद तथा स्वीकृत परीक्षण विनिर्देश पर निर्भर करती हैं।"
            ),
            causes = listOf(
                text("A failed or incomplete production check, a test-station/fixture issue, an out-of-spec measurement, or an incomplete test record.", "ઉત્પાદન પરીક્ષણ નિષ્ફળ અથવા અધૂરું હોવું, ટેસ્ટ સ્ટેશન/ફિક્સચરની સમસ્યા, નિર્દિષ્ટ મર્યાદા બહારનું માપ અથવા અધૂરો ટેસ્ટ રેકોર્ડ.", "उत्पादन जाँच विफल या अधूरी होना, टेस्ट स्टेशन/फिक्सचर समस्या, विनिर्देश से बाहर माप या अधूरा परीक्षण रिकॉर्ड।"),
                text("The term may be used differently by different manufacturers; confirm whether the reported EOL item is a test failure, process status, or a battery end-of-life alert.", "અલગ ઉત્પાદકો આ શબ્દનો અલગ અર્થ વાપરી શકે છે; EOL ટેસ્ટ નિષ્ફળતા, પ્રક્રિયા સ્થિતિ કે બેટરીના અંતિમ આયુષ્યની ચેતવણી છે તે ખાતરી કરો.", "अलग निर्माता इस शब्द का अलग अर्थ ले सकते हैं; पुष्टि करें कि EOL टेस्ट विफलता, प्रक्रिया स्थिति या बैटरी के जीवन-अंत की चेतावनी है।")
            ),
            checks = listOf(
                text("Record the complete test name/code, battery model and serial/lot ID, station ID, timestamp, and failed test step.", "સંપૂર્ણ પરીક્ષણ નામ/કોડ, બેટરી મોડેલ અને સીરીયલ/લોટ ID, સ્ટેશન ID, સમય અને નિષ્ફળ પરીક્ષણ પગલું નોંધો.", "पूरा टेस्ट नाम/कोड, बैटरी मॉडल और सीरियल/लॉट ID, स्टेशन ID, समय और विफल टेस्ट चरण लिखें।"),
                text("Compare results only with the current approved production test specification and calibration status of the station.", "પરિણામો માત્ર વર્તમાન માન્ય ઉત્પાદન પરીક્ષણ સ્પેસિફિકેશન અને સ્ટેશનની કેલિબ્રેશન સ્થિતિ સાથે સરખાવો.", "परिणामों की तुलना केवल वर्तमान स्वीकृत उत्पादन टेस्ट विनिर्देश और स्टेशन की कैलिब्रेशन स्थिति से करें।"),
                text("Have authorized production/test personnel review the full log and repeat a test only when the documented procedure permits.", "અધિકૃત ઉત્પાદન/પરીક્ષણ કર્મચારીઓ પાસે સંપૂર્ણ લોગ તપાસાવો અને દસ્તાવેજિત પ્રક્રિયા મંજૂરી આપે ત્યારે જ ફરી પરીક્ષણ કરો.", "अधिकृत उत्पादन/टेस्ट कर्मियों से पूरा लॉग जँचवाएँ और दस्तावेज़ित प्रक्रिया अनुमति दे तभी टेस्ट दोहराएँ।")
            ),
            troubleshooting = listOf(
                text("Separate a device failure from a station, fixture, communication, or calibration issue using the approved fault-isolation procedure. Preserve the original failed record; do not bypass an interlock or force a pass.", "માન્ય ખામી-અલગાવ પ્રક્રિયા વડે ઉપકરણની ખામી અને સ્ટેશન, ફિક્સચર, સંચાર અથવા કેલિબ્રેશનની સમસ્યા અલગ ઓળખો. મૂળ નિષ્ફળ રેકોર્ડ સાચવો; ઇન્ટરલોક બાયપાસ કે જબરદસ્તી પાસ ન કરો.", "स्वीकृत फॉल्ट-आइसोलेशन प्रक्रिया से उपकरण की खराबी को स्टेशन, फिक्सचर, संचार या कैलिब्रेशन समस्या से अलग करें। मूल विफल रिकॉर्ड सुरक्षित रखें; इंटरलॉक बायपास या जबरन पास न करें।")
            ),
            correctiveActions = listOf(
                text("Quarantine a failed unit according to the quality process. Correct a confirmed station issue and rerun only the specified authorized test; repair or rework the battery only under the manufacturer's documented process.", "ગુણવત્તા પ્રક્રિયા મુજબ નિષ્ફળ યુનિટ અલગ રાખો. સ્ટેશનની ખાતરી થયેલી સમસ્યા સુધારી નિર્દિષ્ટ અધિકૃત પરીક્ષણ જ ફરી કરો; બેટરીનું રિપેર અથવા રીવર્ક માત્ર ઉત્પાદકની દસ્તાવેજિત પ્રક્રિયા હેઠળ કરો.", "गुणवत्ता प्रक्रिया के अनुसार विफल यूनिट अलग रखें। स्टेशन की पुष्ट समस्या सुधारकर केवल निर्धारित अधिकृत टेस्ट दोहराएँ; बैटरी की मरम्मत/रीवर्क केवल निर्माता की दस्तावेज़ित प्रक्रिया में करें।")
            )
        )
    )

    val entries = (existingEntries + BatteryPracticalCatalog.additionalEntries).map { entry ->
        if (entry.practicalSections.isNotEmpty()) {
            entry
        } else {
            entry.copy(
                practicalSections = BatteryPracticalCatalog.sectionsByTopic.getValue(entry.id)
            )
        }
    }

    fun search(query: String): List<BatteryErrorEntry> {
        val normalizedQuery = normalize(query)
        if (normalizedQuery.isEmpty()) return emptyList()
        return entries.filter { normalize(it.searchText()).contains(normalizedQuery) }
    }

    fun ui(language: SearchLanguage): SearchUiCopy = when (language) {
        SearchLanguage.ENGLISH -> SearchUiCopy(
            title = "EV BATTERY EXPERT",
            subtitle = "Practical Battery Knowledge",
            languageLabel = "Language",
            searchHint = "Enter a battery topic, error code or keyword",
            searchButton = "SEARCH TOPICS",
            initialMessage = "Search by topic, code, or keyword in English, ગુજરાતી, or हिन्दी.",
            emptyMessage = "Enter a battery topic, error code or keyword.",
            noMatchMessage = "No matching battery topic was found.",
            noMatchHint = "Try a chemistry, machine name, fault, or shorter keyword.",
            viewDetails = "Tap a topic for detailed practical guidance.",
            closeButton = "Close",
            resultCount = { count -> "$count matching topic(s)" },
            meaningHeading = "Meaning",
            causesHeading = "Possible causes",
            checkingProcedureHeading = "Checking procedure",
            troubleshootingHeading = "Troubleshooting",
            correctiveActionsHeading = "Corrective actions",
            workingPrincipleHeading = "Working principle",
            toolsHeading = "Tools and machine requirements",
            sampleReadingsHeading = "Illustrative sample readings",
            interpretationHeading = "Reading and graph interpretation",
            validationHeading = "Re-test and validation",
            safetyHeading = "Safety precautions",
            stopHeading = "Stop testing and contact a qualified technician",
            safetyGuidance = "Do not open the battery pack, touch high-voltage parts, bypass BMS/IMD protections, or probe energized circuits. Use the vehicle manual and have electrical measurements done by a qualified EV technician. Check the cell datasheet and battery specifications for all voltage and temperature limits.",
            stopGuidance = "Stop using and charging the vehicle if a serious warning persists or returns, or if the battery is damaged, swollen, unusually hot, leaking, smells unusual, hisses, sparks, or smokes. Move away and contact emergency services if there is smoke or fire. Do not handle the battery."
        )
        SearchLanguage.GUJARATI -> SearchUiCopy(
            title = "EV બેટરી નિષ્ણાત",
            subtitle = "પ્રાયોગિક બેટરી જ્ઞાન",
            languageLabel = "ભાષા",
            searchHint = "બેટરી વિષય, ભૂલ કોડ અથવા કીવર્ડ લખો",
            searchButton = "વિષયો શોધો",
            initialMessage = "English, ગુજરાતી અથવા हिन्दीમાં વિષય, કોડ અથવા કીવર્ડથી શોધો.",
            emptyMessage = "બેટરી વિષય, ભૂલ કોડ અથવા કીવર્ડ લખો.",
            noMatchMessage = "મેળ ખાતો બેટરી વિષય મળ્યો નથી.",
            noMatchHint = "રસાયણ, મશીનનું નામ, ફોલ્ટ અથવા ટૂંકો કીવર્ડ અજમાવો.",
            viewDetails = "પ્રાયોગિક માર્ગદર્શન માટે વિષય પસંદ કરો.",
            closeButton = "બંધ કરો",
            resultCount = { count -> "$count મેળ ખાતા વિષય(ઓ)" },
            meaningHeading = "અર્થ",
            causesHeading = "સંભવિત કારણો",
            checkingProcedureHeading = "તપાસવાની પ્રક્રિયા",
            troubleshootingHeading = "સમસ્યા નિવારણ",
            correctiveActionsHeading = "સુધારાત્મક પગલાં",
            workingPrincipleHeading = "કાર્યસિદ્ધાંત",
            toolsHeading = "સાધનો અને મશીનની જરૂરિયાત",
            sampleReadingsHeading = "સમજ માટેના નમૂના રીડિંગ",
            interpretationHeading = "રીડિંગ અને ગ્રાફનો અર્થ",
            validationHeading = "ફરી પરીક્ષણ અને માન્યતા",
            safetyHeading = "સુરક્ષા સાવચેતીઓ",
            stopHeading = "પરીક્ષણ બંધ કરો અને લાયક ટેક્નિશિયનનો સંપર્ક કરો",
            safetyGuidance = "બેટરી પેક ખોલશો નહીં, હાઈ-વોલ્ટેજ ભાગોને સ્પર્શશો નહીં, BMS/IMD સુરક્ષા બાયપાસ કરશો નહીં અને ચાલુ સર્કિટ પર પ્રોબ ન લગાવો. વાહન માર્ગદર્શિકા અનુસરો અને વિદ્યુત માપ લાયક EV ટેક્નિશિયન પાસે કરાવો. વોલ્ટેજ અને તાપમાનની તમામ મર્યાદા માટે સેલ ડેટાશીટ અને બેટરી સ્પેસિફિકેશન જુઓ.",
            stopGuidance = "ગંભીર ચેતવણી ચાલુ રહે અથવા પાછી આવે, અથવા બેટરી નુકસાન પામેલી, ફૂલેલી, અસામાન્ય રીતે ગરમ, લીક થતી, વિચિત્ર ગંધવાળી, અવાજ કરતી, સ્પાર્ક કરતી કે ધુમાડો કરતી હોય તો વાહનનો ઉપયોગ અને ચાર્જિંગ બંધ કરો. ધુમાડો કે આગ હોય તો દૂર જાઓ અને ઇમરજન્સી સેવાઓનો સંપર્ક કરો. બેટરીને સ્પર્શશો નહીં."
        )
        SearchLanguage.HINDI -> SearchUiCopy(
            title = "EV बैटरी विशेषज्ञ",
            subtitle = "व्यावहारिक बैटरी ज्ञान",
            languageLabel = "भाषा",
            searchHint = "बैटरी विषय, त्रुटि कोड या कीवर्ड दर्ज करें",
            searchButton = "विषय खोजें",
            initialMessage = "English, ગુજરાતી या हिन्दी में विषय, कोड या कीवर्ड खोजें।",
            emptyMessage = "बैटरी विषय, त्रुटि कोड या कीवर्ड दर्ज करें।",
            noMatchMessage = "बैटरी से मेल खाता विषय नहीं मिला।",
            noMatchHint = "रसायन, मशीन का नाम, फॉल्ट या छोटा कीवर्ड आज़माएँ।",
            viewDetails = "व्यावहारिक जानकारी के लिए विषय चुनें।",
            closeButton = "बंद करें",
            resultCount = { count -> "$count मिलते-जुलते विषय" },
            meaningHeading = "अर्थ",
            causesHeading = "संभावित कारण",
            checkingProcedureHeading = "जाँच प्रक्रिया",
            troubleshootingHeading = "समस्या निवारण",
            correctiveActionsHeading = "सुधारात्मक कार्रवाइयाँ",
            workingPrincipleHeading = "कार्य सिद्धांत",
            toolsHeading = "उपकरण और मशीन की आवश्यकता",
            sampleReadingsHeading = "समझने के लिए उदाहरण रीडिंग",
            interpretationHeading = "रीडिंग और ग्राफ की व्याख्या",
            validationHeading = "पुनः परीक्षण और सत्यापन",
            safetyHeading = "सुरक्षा सावधानियाँ",
            stopHeading = "जाँच रोकें और योग्य तकनीशियन से संपर्क करें",
            safetyGuidance = "बैटरी पैक न खोलें, हाई-वोल्टेज हिस्सों को न छुएँ, BMS/IMD सुरक्षा को बायपास न करें और चालू सर्किट पर प्रोब न लगाएँ। वाहन मैनुअल मानें और विद्युत माप योग्य EV तकनीशियन से करवाएँ। वोल्टेज और तापमान की सभी सीमाओं के लिए सेल डेटाशीट और बैटरी विनिर्देश देखें।",
            stopGuidance = "गंभीर चेतावनी बनी रहे या लौटे, या बैटरी क्षतिग्रस्त, फूली हुई, असामान्य रूप से गर्म, रिसती, अजीब गंध वाली, आवाज़ करती, चिंगारी या धुआँ देती हो तो वाहन का उपयोग और चार्जिंग रोकें। धुआँ या आग हो तो दूर जाएँ और आपातकालीन सेवाओं से संपर्क करें। बैटरी को न छुएँ।"
        )
    }

    private fun normalize(value: String): String =
        value.lowercase(Locale.ROOT)
            .replace(Regex("[^\\p{L}\\p{N}]+"), " ")
            .trim()
            .replace(Regex("\\s+"), " ")
}
