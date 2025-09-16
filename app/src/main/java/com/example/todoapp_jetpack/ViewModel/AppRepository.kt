package com.example.todoapp_jetpack.ViewModel

import com.example.todoapp_jetpack.Model.Todo

class AppRepository {
    private var todoList = mutableListOf<Todo>(
        Todo("AAA", "Sep 15, 2025", false),
        Todo("BBB", "Sep 16, 2025", true),
        ) //stateList

    fun getListOfToDo(): List<Todo>{
        return todoList
    }

    fun addNewTask(todo: Todo){
        todoList.add(todo) // add to database, cloud
    }

    fun updateToDo(index: Int, value: Boolean){
        todoList[index] = todoList[index].copy(isUrgent = value)
    }

    fun deleteOneToDo(toDelete: Todo){
        todoList.remove(toDelete)
    }
}