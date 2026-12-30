package com.projectOne.todos.service;

import com.projectOne.todos.request.TodoRequest;
import com.projectOne.todos.response.TodoResponse;

import java.util.List;

public interface TodoService {

    List<TodoResponse> getAllTodos();

    TodoResponse createTodo(TodoRequest todoRequest);

    TodoResponse toggleTodoCompletion(long id);

    void deleteTodo(long id);

}
