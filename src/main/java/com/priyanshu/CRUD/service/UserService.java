package com.priyanshu.CRUD.service;

import com.priyanshu.CRUD.entity.User;

public interface UserService {
        User registerUser(User user);
        User getByUsername(String username);
}
