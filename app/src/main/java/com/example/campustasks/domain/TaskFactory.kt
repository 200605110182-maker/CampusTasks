package com.example.campustasks.domain

object TaskFactory {
    fun createTask(
        id: String,
        title: String,
        description: String? = null,
        priority: TaskPriority = TaskPriority.MEDIUM,
        status: TaskStatus = TaskStatus.TODO,
        estimatedMinutes: Int,
        tags: Set<String> = emptySet()
    ): CreateTaskResult {
        val errors = mutableListOf<String>()
        if (id.isBlank()) {
            errors.add("Task id must not be blank.")
        }
        errors.addAll(TaskValidator.validateAll(title, estimatedMinutes, tags))

        if (errors.isNotEmpty()) {
            return CreateTaskResult.Invalid(errors)
        }

        val task = Task(
            id = id.trim(),
            title = TaskValidator.normalizeTitle(title),
            description = TaskValidator.normalizeDescription(description),
            priority = priority,
            status = status,
            estimatedMinutes = estimatedMinutes,
            tags = TaskValidator.normalizeTags(tags)
        )
        return CreateTaskResult.Success(task)
    }
}
