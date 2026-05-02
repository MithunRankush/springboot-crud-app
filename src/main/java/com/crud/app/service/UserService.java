package com.crud.app.service;

import com.crud.app.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class UserService {

    private final Map<Long, User> userMap = new ConcurrentHashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    // CREATE
    public User createUser(User user) {
        long id = idGenerator.incrementAndGet();
        user.setId(id);
        userMap.put(id, user);
        return user;
    }

    // READ ALL
    public List<User> getAllUsers() {
        return new ArrayList<>(userMap.values());
    }

    // READ BY ID
    public User getUserById(Long id) {
        return userMap.get(id);
    }

    // UPDATE
    public User updateUser(Long id, User updatedUser) {
        if (!userMap.containsKey(id)) {
            return null;
        }
        updatedUser.setId(id);
        userMap.put(id, updatedUser);
        return updatedUser;
    }

    // DELETE
    public boolean deleteUser(Long id) {
        return userMap.remove(id) != null;
    }
}
