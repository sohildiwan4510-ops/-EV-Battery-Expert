package com.evbatteryexpert.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class PackCalculatorTest {

    @Test
    fun calculatesSeriesParallelPackCorrectly() {
        val input = PackCalculationInput(
            cellNominalVoltageV = 3.2,
            cellCapacityAh = 100.0,
            seriesCount = 4,
            parallelCount = 2,
            cellContinuousDischargeRateC = 1.0
        )

        val result = PackCalculator.calculate(input)

        assertEquals(12.8, result.packNominalVoltageV, 0.001)
        assertEquals(200.0, result.packCapacityAh, 0.001)
        assertEquals(2560.0, result.nominalEnergyWh, 0.001)
        assertEquals(2.56, result.nominalEnergyKWh, 0.001)
        assertEquals(200.0, result.estimatedContinuousCurrentA, 0.001)
        assertEquals(2560.0, result.estimatedContinuousPowerW, 0.001)
        assertEquals(2.56, result.estimatedContinuousPowerKW, 0.001)
    }

    @Test
    fun rejectsZeroSeriesCount() {
        val input = PackCalculationInput(
            cellNominalVoltageV = 3.2,
            cellCapacityAh = 100.0,
            seriesCount = 0,
            parallelCount = 2,
            cellContinuousDischargeRateC = 1.0
        )

        assertThrows(IllegalArgumentException::class.java) {
            PackCalculator.calculate(input)
        }
    }

    @Test
    fun rejectsZeroCellCapacity() {
        val input = PackCalculationInput(
            cellNominalVoltageV = 3.2,
            cellCapacityAh = 0.0,
            seriesCount = 4,
            parallelCount = 2,
            cellContinuousDischargeRateC = 1.0
        )

        assertThrows(IllegalArgumentException::class.java) {
            PackCalculator.calculate(input)
        }
    }
}
