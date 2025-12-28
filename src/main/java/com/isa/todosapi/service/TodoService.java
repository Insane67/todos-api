package com.isa.todosapi.service;

import com.isa.todosapi.request.TodoRequest;
import com.isa.todosapi.response.TodoResponse;

import java.util.List;

public interface TodoService {

    List<TodoResponse> getAllTodos();

    TodoResponse createTodo(TodoRequest todoRequest);

    TodoResponse toggleTodoCompletion(long id);

    void deleteTodo(long id);

}
