package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.User;
import org.springframework.data.domain.Page;

public interface UserService {
        User addUser(User user);
            List<User> getAllUsers();
                User getUserById(int id);
                    User updateUser(int id, User user);
                    Page<User> getUsersWithPagination(int pageNumber, int pageSize);
                    List<User> getUsersByRole(String role);
                    }


                