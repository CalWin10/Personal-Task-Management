package com.examly.springapp.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long taskID;
    private String title;
    private String description;
    private Date dueDate;
    private String priority;
    private String status;

    @ManyToOne
    private User assignedTo;
    
    @ManyToOne
    private User createdBy;


    

        

    public Task()
    {
        
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getTaskID() {
        return taskID;
    }

    public void setTaskID(Long taskID) {
        this.taskID = taskID;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public User getAssignedTo(){
        return assignedTo;
    }

    public void setAssignedTo(User assignedTo){
        this.assignedTo = assignedTo;
    }

    public User getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(User createdBy) {
        this.createdBy = createdBy;
    }
}

 

    

    


        

               
                  

                      
                           

                               
                                  

                                
                                           
                                                

                                                    
                                                      
                                                            

                                                                
                                                                
                                                                            
                                                                                

                                                                                   
                                                                                            
                                                                                                

                                                                                                  
                                                                                                            
                                                                                                                

                                                                                                                 
                                                                                                                            
                                                                                                                                

                                                                                                                                   
                                                                                                                                           
                                                                                                                                                

                                                                                                                                                   
                                                                                                                                                          
                                                                                                                                                                

                                                                                                                                                                    
                                                                                                                                                                           
                                                                                                                                                                                

                                                                                                                                                                                    
                                                                                                                                                                                           
                                                                                                                                                                                                


                                                                                                                                                                                                            
                                                                                                                                                                                                                

                                                                                                                                                                                                                   
                                                                                                                                                                                                                          
                                                                                                                                                                                                                                

                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                         
                                                                                                                                                                                                                                                

                                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                                           
                                                                                                                                                                                                                                                                

                                                                                                                                                                                                                                                                    
                                                                                                                                                                                                                                                                     
                                                                                                                                                                                                                                                                                

                                                                                                                                                                                                                                                                                  
                                                                                                                                                                                                                                                                                      
                                                                                                                                                                                                                                                                                                
                                                                                                                                                                                                                                                                  
                                                                                                                                                                                                                                                                                                