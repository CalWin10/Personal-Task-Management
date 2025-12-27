package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import com.examly.springapp.model.User;

@Service
public class UserServiceImpl implements UserService {

    private Map<Long, User> users = new HashMap<>();
    private long counter = 1;

    @Override
    public User addUser(User user) {
        user.setId(counter);
        user.setUserId(counter);
        users.put(counter, user);
        counter++;
        return user;
    }

    @Override
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    @Override
    public User getUserById(int id) {
        return users.get((long) id);
    }

    @Override
    public User updateUser(int id, User user) {
        user.setId((long) id);
        user.setUserId((long) id);
        users.put((long) id, user);
        return user;
    }

    @Override
    public Page<User> getUsersWithPagination(int pageNumber, int pageSize) {
        List<User> userList = new ArrayList<>(users.values());
        int start = pageNumber * pageSize;
        int end = Math.min(start + pageSize, userList.size());
        List<User> pageContent = start < userList.size() ? userList.subList(start, end) : new ArrayList<>();
        return new PageImpl<>(pageContent, PageRequest.of(pageNumber, pageSize), userList.size());
    }
    
    @Override
    public List<User> getUsersByRole(String role) {
        return users.values().stream()
            .filter(user -> role.equals(user.getRole()))
            .collect(java.util.stream.Collectors.toList());
    }
}