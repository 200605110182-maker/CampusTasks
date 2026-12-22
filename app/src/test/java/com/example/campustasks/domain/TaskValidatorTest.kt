package com.example.campustasks.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskValidatorTest {

    @Test
    fun validateTitle_validBoundaryMin3Chars_returnsNull() {
        assertNull(TaskValidator.validateTitle("Fix"))
    }

    @Test
    fun validateTitle_validBoundaryMax80Chars_returnsNull() {
        val exact80 = "a".repeat(80)
        assertNull(TaskValidator.validateTitle(exact80))
    }

    @Test
    fun validateTitle_tooShort_returnsError() {
        assertNotNull(TaskValidator.validateTitle("ab"))
    }

    @Test
    fun validateTitle_tooLong_returnsError() {
        val exact81 = "a".repeat(81)
        assertNotNull(TaskValidator.validateTitle(exact81))
    }

    @Test
    fun validateEstimatedMinutes_validBoundaries_returnsNull() {
        assertNull(TaskValidator.validateEstimatedMinutes(5))
        assertNull(TaskValidator.validateEstimatedMinutes(480))
    }

    @Test
    fun validateEstimatedMinutes_outOfRange_returnsError() {
        assertNotNull(TaskValidator.validateEstimatedMinutes(4))
        assertNotNull(TaskValidator.validateEstimatedMinutes(481))
    }

    @Test
    fun validateTags_containsBlank_returnsError() {
        val error = TaskValidator.validateTags(setOf("kotlin", "   "))
        assertNotNull(error)
        assertTrue(error?.contains("blank") == true)
    }

    @Test
    fun normalizeDescription_blankBecomesNull() {
        assertNull(TaskValidator.normalizeDescription("   "))
        assertEquals("Read chapter 2", TaskValidator.normalizeDescription("  Read chapter 2  "))
    }
}
