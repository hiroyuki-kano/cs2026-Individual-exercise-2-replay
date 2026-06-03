package com.example.exercise.persistence.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Todo {
    private Integer id;            // 主キー（自動採番）
    private String description;    // TODOの内容
    private LocalDate deadline;    // 期日（日付のみ）
    private Boolean done;          // 完了済みフラグ
    private LocalDateTime createdAt; // 作成日時（日付＋時刻）
    private LocalDateTime updatedAt; // 更新日時（日付＋時刻）

    public Todo() {
    }

    public Todo(Integer id, String description, LocalDate deadline, Boolean done, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = description;
        this.deadline = deadline;
        this.done = done;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Boolean getDone() {
        return done;
    }

    public void setDone(Boolean done) {
        this.done = done;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
}
