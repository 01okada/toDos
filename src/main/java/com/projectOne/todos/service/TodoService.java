package com.projectOne.todos.service;

import com.projectOne.todos.request.TodoRequest;
import com.projectOne.todos.response.TodoResponse;

public interface TodoService {
    TodoResponse createTodo(TodoRequest todoRequest);

}
