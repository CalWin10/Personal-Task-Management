package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Comment;

@Service
public class CommentServiceImpl implements CommentService {

    private final List<Comment> comments = new ArrayList<>();

        @Override
            public Comment addComment(Comment comment) {
                    comments.add(comment);
                            return comment;
                                }

                                    @Override
                                        public List<Comment> getAllComments() {
                                                return comments;
                                                    }
                                                    }
                                                    