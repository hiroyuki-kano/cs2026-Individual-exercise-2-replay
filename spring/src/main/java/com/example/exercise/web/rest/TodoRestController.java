package com.example.exercise.web.rest;

import com.example.exercise.persistence.entity.Todo;
import com.example.exercise.service.TodoService;
import com.example.exercise.web.request.TodoCreateRequest;
import com.example.exercise.web.request.TodoUpdateRequest;
import com.example.exercise.web.response.TodoResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoRestController {

    // TodoService を DI（コンストラクタインジェクション）
    private final TodoService todoService;

    public TodoRestController(TodoService todoService) {
        this.todoService = todoService;
    }

    // GET /api/todos
    //   → service.findAll() → List<Todo> を List<TodoResponse> に変換して返す
    @GetMapping
    public List<TodoResponse> findAll() {
        List<Todo> todoList = todoService.findAll();

        List<TodoResponse> todoResponseList = new ArrayList<>();
        for (Todo todo : todoList) {
            todoResponseList.add(new TodoResponse(todo));
        }

        return todoResponseList;
    }

    // POST /api/todos
    //   → TodoCreateRequest から Todo を組み立て → service.insert(todo)
    //   → 201 Created + Location ヘッダ + TodoResponse をボディに
    @PostMapping
    public ResponseEntity<TodoResponse> insert(@RequestBody @Validated TodoCreateRequest request) {
        Todo todo = new Todo(
                null,
                request.description(),
                request.deadline(),
                false,
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        todoService.insert(todo);

        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .pathSegment(todo.getId().toString())
                .build().encode().toUri();

        return ResponseEntity.created(uri).body(new TodoResponse(todo));
    }

    // PATCH /api/todos/{id}
    //   → @PathVariable で id を受け取る
    //   → Todo を組み立て（id, done, updatedAt）→ service.updateDone(todo)
    @PatchMapping("/{id}")
    public void updateDone(@PathVariable Integer id, @RequestBody TodoUpdateRequest request) {
        Todo todo = new Todo();
        todo.setId(id);
        todo.setDone(request.done());
        todo.setUpdatedAt(LocalDateTime.now());

        todoService.updateDone(todo);
    }

    // DELETE /api/todos/{id}
    //   → @PathVariable で id → service.delete(id)
    //   → 204 No Content
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Integer id) {
        todoService.delete(id);
    }
}