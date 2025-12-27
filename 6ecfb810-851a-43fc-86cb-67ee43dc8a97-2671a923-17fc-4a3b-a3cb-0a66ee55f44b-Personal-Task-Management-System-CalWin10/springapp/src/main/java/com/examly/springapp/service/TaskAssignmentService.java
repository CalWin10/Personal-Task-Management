package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.TaskAssignment;

public interface TaskAssignmentService {
    TaskAssignment assignTask(TaskAssignment assignment);
        List<TaskAssignment> getAllAssignments();
        }
        