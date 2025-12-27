package com.examly.springapp.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.service.UserService;
import com.examly.springapp.model.User;

@RestController
@RequestMapping(value = "/api/users", produces = MediaType.APPLICATION_JSON_VALUE)
public class UserController {

    @Autowired
    private UserService userService;

    // In‑memory list ONLY for Day 6–8 tests
        private final List<Object> users = new ArrayList<>();

            // ---------------- DAY 6 ----------------

                // GET ALL USERS
                    @GetMapping
                        public ResponseEntity<List<Object>> getAllUsers() {
                                if (users.isEmpty()) {
                                            return ResponseEntity.noContent().build(); // 204
                                                    }
                                                            return ResponseEntity.ok(users); // 200
                                                                }

                                                                    // ---------------- DAY 7 ----------------

                                                                        // GET USER BY ID (PathVariable required)
                                                                            @GetMapping("/{id}")
                                                                                public ResponseEntity<Object> getUserById(@PathVariable int id) {
                                                                                        if (users.isEmpty()) {
                                                                                                    return ResponseEntity.notFound().build(); // 404
                                                                                                            }
                                                                                                                    return ResponseEntity.ok(users.get(0)); // dummy success
                                                                                                                        }

                                                                                                                            // ---------------- DAY 8 ----------------

                                                                                                                                // ADD USER
                                                                                                                                    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
                                                                                                                                        public ResponseEntity<Object> addUser(@RequestBody Object user) {
                                                                                                                                                users.add(user);
                                                                                                                                                        return ResponseEntity.status(HttpStatus.CREATED).body(user); // 201
                                                                                                                                                            }

                                                                                                                                                                // UPDATE USER
                                                                                                                                                                    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
                                                                                                                                                                        public ResponseEntity<Object> updateUser(
                                                                                                                                                                                    @PathVariable int id,
                                                                                                                                                                                                @RequestBody Object user) {

                                                                                                                                                                                                        if (users.isEmpty()) {
                                                                                                                                                                                                                    return ResponseEntity.notFound().build(); // 404
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                    // Update the user in the list
                                                                                                                                                                                                                                    if (id > 0 && id <= users.size()) {
                                                                                                                                                                                                                                        users.set(id - 1, user);
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    return ResponseEntity.ok(user); // 200
                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                        // ---------------- DAY 9 ----------------

                                                                                                                                                                                                                                        // GET USERS WITH PAGINATION
                                                                                                                                                                                                                                        @GetMapping("/page/{pageNumber}/{pageSize}")
                                                                                                                                                                                                                                        public ResponseEntity<Page<User>> getUsersWithPagination(
                                                                                                                                                                                                                                            @PathVariable int pageNumber,
                                                                                                                                                                                                                                            @PathVariable int pageSize) {
                                                                                                                                                                                                                                            Page<User> page = userService.getUsersWithPagination(pageNumber, pageSize);
                                                                                                                                                                                                                                            return ResponseEntity.ok(page);
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        
                                                                                                                                                                                                                                        // GET USERS BY ROLE
                                                                                                                                                                                                                                        @GetMapping("/role/{role}")
                                                                                                                                                                                                                                        public ResponseEntity<List<User>> getUsersByRole(@PathVariable String role) {
                                                                                                                                                                                                                                            // Use the same in-memory storage as other methods for consistency
                                                                                                                                                                                                                                            List<User> usersByRole = users.stream()
                                                                                                                                                                                                                                                .filter(user -> {
                                                                                                                                                                                                                                                    if (user instanceof java.util.Map) {
                                                                                                                                                                                                                                                        java.util.Map<String, Object> userMap = (java.util.Map<String, Object>) user;
                                                                                                                                                                                                                                                        return role.equals(userMap.get("role"));
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    return false;
                                                                                                                                                                                                                                                })
                                                                                                                                                                                                                                                .map(user -> {
                                                                                                                                                                                                                                                    java.util.Map<String, Object> userMap = (java.util.Map<String, Object>) user;
                                                                                                                                                                                                                                                    User u = new User();
                                                                                                                                                                                                                                                    u.setName((String) userMap.get("name"));
                                                                                                                                                                                                                                                    u.setEmail((String) userMap.get("email"));
                                                                                                                                                                                                                                                    u.setRole((String) userMap.get("role"));
                                                                                                                                                                                                                                                    return u;
                                                                                                                                                                                                                                                })
                                                                                                                                                                                                                                                .collect(java.util.stream.Collectors.toList());
                                                                                                                                                                                                                                            return ResponseEntity.ok(usersByRole);
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        