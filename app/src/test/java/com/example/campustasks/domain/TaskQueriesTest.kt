package com.example.campustasks.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TaskQueriesTest {

    private val sampleTasks = listOf(
        Task("1", "Submit Struktur Data", "Upload PDF", TaskPriority.HIGH, TaskStatus.DONE, 60, setOf("kuliah")),
        Task("2", "Code Kotlin Domain", null, TaskPriority.HIGH, TaskStatus.IN_PROGRESS, 120, setOf("kotlin", "mobile")),
        Task("3", "Interview Ojol", "Validate problem", TaskPriority.MEDIUM, TaskStatus.TODO, 45, setOf("riset"))
    )

    @Test
    fun openTasks_excludesDoneTasks() {
        val open = sampleTasks.openTasks()
        assertEquals(listOf("2", "3"), open.map { it.id })
    }

    @Test
    fun tasksByPriority_filtersCorrectly() {
        val high = sampleTasks.tasksByPriority(TaskPriority.HIGH)
        assertEquals(listOf("1", "2"), high.map { it.id })
    }

    @Test
    fun searchByKeyword_matchesTitleDescriptionAndTagCaseInsensitive() {
        assertEquals(listOf("2"), sampleTasks.searchByKeyword("KOTLIN").map { it.id })
        assertEquals(listOf("3"), sampleTasks.searchByKeyword("validate").map { it.id })
        assertEquals(emptyList<Task>(), sampleTasks.searchByKeyword("   "))
    }

    @Test
    fun groupByStatus_groupsTasksByEnumKey() {
        val grouped = sampleTasks.groupByStatus()
        assertEquals(1, grouped[TaskStatus.TODO]?.size)
        assertEquals(1, grouped[TaskStatus.IN_PROGRESS]?.size)
        assertEquals(1, grouped[TaskStatus.DONE]?.size)
    }

    @Test
    fun findById_returnsMatchingIdentifiableOrNull() {
        assertEquals("Code Kotlin Domain", sampleTasks.findById("2")?.title)
        assertNull(sampleTasks.findById("999"))
    }
}
