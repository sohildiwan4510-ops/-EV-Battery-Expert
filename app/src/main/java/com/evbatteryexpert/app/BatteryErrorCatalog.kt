package com.evbatteryexpert.app

import java.util.Locale

enum class SearchLanguage(val displayName: String) {
    ENGLISH("English"),
    GUJARATI("ગુજરાતી"),
    HINDI("हिन्दी")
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

data class BatteryErrorEntry(
    val id: String,
    val title: LocalizedText,
    val aliases: List<String>,
    val meaning: LocalizedText,
    val causes: List<LocalizedText>,
    val checks: List<LocalizedText>
) {
    fun searchText(): String = (
        aliases + title.allLanguages() + meaning.allLanguages() +
            causes.flatMap { it.allLanguages() } + checks.flatMap { it.allLanguages() }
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
    val resultCount: (Int) -> String,
    val meaningHeading: String,
    val causesHeading: String,
    val checksHeading: String,
    val safetyHeading: String,
    val stopHeading: String,
    val safetyGuidance: String,
    val stopGuidance: String
)

object BatteryErrorCatalog {
    private fun text(english: String, gujarati: String, hindi: String) =
        LocalizedText(english, gujarati, hindi)

    val entries = listOf(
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
            )
        ),
        BatteryErrorEntry(
            id = "delta-v",
            title = text("Delta V", "ડેલ્ટા V", "डेल्टा V"),
            aliases = listOf("DV", "delta voltage", "voltage difference", "cell imbalance"),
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
            )
        ),
        BatteryErrorEntry(
            id = "delta-t",
            title = text("Delta T", "ડેલ્ટા T", "डेल्टा T"),
            aliases = listOf("DT", "delta temperature", "temperature difference", "thermal spread"),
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
            )
        ),
        BatteryErrorEntry(
            id = "bms-error",
            title = text("BMS Error", "BMS ભૂલ", "BMS त्रुटि"),
            aliases = listOf("BMS", "battery management system", "battery controller", "bms fault"),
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
            )
        ),
        BatteryErrorEntry(
            id = "imd-insulation",
            title = text("IMD / Insulation Fault", "IMD / ઇન્સ્યુલેશન ફોલ્ટ", "IMD / इंसुलेशन फॉल्ट"),
            aliases = listOf("IMD", "insulation fault", "isolation fault", "ground fault", "leakage"),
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
            )
        ),
        BatteryErrorEntry(
            id = "capacity-low",
            title = text("Capacity Low", "ક્ષમતા ઓછી", "क्षमता कम"),
            aliases = listOf("low capacity", "reduced range", "battery range low", "capacity loss"),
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
            )
        )
    )

    fun search(query: String): List<BatteryErrorEntry> {
        val normalizedQuery = normalize(query)
        if (normalizedQuery.isEmpty()) return emptyList()
        return entries.filter { normalize(it.searchText()).contains(normalizedQuery) }
    }

    fun ui(language: SearchLanguage): SearchUiCopy = when (language) {
        SearchLanguage.ENGLISH -> SearchUiCopy(
            title = "EV BATTERY EXPERT",
            subtitle = "Battery Error Search",
            languageLabel = "Language",
            searchHint = "Enter an error code or keyword",
            searchButton = "SEARCH ERROR",
            initialMessage = "Search by code or keyword in English, ગુજરાતી, or हिन्दी.",
            emptyMessage = "Enter a battery error code or keyword.",
            noMatchMessage = "No matching battery error was found.",
            noMatchHint = "Codes can vary by manufacturer. Check your battery/vehicle manual or contact a qualified technician.",
            resultCount = { count -> "$count matching topic(s)" },
            meaningHeading = "Meaning",
            causesHeading = "Possible causes",
            checksHeading = "What to check",
            safetyHeading = "Safe troubleshooting",
            stopHeading = "Stop testing and contact a qualified technician",
            safetyGuidance = "Do not open the battery pack, touch high-voltage parts, bypass BMS/IMD protections, or probe energized circuits. Use the vehicle manual and have electrical measurements done by a qualified EV technician. Check the cell datasheet and battery specifications for all voltage and temperature limits.",
            stopGuidance = "Stop using and charging the vehicle if a serious warning persists or returns, or if the battery is damaged, swollen, unusually hot, leaking, smells unusual, hisses, sparks, or smokes. Move away and contact emergency services if there is smoke or fire. Do not handle the battery."
        )
        SearchLanguage.GUJARATI -> SearchUiCopy(
            title = "EV બેટરી નિષ્ણાત",
            subtitle = "બેટરી ભૂલ શોધ",
            languageLabel = "ભાષા",
            searchHint = "ભૂલ કોડ અથવા કીવર્ડ લખો",
            searchButton = "ભૂલ શોધો",
            initialMessage = "English, ગુજરાતી અથવા हिन्दीમાં કોડ અથવા કીવર્ડથી શોધો.",
            emptyMessage = "બેટરી ભૂલ કોડ અથવા કીવર્ડ લખો.",
            noMatchMessage = "મેળ ખાતી બેટરી ભૂલ મળી નથી.",
            noMatchHint = "કોડ ઉત્પાદક મુજબ બદલાઈ શકે છે. બેટરી/વાહન માર્ગદર્શિકા જુઓ અથવા લાયક ટેક્નિશિયનનો સંપર્ક કરો.",
            resultCount = { count -> "$count મેળ ખાતા વિષય(ઓ)" },
            meaningHeading = "અર્થ",
            causesHeading = "સંભવિત કારણો",
            checksHeading = "શું તપાસવું",
            safetyHeading = "સુરક્ષિત મુશ્કેલી નિવારણ",
            stopHeading = "પરીક્ષણ બંધ કરો અને લાયક ટેક્નિશિયનનો સંપર્ક કરો",
            safetyGuidance = "બેટરી પેક ખોલશો નહીં, હાઈ-વોલ્ટેજ ભાગોને સ્પર્શશો નહીં, BMS/IMD સુરક્ષા બાયપાસ કરશો નહીં અને ચાલુ સર્કિટ પર પ્રોબ ન લગાવો. વાહન માર્ગદર્શિકા અનુસરો અને વિદ્યુત માપ લાયક EV ટેક્નિશિયન પાસે કરાવો. વોલ્ટેજ અને તાપમાનની તમામ મર્યાદા માટે સેલ ડેટાશીટ અને બેટરી સ્પેસિફિકેશન જુઓ.",
            stopGuidance = "ગંભીર ચેતવણી ચાલુ રહે અથવા પાછી આવે, અથવા બેટરી નુકસાન પામેલી, ફૂલેલી, અસામાન્ય રીતે ગરમ, લીક થતી, વિચિત્ર ગંધવાળી, અવાજ કરતી, સ્પાર્ક કરતી કે ધુમાડો કરતી હોય તો વાહનનો ઉપયોગ અને ચાર્જિંગ બંધ કરો. ધુમાડો કે આગ હોય તો દૂર જાઓ અને ઇમરજન્સી સેવાઓનો સંપર્ક કરો. બેટરીને સ્પર્શશો નહીં."
        )
        SearchLanguage.HINDI -> SearchUiCopy(
            title = "EV बैटरी विशेषज्ञ",
            subtitle = "बैटरी त्रुटि खोज",
            languageLabel = "भाषा",
            searchHint = "त्रुटि कोड या कीवर्ड दर्ज करें",
            searchButton = "त्रुटि खोजें",
            initialMessage = "English, ગુજરાતી या हिन्दी में कोड या कीवर्ड खोजें।",
            emptyMessage = "बैटरी त्रुटि कोड या कीवर्ड दर्ज करें।",
            noMatchMessage = "बैटरी त्रुटि से मेल नहीं मिला।",
            noMatchHint = "कोड निर्माता के अनुसार अलग हो सकते हैं। बैटरी/वाहन मैनुअल देखें या योग्य तकनीशियन से संपर्क करें।",
            resultCount = { count -> "$count मिलते-जुलते विषय" },
            meaningHeading = "अर्थ",
            causesHeading = "संभावित कारण",
            checksHeading = "क्या जाँचें",
            safetyHeading = "सुरक्षित समस्या निवारण",
            stopHeading = "जाँच रोकें और योग्य तकनीशियन से संपर्क करें",
            safetyGuidance = "बैटरी पैक न खोलें, हाई-वोल्टेज हिस्सों को न छुएँ, BMS/IMD सुरक्षा को बायपास न करें और चालू सर्किट पर प्रोब न लगाएँ। वाहन मैनुअल मानें और विद्युत माप योग्य EV तकनीशियन से करवाएँ। वोल्टेज और तापमान की सभी सीमाओं के लिए सेल डेटाशीट और बैटरी विनिर्देश देखें।",
            stopGuidance = "गंभीर चेतावनी बनी रहे या लौटे, या बैटरी क्षतिग्रस्त, फूली हुई, असामान्य रूप से गर्म, रिसती, अजीब गंध वाली, आवाज़ करती, चिंगारी या धुआँ देती हो तो वाहन का उपयोग और चार्जिंग रोकें। धुआँ या आग हो तो दूर जाएँ और आपातकालीन सेवाओं से संपर्क करें। बैटरी को न छुएँ।"
        )
    }

    private fun normalize(value: String): String =
        value.trim().lowercase(Locale.ROOT).replace(Regex("\\s+"), " ")
}
