package com.example.campustasks.domain

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class TaskFactoryTest {

    @Test
    fun createTask_validInput_normalizesFieldsAndReturnsSuccess() {
        val result = TaskFactory.createTask(
            id = "  T-01 ",
            title = "  Finish   Mobile Lab  ",
            description = "   ",
            priority = TaskPriority.HIGH,
            estimatedMinutes = 90,
            tags = setOf("  Kotlin ", "CAMPUS")
        )

        assertTrue(result is CreateTaskResult.Success)
        val task = (result as CreateTaskResult.Success).task
        assertEquals("T-01", task.id)
        assertEquals("Finish Mobile Lab", task.title)
        assertNull(task.description)
        assertEquals(setOf("kotlin", "campus"), task.tags)
        assertEquals(TaskStatus.TODO, task.status)
    }

    @Test
    fun createTask_invalidInput_collectsAllErrors() {
        val result = TaskFactory.createTask(
            id = "",
            title = "Hi",
            estimatedMinutes = 2,
            tags = setOf("valid", " ")
        )

        assertTrue(result is CreateTaskResult.Invalid)
        val errors = (result as CreateTaskResult.Invalid).errors
        assertEquals(4, errors.size)
    }

    @Test
    fun taskStatusTransitions_returnImmutableCopies() {
        val original = (TaskFactory.createTask(
            id = "T-02",
            title = "Write unit tests",
            estimatedMinutes = 30
        ) as CreateTaskResult.Success).task

        val inProgress = original.markInProgress()
        val done = inProgress.markDone()

        assertEquals(TaskStatus.TODO, original.status)
        assertEquals(TaskStatus.IN_PROGRESS, inProgress.status)
        assertEquals(TaskStatus.DONE, done.status)
    }
}
