package com.projectOne.todos.service;

import com.projectOne.todos.entity.Todo;
import com.projectOne.todos.entity.User;
import com.projectOne.todos.repository.ToDoRepository;
import com.projectOne.todos.request.TodoRequest;
import com.projectOne.todos.response.TodoResponse;
import com.projectOne.todos.util.FindAuthenticatedUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ToDoServiceImpl implements TodoService{

    private final ToDoRepository toDoRepository;
    private final FindAuthenticatedUser findAuthenticatedUser;

    public ToDoServiceImpl(ToDoRepository toDoRepository, FindAuthenticatedUser findAuthenticatedUser) {
        this.toDoRepository = toDoRepository;
        this.findAuthenticatedUser = findAuthenticatedUser;
    }

    @Transactional(readOnly = true)
    @Override
    public List<TodoResponse> getAllTodos() {
        User currentUser = findAuthenticatedUser.getAuthenticateduser();

        return toDoRepository.findByOwner(currentUser)
                .stream()
                .map(this::converTodoResponse)
                .toList();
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

        return converTodoResponse(savedTodo);
    }

    @Transactional
    @Override
    public TodoResponse toggleTodoCompletion(long id) {
        User currentUser = findAuthenticatedUser.getAuthenticateduser();
        Optional<Todo> todo = toDoRepository.findByIdAndOwner(id,currentUser);

        if(todo.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found");
        }
        todo.get().setComplete(!todo.get().isComplete());
        Todo updatedTodo = toDoRepository.save(todo.get());

        return converTodoResponse(updatedTodo);
    }

    @Transactional
    @Override
    public void deleteTodo(long id) {
        User currentUser = findAuthenticatedUser.getAuthenticateduser();
        Optional<Todo> todo = toDoRepository.findByIdAndOwner(id,currentUser);

        if (todo.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found");
        }
        toDoRepository.delete(todo.get());

    }

    private TodoResponse converTodoResponse(Todo todo){
        return new TodoResponse(
                todo.getId(),
                todo.getTitle(),
                todo.getDescription(),
                todo.getPriority(),
                todo.isComplete()
        );
    }
}
