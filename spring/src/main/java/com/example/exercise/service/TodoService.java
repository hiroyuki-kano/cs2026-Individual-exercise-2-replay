package com.example.exercise.service;

import com.example.exercise.persistence.entity.Todo;

import java.util.List;

public interface TodoService {

    List<Todo> findAll();

    void insert(Todo todo);

    void updateDone(Todo todo);

    void delete(Integer id);

}
