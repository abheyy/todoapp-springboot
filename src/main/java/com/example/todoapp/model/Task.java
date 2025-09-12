package com.example.todoapp.model;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


@Document(collection = "tasks") //spring data mongodb integration, This class (Task) is a MongoDB document, Store all objects of this type inside the MongoDB collection named tasks.
public class Task {
    @Id
    private String id;

    private String description;

    @NotNull
    private String title;

    private boolean completed;

    private String userId;

    private LocalDate dueDate;

    private String priority;

}
