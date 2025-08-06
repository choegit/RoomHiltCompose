package com.example.hiltroom

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.hiltroom.db.Todo
import kotlin.toString

@Composable
fun TodoListPage(
    modifier: Modifier = Modifier,
    viewModel: TodoViewModel = hiltViewModel(),
) {

    val todoList by viewModel.todoList.observeAsState()
    var inputText by remember {
        mutableStateOf("")
    }

    Column(
        modifier = modifier
    ) {
        Row {
            OutlinedTextField(value = inputText, onValueChange = {
                inputText = it
            })
            Button(onClick = {
                viewModel.addTodo(inputText)
                inputText = ""
            }) { Text(text = "Add") }
        }
        todoList?.let {
            LazyColumn {
                itemsIndexed(it) { index: Int, item: Todo ->
                    TodoItem(item, onDelete = {
                        viewModel.deleteTodo(item.id)
                    })
                }
            }
        } ?: Text(text = "No item yet")


    }
}

@Composable
fun TodoItem(item: Todo, onDelete: () -> Unit) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.primary)
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(text = item.createdAt.toString(), color = Color.White)
            Text(text = item.title, color = Color.White)
        }
        IconButton(onClick = onDelete) {
            Text(
                text = "DEL",
                color = Color.White
            )
        }
    }
}