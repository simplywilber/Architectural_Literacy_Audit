package com.example.tasktracker.domain

import com.example.tasktracker.data.Task
import kotlinx.coroutines.flow.Flow

interface ITaskRepository {
    val allTasks: Flow<List<Task>>
    suspend fun saveTask(task: Task)
}