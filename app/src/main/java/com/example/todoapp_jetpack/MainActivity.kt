package com.example.todoapp_jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.todoapp_jetpack.Navigation.AddNewTodo
import com.example.todoapp_jetpack.View.AddNewTodoScreen
import com.example.todoapp_jetpack.View.ToDoListScreen
import com.example.todoapp_jetpack.ViewModel.ToDoViewModel
import com.example.todoapp_jetpack.ui.theme.ToDoApp_JetpackTheme

class MainActivity : ComponentActivity() {
    lateinit var vm: Lazy<ToDoViewModel>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            vm = viewModels<ToDoViewModel>()
            ToDoApp_JetpackTheme {
               MyApp(vm)

            }
        }
    }
}

@Composable
fun MyApp(vm: Lazy<ToDoViewModel>){
    var navController = rememberNavController()

    NavHost(navController = navController, startDestination = "ListOfTodos") {
        composable("ListOfTodos") {
            //App main UI
            ToDoListScreen(navController,vm.value.stateList,
                onSwitch = {id, value ->
                    vm.value.updateOneTask(id, value)
                },
                onDelete = {toDeleteTask ->
                    vm.value.deleteOneTask(toDeleteTask)
                })
        }
        composable("AddNewTodo") {
            // add new task UI
            AddNewTodoScreen(navController, onSave = { toAdd ->
                vm.value.addNewTask(toAdd)
            })
        }
        // Add more destinations similarly.
    }
}

