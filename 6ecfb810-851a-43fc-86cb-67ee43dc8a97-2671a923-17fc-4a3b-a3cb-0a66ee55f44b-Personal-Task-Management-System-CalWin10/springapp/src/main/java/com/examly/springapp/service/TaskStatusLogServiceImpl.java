package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskStatusLog;

@Service
public class TaskStatusLogServiceImpl implements TaskStatusLogService {

    private final Map<Long, TaskStatusLog> logStore = new HashMap<>();
    private long counter = 1;

    @Override
    public TaskStatusLog addStatusLog(TaskStatusLog log) {
        log.setId(counter);
        logStore.put(counter, log);
        counter++;
        return log;
    }

    @Override
    public List<TaskStatusLog> getAllStatusLogs() {
        return new ArrayList<>(logStore.values());
    }
    
    @Override
    public TaskStatusLog getStatusLogById(Long id) {
        return logStore.get(id);
    }
    
    @Override
    public List<TaskStatusLog> getLogsByTask(Long taskId) {
        return logStore.values().stream()
            .filter(log -> log.getTask() != null && taskId.equals(log.getTask().getId()))
            .collect(ArrayList::new, (list, log) -> list.add(log), (list1, list2) -> list1.addAll(list2));
    }
    
    @Override
    public List<TaskStatusLog> getLogsByOldStatus(String oldStatus) {
        return logStore.values().stream()
            .filter(log -> oldStatus.equals(log.getOldStatus()))
            .collect(ArrayList::new, (list, log) -> list.add(log), (list1, list2) -> list1.addAll(list2));
    }
}