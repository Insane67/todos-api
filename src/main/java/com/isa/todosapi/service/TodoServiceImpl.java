package com.isa.todosapi.service;


import com.isa.todosapi.entity.Todo;
import com.isa.todosapi.entity.User;
import com.isa.todosapi.repository.TodoRepository;
import com.isa.todosapi.request.TodoRequest;
import com.isa.todosapi.response.TodoResponse;
import com.isa.todosapi.util.FindAuthenticationUser;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoRepository todoRepository;
    private final FindAuthenticationUser findAuthenticationUser;

    public TodoServiceImpl(TodoRepository todoRepository, FindAuthenticationUser findAuthenticationUser) {
        this.todoRepository = todoRepository;
        this.findAuthenticationUser = findAuthenticationUser;
    }

    @Override
    @Transactional(readOnly = true)
    public List<TodoResponse> getAllTodos() {

        // kimin todolarını getireceğiz
        User currentUser = findAuthenticationUser.getAuthenticatedUser();

        return todoRepository.findByOwner(currentUser)
                .stream()
                .map(this::convertToTodoResponse)
                .toList();
    }

    @Override
    @Transactional
    public TodoResponse createTodo(TodoRequest todoRequest) {

        User currentUser = findAuthenticationUser.getAuthenticatedUser();

        Todo todo = new Todo(
                todoRequest.getTitle(),
                todoRequest.getDescription(),
                todoRequest.getPriority(),
                false,
                currentUser
        );

        Todo savedTodo = todoRepository.save(todo);

        return convertToTodoResponse(savedTodo);
    }

    @Override
    @Transactional
    public TodoResponse toggleTodoCompletion(long id) {

        User currentUser = findAuthenticationUser.getAuthenticatedUser();

       Optional<Todo> todo =  todoRepository.findByIdAndOwner(id,currentUser);

       if(todo.isEmpty()){
           throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Todo not found");
       }

       todo.get().setComplete(!todo.get().isComplete());
        Todo updatedTodo = todoRepository.save(todo.get());

        return convertToTodoResponse(updatedTodo);
    }

    @Override
    @Transactional
    public void deleteTodo(long id) {

        User currentUser = findAuthenticationUser.getAuthenticatedUser();

        Optional<Todo> todo = todoRepository.findByIdAndOwner(id, currentUser);

        if(todo.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Todo not found");
        }

        todoRepository.delete(todo.get());


    }


    private TodoResponse convertToTodoResponse(Todo todo){
        return new TodoResponse(
            todo.getId(),
            todo.getTitle(),
                todo.getDescription(),
                todo.getPriority(),
                todo.isComplete()
        );
    }

}
