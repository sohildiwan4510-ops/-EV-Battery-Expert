package com.evbatteryexpert.app

/**
 * Basic battery pack calculation engine.
 * This performs calculations only, not safety or component selection.
 */
data class PackCalculationInput(
    val cellNominalVoltageV: Double,
    val cellCapacityAh: Double,
    val seriesCount: Int,
    val parallelCount: Int,
    val cellContinuousDischargeRateC: Double
)

data class PackCalculationResult(
    val packNominalVoltageV: Double,
    val packCapacityAh: Double,
    val nominalEnergyWh: Double,
    val nominalEnergyKWh: Double,
    val estimatedContinuousCurrentA: Double,
    val estimatedContinuousPowerW: Double,
    val estimatedContinuousPowerKW: Double
)

object PackCalculator {
    fun calculate(input: PackCalculationInput): PackCalculationResult {
        require(input.cellNominalVoltageV.isFinite() && input.cellNominalVoltageV > 0.0)
        require(input.cellCapacityAh.isFinite() && input.cellCapacityAh > 0.0)
        require(input.seriesCount > 0)
        require(input.parallelCount > 0)
        require(
            input.cellContinuousDischargeRateC.isFinite() &&
                input.cellContinuousDischargeRateC > 0.0
        )

        val packVoltage = input.cellNominalVoltageV * input.seriesCount
        val packCapacity = input.cellCapacityAh * input.parallelCount
        val energyWh = packVoltage * packCapacity
        val continuousCurrent =
            input.cellCapacityAh * input.parallelCount *
                input.cellContinuousDischargeRateC
        val continuousPowerW = packVoltage * continuousCurrent

        return PackCalculationResult(
            packNominalVoltageV = packVoltage,
            packCapacityAh = packCapacity,
            nominalEnergyWh = energyWh,
            nominalEnergyKWh = energyWh / 1000.0,
            estimatedContinuousCurrentA = continuousCurrent,
            estimatedContinuousPowerW = continuousPowerW,
            estimatedContinuousPowerKW = continuousPowerW / 1000.0
        )
    }
}
