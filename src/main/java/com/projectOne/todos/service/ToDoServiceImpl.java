package com.projectOne.todos.service;

import com.projectOne.todos.entity.Todo;
import com.projectOne.todos.entity.User;
import com.projectOne.todos.repository.ToDoRepository;
import com.projectOne.todos.request.TodoRequest;
import com.projectOne.todos.response.TodoResponse;
import com.projectOne.todos.util.FindAuthenticatedUser;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ToDoServiceImpl implements TodoService{

    private final ToDoRepository toDoRepository;
    private final FindAuthenticatedUser findAuthenticatedUser;

    public ToDoServiceImpl(ToDoRepository toDoRepository, FindAuthenticatedUser findAuthenticatedUser) {
        this.toDoRepository = toDoRepository;
        this.findAuthenticatedUser = findAuthenticatedUser;
    }

    @Transactional
    @Override
    public TodoResponse createTodo(TodoRequest todoRequest) {

        User currentUser = findAuthenticatedUser.getAuthenticateduser();

        Todo todo = new Todo(
                todoRequest.getTitle(),
                todoRequest.getDescription(),
                todoRequest.getPriority(),
                false,
                currentUser
        );

        Todo savedTodo = toDoRepository.save(todo);
        TodoResponse todoResponse = new TodoResponse(
                savedTodo.getId(),
                savedTodo.getTitle(),
                savedTodo.getDescription(),
                savedTodo.getPriority(),
                savedTodo.isComplete()
        );

        return todoResponse;
    }
}
