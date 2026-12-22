package com.example.campustasks.domain

data class Task(
    override val id: String,
    val title: String,
    val description: String?,
    val priority: TaskPriority,
    val status: TaskStatus,
    val estimatedMinutes: Int,
    val tags: Set<String>
) : Identifiable {

    fun markInProgress(): Task = copy(status = TaskStatus.IN_PROGRESS)

    fun markDone(): Task = copy(status = TaskStatus.DONE)
}
