package com.smartuniversity.dao;

import com.smartuniversity.model.User;

public interface UserDao {

    User findByUsername(String username);
    boolean addUser(User user);
    boolean updateUser(User user);

    boolean deleteUser(int userId);
}