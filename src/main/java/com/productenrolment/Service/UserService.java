package com.productenrolment.Service;

import com.productenrolment.Entity.User;
import java.util.List;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUsers();
    User getUserById(Long id);
    String deleteUser(Long id);
}

