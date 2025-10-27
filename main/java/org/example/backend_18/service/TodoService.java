package org.example.backend_18.service;


import lombok.RequiredArgsConstructor;
import org.example.backend_18.dto.TodoCreateDto;
import org.example.backend_18.dto.TodoListDto;
import org.example.backend_18.exception.NotFoundException;
import org.example.backend_18.entity.Status;
import org.example.backend_18.entity.Todo;
import org.example.backend_18.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;

    public void saveTodo(TodoCreateDto dto) {
        if(dto.getTitle() == null || dto.getTitle().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
        if(dto.getDescription() == null || dto.getDescription().isEmpty()) {
            throw new IllegalArgumentException("Description cannot be empty");
        }

        Todo todo= Todo.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(Status.TODO)
                .created_at(LocalDateTime.now())
                .build();

        todoRepository.save(todo);


    }

    public List<TodoListDto> getAll (){
        List<Todo> all = todoRepository.findAll();
        List<TodoListDto> dtos = new ArrayList<>();
        for(Todo todo: all){
            TodoListDto d = TodoListDto.builder()
                    .id(todo.getId())
                    .title(todo.getTitle())
                    .build();
            dtos.add(d);
        }
        return dtos;



    }

    public Todo getById(Long id) {
       /* Optional<Todo> optTodo = todoRepository.findById(id);

        if(optTodo.isPresent()){
            return optTodo.get();
        } else {
            throw new NotFoundException("Todo not found");
        }*/

       return todoRepository.findById(id)
                .orElseThrow(() ->new NotFoundException("Todo not found"));


    }

    public void updateStatus(String status, Long id) {
        Todo todo = getById(id);
        todo.setStatus(Status.fromString(status));

        todoRepository.save(todo);

    }

    public void deleteTodo(Long id) {
       if(!todoRepository.existsById(id)) {

           throw new NotFoundException("Already deleted");
       }
        todoRepository.deleteById(id);



    }


    public List<TodoListDto> getByStatus(String status) {
        List<Todo> all =todoRepository.findAllByStatus(Status.fromString(status));
        List<TodoListDto> dtos = new ArrayList<>();
        for(Todo todo: all){
            TodoListDto d = TodoListDto.builder()
                    .id(todo.getId())
                    .title(todo.getTitle())
                    .build();
            dtos.add(d);
        }
        return dtos;
    }
}
