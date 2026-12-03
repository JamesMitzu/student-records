package com.example.studentrecords

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.studentrecords.data.AppDatabase
import com.example.studentrecords.data.StudentRepository
import com.example.studentrecords.ui.StudentViewModel
import com.example.studentrecords.ui.navigation.AppNav
import com.example.studentrecords.ui.theme.StudentRecordsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getDatabase(applicationContext)
        val repository = StudentRepository(db.studentDao())
        val factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return StudentViewModel(repository) as T
            }
        }
        val viewModel: StudentViewModel by viewModels { factory }
        setContent {
            StudentRecordsTheme {
                AppNav(viewModel = viewModel)
            }
        }
    }
}