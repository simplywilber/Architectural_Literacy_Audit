package com.example.tasktracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import androidx.room.Room
import com.example.tasktracker.data.AppDatabase
import com.example.tasktracker.data.TaskRepository
import com.example.tasktracker.ui.TaskScreen
import com.example.tasktracker.ui.TaskViewModel
import com.example.tasktracker.ui.TaskViewModelFactory
import com.example.tasktracker.ui.theme.TaskTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize the Room Database instance
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "task_database"
        ).build()

        // Passing in the DAO
        val repository = TaskRepository(database.taskDao())

        // Create the ViewModelFactory
        val factory = TaskViewModelFactory(repository)

        // Instantiate the ViewModel through the factory
        val viewModel = ViewModelProvider(this, factory)[TaskViewModel::class.java]

        setContent {
            TaskTrackerTheme {
                TaskScreen(viewModel = viewModel)
            }
        }
    }
}