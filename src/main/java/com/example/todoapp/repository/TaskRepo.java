package com.example.todoapp.repository;

import com.example.todoapp.model.Task;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;


/*This is your Data Access Layer — the part of your app that talks directly to the MongoDB database.

@Repository → tells Spring Boot:
“This interface is a Repository, it’s responsible for CRUD (Create, Read, Update, Delete) operations.”

MongoRepository<Task, String> →
Task = the type of objects you’re storing (Task class = documents in MongoDB).
String = the type of the ID (@Id private String id;).
By extending MongoRepository, you instantly get a bunch of methods without writing code:
save(task) → insert or update a task
findAll() → get all tasks
findById(id) → get a single task
deleteById(id) → delete a task
count() → count how many tasks
 */

@Repository
public interface TaskRepo extends MongoRepository<Task,String> {
    List<Task> findByUserId(String userId);
    List<Task> findByCompleted(Boolean completed);
    Task findByPriority(String priority);
    Task findByDueDateBefore(LocalDate date);

}
