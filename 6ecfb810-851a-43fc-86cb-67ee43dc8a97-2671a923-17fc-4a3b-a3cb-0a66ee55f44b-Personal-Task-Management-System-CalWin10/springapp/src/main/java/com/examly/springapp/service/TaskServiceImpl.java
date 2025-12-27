package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Task;

@Service
public class TaskServiceImpl implements TaskService {

    private final Map<Long, Task> taskStore = new HashMap<>();
    private long counter = 1;

    @Override
    public Task addTask(Task task) {
        task.setId(counter);
        taskStore.put(counter, task);
        counter++;
        return task;
    }

    @Override
    public List<Task> getAllTasks() {
        return new ArrayList<>(taskStore.values());
    }

    @Override
    public Task getTaskById(Long id) {
        return taskStore.get(id);
    }

    @Override
    public Task updateTask(Long id, Task task) {
        task.setId(id);
        taskStore.put(id, task);
        return task;
    }
    
    @Override
    public Task updateTaskStatus(Long id, String status) {
        Task task = taskStore.get(id);
        if (task != null) {
            task.setStatus(status);
            taskStore.put(id, task);
        }
        return task;
    }
    
    @Override
    public List<Task> getTasksByUser(Long userId) {
        return taskStore.values().stream()
            .filter(task -> task.getCreatedBy() != null && userId.equals(task.getCreatedBy().getId()))
            .collect(ArrayList::new, (list, task) -> list.add(task), (list1, list2) -> list1.addAll(list2));
    }
    
    @Override
    public List<Task> getTasksByStatus(String status) {
        return taskStore.values().stream()
            .filter(task -> status.equals(task.getStatus()))
            .collect(ArrayList::new, (list, task) -> list.add(task), (list1, list2) -> list1.addAll(list2));
    }
}