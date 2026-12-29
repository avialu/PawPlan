package com.avialu.pawplan.ui.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNull
import org.junit.Test
import java.util.Calendar

class UiFormattersTest {

    private fun at(year: Int, month: Int, day: Int, hour: Int = 0, minute: Int = 0): Long =
        Calendar.getInstance().apply {
            clear()
            set(year, month - 1, day, hour, minute)
        }.timeInMillis

    @Test
    fun `morning and evening of one day share the same start, the next day does not`() {
        val morning = startOfDay(at(2026, 3, 5, 7, 30))
        val evening = startOfDay(at(2026, 3, 5, 23, 59))

        assertEquals(at(2026, 3, 5), morning)
        assertEquals(morning, evening)
        assertNotEquals(evening, startOfDay(at(2026, 3, 6, 0, 1)))
    }

    @Test
    fun `the next due date can fall in the next year`() {
        assertEquals(at(2027, 2, 15), addMonths(at(2026, 11, 15), 3))
    }

    @Test
    fun `the next due date stays inside a shorter month`() {
        assertEquals(at(2026, 2, 28), addMonths(at(2025, 11, 30), 3))
    }

    @Test
    fun `age comes from the birth year, and is hidden when missing or in the future`() {
        val thisYear = Calendar.getInstance().get(Calendar.YEAR)

        assertEquals("4 years", petAgeText(thisYear - 4))
        assertNull(petAgeText(null))
        assertNull(petAgeText(thisYear + 1))
    }

    @Test
    fun `activity types are shown by their label, and unknown ones as they are`() {
        assertEquals("Vaccination", formatActivityType("VACCINATION"))
        assertEquals("SWIM", formatActivityType("SWIM"))
    }

    @Test
    fun `every pet has an icon`() {
        assertEquals("🐶", petTypeIcon("Dog"))
        assertEquals("🐾", petTypeIcon("parrot"))
    }
}
