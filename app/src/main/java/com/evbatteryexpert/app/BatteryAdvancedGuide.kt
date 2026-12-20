
package com.evbatteryexpert.app

data class AdvancedBatteryLesson(
    val id: String,
    val title: String,
    val level: String,
    val explanation: String,
    val practicalChecks: List<String>,
    val formulas: List<String>,
    val safety: String
)

object BatteryAdvancedGuide {

    val lessons = listOf(

        AdvancedBatteryLesson(
            id = "cell_basics",
            title = "01. Lithium Ion Cell Fundamentals",
            level = "Beginner to Advanced",
            explanation = """
A lithium-ion cell stores and releases electrical energy through
electrochemical reactions.

Main components:
1. Anode: Usually graphite in common lithium-ion cells.
2. Cathode: LFP, NMC and other active materials.
3. Separator: Prevents direct electrical contact between electrodes.
4. Electrolyte: Allows lithium-ion movement.
5. Current collectors: Copper at anode and aluminium at cathode.
6. Cell casing: Cylindrical, prismatic or pouch construction.

During charging, lithium ions move from cathode to anode.
During discharging, lithium ions move from anode to cathode.

Electrons travel through the external electrical circuit.
            """.trimIndent(),
            practicalChecks = listOf(
                "Identify cell manufacturer and exact model.",
                "Check chemistry and nominal voltage.",
                "Read manufacturer datasheet.",
                "Check dimensions, mass and terminal type.",
                "Inspect swelling, leakage and physical damage.",
                "Record cell batch and serial number."
            ),
            formulas = listOf(
                "Energy (Wh) = Voltage (V) x Capacity (Ah)",
                "Capacity (Ah) = Current (A) x Time (hours)"
            ),
            safety = "Never use damaged, swollen or leaking cells. Follow the manufacturer's handling and storage instructions."
        ),

        AdvancedBatteryLesson(
            id = "chemistry",
            title = "02. LFP, NMC and Cell Chemistry",
            level = "Beginner to Advanced",
            explanation = """
LFP:
Lithium Iron Phosphate chemistry.
Known for thermal stability and long cycle life.
Its nominal cell voltage is commonly around 3.2 V.

NMC:
Lithium Nickel Manganese Cobalt Oxide chemistry.
Common nominal cell voltage is around 3.6 to 3.7 V,
depending on the specific cell.

Other lithium-ion chemistries include:
LCO: Lithium Cobalt Oxide.
LMO: Lithium Manganese Oxide.
NCA: Nickel Cobalt Aluminium.

Important:
Nominal voltage is not the charging voltage.
Maximum charging voltage and minimum discharge voltage
must always come from the exact cell datasheet.
            """.trimIndent(),
            practicalChecks = listOf(
                "Confirm exact cell chemistry.",
                "Check nominal voltage.",
                "Check maximum charging voltage.",
                "Check minimum discharge voltage.",
                "Check recommended charging current.",
                "Check operating temperature limits.",
                "Compare cell specifications before pack design."
            ),
            formulas = listOf(
                "Series voltage = Sum of individual cell voltages",
                "Parallel capacity = Sum of parallel cell capacities"
            ),
            safety = "Never apply LFP voltage limits to NMC cells or NMC voltage limits to LFP cells."
        ),

        AdvancedBatteryLesson(
            id = "cell_testing",
            title = "03. Cell OCV, IR and Capacity Testing",
            level = "Intermediate",
            explanation = """
OCV:
Open Circuit Voltage is measured when the cell is not
under an applied charging or discharging load.

IR:
Internal Resistance indicates the cell's opposition
to current flow.

Capacity:
Capacity represents how much electrical charge a cell
can deliver under specified test conditions.

Cell matching:
Cells are compared using chemistry, capacity, voltage,
internal resistance, temperature and manufacturing batch.

A voltage difference alone does not prove that a cell is bad.
            """.trimIndent(),
            practicalChecks = listOf(
                "Verify cell identification and datasheet.",
                "Inspect the cell before testing.",
                "Use an approved calibrated tester.",
                "Record OCV and temperature.",
                "Measure IR using the specified test method.",
                "Perform capacity testing using approved parameters.",
                "Compare results with the manufacturer's acceptance limits.",
                "Record Pass, Fail or Hold status."
            ),
            formulas = listOf(
                "IR (mOhm) = Voltage drop (mV) / Current change (A)",
                "Capacity (Ah) = Integral of discharge current over time"
            ),
            safety = "Use approved cell testing equipment and procedures. Never short cell terminals."
        ),

        AdvancedBatteryLesson(
            id = "series_parallel",
            title = "04. Series Parallel and Pack Calculation",
            level = "Intermediate to Advanced",
            explanation = """
Series connection:
Positive terminal of one cell connects to negative
terminal of the next cell.

Series increases voltage.

Parallel connection:
Cells or approved parallel groups are connected
positive to positive and negative to negative.

Parallel increases capacity and current capability,
subject to cell and interconnection limits.

S means Series.
P means Parallel.

Example:
16S LFP pack:
16 cells in series.
Nominal voltage = 16 x 3.2 = 51.2 V.

If each cell is 100 Ah:
16S1P = 51.2 V, 100 Ah.
16S2P = 51.2 V, 200 Ah.

Energy of 16S1P:
51.2 x 100 = 5120 Wh = 5.12 kWh.
            """.trimIndent(),
            practicalChecks = listOf(
                "Confirm required system voltage.",
                "Confirm required energy and capacity.",
                "Select the correct chemistry.",
                "Calculate series cell count.",
                "Calculate parallel cell count.",
                "Verify current and thermal limits.",
                "Verify BMS compatibility.",
                "Verify fuse, contactor and cable ratings.",
                "Validate the complete design with approved engineering documents."
            ),
            formulas = listOf(
                "Pack nominal voltage = S x Cell nominal voltage",
                "Pack capacity = P x Cell capacity",
                "Pack energy (Wh) = Pack voltage x Pack Ah",
                "Total cells = S x P"
            ),
            safety = "Pack calculations are educational only. High-voltage pack assembly requires qualified personnel, approved drawings and protection systems."
        ),

        AdvancedBatteryLesson(
            id = "bms",
            title = "05. Battery Management System",
            level = "Advanced",
            explanation = """
The BMS monitors and protects a battery pack.

Main functions:
1. Cell voltage monitoring.
2. Pack voltage monitoring.
3. Charge and discharge current monitoring.
4. Temperature monitoring.
5. Cell balancing.
6. Overvoltage protection.
7. Undervoltage protection.
8. Overcurrent and short circuit protection.
9. Communication and fault logging.

SOC means State of Charge.
SOH means State of Health.
NTC is a temperature sensing component.

Delta V:
Difference between highest and lowest cell-group voltage.

Delta T:
Difference between highest and lowest monitored temperature.

Delta B:
Meaning depends on the manufacturer's BMS software.
Check the exact report definition before interpreting it.
            """.trimIndent(),
            practicalChecks = listOf(
                "Check BMS model and firmware.",
                "Check cell voltage readings.",
                "Compare highest and lowest cell voltage.",
                "Check NTC readings.",
                "Inspect temperature sensor connections.",
                "Check current sensor readings.",
                "Check communication and fault history.",
                "Compare results with approved limits."
            ),
            formulas = listOf(
                "Delta V = Maximum cell voltage - Minimum cell voltage",
                "Delta T = Maximum temperature - Minimum temperature",
                "SOC (%) = Estimated remaining capacity / Reference capacity x 100"
            ),
            safety = "Never bypass BMS protections or disable safety alarms to force a battery to operate."
        ),

        AdvancedBatteryLesson(
            id = "neware",
            title = "06. Neware Battery Cycle Testing",
            level = "Advanced",
            explanation = """
A battery cycler performs controlled charge and discharge tests.

Common test modes:
CC = Constant Current.
CV = Constant Voltage.
CC-CV = Constant Current followed by Constant Voltage.
Discharge = Controlled energy removal.

A cycle can include charging, resting and discharging.

Important report values:
Charge capacity (Ah).
Discharge capacity (Ah).
Charge energy (Wh).
Discharge energy (Wh).
Voltage.
Current.
Temperature.
Time.
Cycle number.

Cycle life testing evaluates how battery performance
changes over repeated controlled cycles.
            """.trimIndent(),
            practicalChecks = listOf(
                "Verify tester model and channel identification.",
                "Verify calibration status.",
                "Verify correct channel connections.",
                "Confirm cell or pack voltage range.",
                "Confirm approved charge and discharge procedure.",
                "Check temperature monitoring.",
                "Check channel alarms and test logs.",
                "Compare charge and discharge capacity.",
                "Save raw data and final test report."
            ),
            formulas = listOf(
                "Discharge capacity (Ah) = Integral of discharge current over time",
                "Energy (Wh) = Integral of voltage x current over time",
                "Capacity retention (%) = Current capacity / Initial capacity x 100"
            ),
            safety = "Use only approved Neware procedures and equipment manuals. Never change voltage, current or protection limits by guesswork."
        ),

        AdvancedBatteryLesson(
            id = "eol",
            title = "07. Battery EOL Testing and Fault Finding",
            level = "Advanced",
            explanation = """
EOL means End of Line testing.

It checks whether a manufactured battery meets
the approved production acceptance requirements.

Typical checks:
1. Pack voltage.
2. Cell group voltage.
3. Delta V.
4. Delta T.
5. SOC.
6. Communication.
7. BMS fault status.
8. IMD and insulation monitoring.
9. Air leakage.
10. Visual and electrical inspection.

IMD means Insulation Monitoring Device.

Air leakage testing checks enclosure sealing
using the approved test method and acceptance criteria.
            """.trimIndent(),
            practicalChecks = listOf(
                "Verify battery serial number.",
                "Check test fixture and calibration status.",
                "Review voltage and temperature readings.",
                "Check BMS communication.",
                "Review IMD status.",
                "Check air leakage test report.",
                "Record exact error code.",
                "Compare measured readings with approved limits.",
                "Document root cause and corrective action.",
                "Repeat validation according to approved procedure."
            ),
            formulas = listOf(
                "Delta V = Highest cell-group voltage - Lowest cell-group voltage",
                "Pass/Fail = Measured result compared with approved acceptance criteria"
            ),
            safety = "Never bypass IMD, open an energized high-voltage pack or modify production acceptance limits."
        )
    )

    fun getLesson(id: String): AdvancedBatteryLesson? {
        return lessons.find { it.id == id }
    }

    fun search(query: String): List<AdvancedBatteryLesson> {
        if (query.isBlank()) return lessons

        return lessons.filter { lesson ->
            lesson.title.contains(query, ignoreCase = true) ||
            lesson.explanation.contains(query, ignoreCase = true) ||
            lesson.practicalChecks.any {
                it.contains(query, ignoreCase = true)
            } ||
            lesson.id.contains(query, ignoreCase = true)
        }
    }
}
