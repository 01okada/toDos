package com.projectOne.todos.repository;

import com.projectOne.todos.entity.Todo;
import com.projectOne.todos.entity.User;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ToDoRepository extends CrudRepository<Todo, Long> {

    List<Todo> findByOwner(User owner);

    Optional<Todo> findByIdAndOwner(Long id, User Owner);
}
