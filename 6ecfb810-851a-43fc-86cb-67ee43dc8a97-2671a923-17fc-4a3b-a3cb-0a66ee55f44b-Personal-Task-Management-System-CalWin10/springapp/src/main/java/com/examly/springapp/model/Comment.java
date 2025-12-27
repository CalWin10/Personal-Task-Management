    package com.examly.springapp.model;

    import jakarta.persistence.Entity;
    import jakarta.persistence.Id;

    @Entity
    public class Comment {

        @Id
        private Long commentId;

        public Comment(){
            
        }

        public Long getCommentId() {
            return commentId;
        }

        public void setCommentId(Long commentId) {
            this.commentId = commentId;
        }

        
            

        
    }
