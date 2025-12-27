package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class TaskAssignment {

    @Id
    private Long taskAssignmentId;

    public TaskAssignment(){
        
    }

    public Long getTaskAssignmentId() {
        return taskAssignmentId;
    }

    public void setTaskAssignmentId(Long taskAssignmentId) {
        this.taskAssignmentId = taskAssignmentId;
    }
    
}
