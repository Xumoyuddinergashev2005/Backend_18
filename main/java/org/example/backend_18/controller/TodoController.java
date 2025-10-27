package org.example.backend_18.controller;


import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.example.backend_18.dto.MessageDto;
import org.example.backend_18.dto.TodoCreateDto;
import org.example.backend_18.entity.Todo;
import org.example.backend_18.service.TodoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class TodoController {

    private final TodoService todoService;

    @GetMapping("/todos")
    @Operation(summary = "Get All todo", description = "Barcha todolarni olish")
    public ResponseEntity<?>getAll(
            @RequestParam(required = false) String status
    ) {
        if (status == null) {
            return ResponseEntity.ok(todoService.getAll());
        } else {
            return ResponseEntity.ok(todoService.getByStatus(status));
        }



    }

    @GetMapping("/todos/{id}")
    public ResponseEntity<Todo> getTodo(@PathVariable Long id) {
        Todo todo = todoService.getById(id);
        return ResponseEntity.ok(todo);
    }



    @PostMapping("/todos")
    public ResponseEntity<MessageDto> createTodo(@RequestParam String title, @RequestParam String description){
        todoService.saveTodo(new TodoCreateDto(title, description));
        return ResponseEntity.status(HttpStatus.CREATED).body(
                MessageDto
                        .builder()
                        .message("Status success created")
                        .status(true)
                        .timestamp(LocalDateTime.now().toString())
                        .build()

        );
    }


    @PostMapping("/todos/status/{id}")
    public ResponseEntity<?> updateStatus(@RequestParam("status") String status, @PathVariable Long id){
        todoService.updateStatus(status, id);
        return ResponseEntity.ok(
                MessageDto
                        .builder()
                        .message("Status success updated")
                        .status(true)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }

    @DeleteMapping("todos/{id}")
    public ResponseEntity<?> deleteTodo(@PathVariable("id") Long id){
        todoService.deleteTodo(id);
        return ResponseEntity.status(HttpStatus.OK).body(
                MessageDto
                        .builder()
                        .message("Todo success deleted")
                        .status(true)
                        .timestamp(LocalDateTime.now().toString())
                        .build()
        );
    }






}
