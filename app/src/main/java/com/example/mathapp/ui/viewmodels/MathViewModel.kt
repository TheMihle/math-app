package com.example.mathapp.ui.viewmodels

import android.app.Application
import android.content.Context
import android.content.SharedPreferences
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.example.mathapp.R

// ViewModel for the Math Page logic
class MathViewModel(application: Application) : AndroidViewModel(application) {

//    Remember state of exitDialog
    private val _exitDialog = mutableStateOf(false)
    val exitDialog: State<Boolean> = _exitDialog

    fun setExitDialog(value: Boolean) {
        _exitDialog.value = value
    }

//    Remember state of complete Dialog
    private val _completeDialog = mutableStateOf(false)
    val completeDialog: State<Boolean> = _completeDialog

    fun setCompleteDialog(value: Boolean) {
        _completeDialog.value = value
    }

//    Remember state of wrong answer dialog
    private val _wrongDialog = mutableStateOf(false)
    val wrongDialog: State<Boolean> = _wrongDialog

    fun setWrongDialog(value: Boolean) {
        _wrongDialog.value = value
        if (!value) {
            randomList.removeAt(0)
            if (randomList.isEmpty()) {
                _completeDialog.value = true
            } else {
             _task.value = tasks[randomList.first()]
            }
        }
    }

//    Load the number of tasks in a round from preferences
    val sharedPreferences: SharedPreferences = application.getSharedPreferences("UserPreferences", Context.MODE_PRIVATE)
    val numberOfTasks = sharedPreferences.getString("task_number", "5")?: ""

//    Load arrays from resources and generate random indexes for number of wanted tasks
    private val tasks = application.resources.getStringArray(R.array.task)
    private val solution = application.resources.getIntArray(R.array.solution)
    private var randomList = (0..tasks.size - 1).shuffled().take(numberOfTasks.toInt()).toMutableList()

    private val _task = mutableStateOf(tasks[randomList.first()])
    val task: State<String> = _task

//    Add and remove num from the input variable.
    val input = mutableStateOf("")

    fun addNum(num: String) {
        input.value += num
    }

    fun removeNum() {
        input.value = input.value.dropLast(1)
    }

//    Check if input answer and go to the next task
    fun submit() {
        if (input.value == solution[randomList.first()].toString()) {
            randomList.removeAt(0)
            if (randomList.isEmpty()) {
                _completeDialog.value = true
            } else {
                _task.value = tasks[randomList.first()]
            }
        } else {
            _wrongDialog.value = true
        }
        input.value = ""
    }

    fun getSolution(): String {
        return solution[randomList.first()].toString()
    }

    fun resetViewController() {
        randomList = (0..tasks.size - 1).shuffled().take(numberOfTasks.toInt()).toMutableList()
        _task.value = tasks[randomList.first()]
        _completeDialog.value = false
    }
}
