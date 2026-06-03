package com.example.exercise.service.impl;

import com.example.exercise.exception.TodoNotFoundException;
import com.example.exercise.persistence.entity.Todo;
import com.example.exercise.persistence.mapper.TodoMapper;
import com.example.exercise.service.TodoService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TodoServiceImpl implements TodoService {

    private final TodoMapper todoMapper;

    public TodoServiceImpl(TodoMapper todoMapper) {
        this.todoMapper = todoMapper;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Todo> findAll() {
        return todoMapper.findAll();
    }

    @Override
    @Transactional
    public void insert(Todo todo) {
        todoMapper.insert(todo);
    }

    @Override
    @Transactional
    public void updateDone(Todo todo) {
        int count = todoMapper.updateDone(todo);
        if (count == 0) {
            throw new TodoNotFoundException("ID " + todo.getId() + "の投稿が見つかりません。");
        }
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        int count = todoMapper.delete(id);
        if (count == 0) {
            throw new TodoNotFoundException("ID " + id + "の投稿が見つかりません。");
        }
    }
}
