package com.example.todoapp_jetpack.ViewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.todoapp_jetpack.Model.Todo

class ToDoViewModel: ViewModel() {
    var repo = AppRepository()

    var stateList = mutableStateListOf<Todo>().apply {
        addAll(repo.getListOfToDo())
    }

    fun addNewTask(todo : Todo){
        repo.addNewTask(todo)
        stateList.add(todo)
    }

    fun updateOneTask(index: Int, value: Boolean){
        repo.updateToDo(index, value)
        stateList[index] = stateList[index].copy(isUrgent = value)
    }

    fun deleteOneTask(todo: Todo){
        repo.deleteOneToDo(todo)
        stateList.remove(todo)
    }
}