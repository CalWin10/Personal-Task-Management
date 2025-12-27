package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.TaskAssignment;

@Service
public class TaskAssignmentServiceImpl implements TaskAssignmentService {

    private final List<TaskAssignment> assignments = new ArrayList<>();

        @Override
            public TaskAssignment assignTask(TaskAssignment assignment) {
                    assignments.add(assignment);
                            return assignment;
                                }

                                    @Override
                                        public List<TaskAssignment> getAllAssignments() {
                                                return assignments;
                                                    }
                                                    }
                                                    