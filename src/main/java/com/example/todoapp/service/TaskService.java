package com.example.todoapp.service;

import com.example.todoapp.repository.TaskRepo;
import com.example.todoapp.model.Task;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;


/*
In Spring Boot, @Service is a stereotype annotation that marks a class as a Service Layer bean.
Service Layer= the "business logic" of your app.
It sits between the Controller (API layer) and the Repository (database layer)
 */
@Service
public class TaskService {

    private TaskRepo taskRepo;

    public TaskService(TaskRepo taskRepo){
        this.taskRepo = taskRepo;
    }

    public Task createTask(Task task){
        return taskRepo.save(task);
    }

    public List<Task> getAllTask(){
        return taskRepo.findAll();
    }

    public Optional<Task> getTaskById(String id){
        return taskRepo.findById(id);
    }

    public Optional<Task> updateTask(String id, Task updatedTask) {
        Optional<Task> optionalTask = taskRepo.findById(id);
        if (optionalTask.isPresent()) {
            Task task = optionalTask.get();
            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setCompleted(updatedTask.isCompleted());
            taskRepo.save(task);
            return Optional.of(task);
        }
        return Optional.empty();
    }

    public boolean deleteTask(String id){
        Optional<Task> optionalTask = taskRepo.findById(id);
        if(optionalTask.isPresent()){
            taskRepo.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Task> findCompletedTask(){
        return taskRepo.findByCompleted(true);
    }

    public List<Task> findPendingTask(){
        return taskRepo.findByCompleted(false);
    }

    public Task findByPriority(String priority){
        return taskRepo.findByPriority(priority);
    }

    public Task findByDueDateBefore(LocalDate date){
        return taskRepo.findByDueDateBefore(date);
    }

    public List<Task> getTasksByUserId(String userId) {
        return taskRepo.findByUserId(userId);
    }


}
