package com.mugil.olxclone.service;

import com.mugil.olxclone.entity.User;
import java.util.List;

public interface UserService {

    User registerUser(User user);

    List<User> getAllUsers();

    User register(User user);
}