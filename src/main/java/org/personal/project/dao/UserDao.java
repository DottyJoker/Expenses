package org.personal.project.dao;

import org.personal.project.entities.User;

public interface UserDao {
    User getUserById(long id);
    Boolean addUser(User user);
}
