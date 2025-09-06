package org.personal.project.services;


import lombok.extern.slf4j.Slf4j;
import org.personal.project.dao.JdbcUserDao;
import org.personal.project.entities.User;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserService {
    private final JdbcUserDao userDao;

    public UserService(JdbcUserDao userDao) {
        this.userDao = userDao;
    }

    public boolean addUser(User user){
        return userDao.addUser(user);
    }
}
