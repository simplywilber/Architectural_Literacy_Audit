package com.example.tasktracker.data

import com.example.tasktracker.domain.ITaskRepository
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) : ITaskRepository {

    override val allTasks: Flow<List<Task>> = taskDao.getAllTasks()

    override suspend fun saveTask(task: Task) {
        taskDao.insertTask(task)
    }
}