package org.personal.project.dao;


import org.personal.project.entities.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
//@RequiredArgsConstructor
public class JdbcUserDao implements UserDao{
//    @Autowired
    private final JdbcTemplate jdbcTemplate;

    public JdbcUserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    @Override
    public User getUserById(long id) {
        return null;
    }

    @Override
    public Boolean addUser(User user) {
        String sql = "insert into users (first_name,last_name,email,pass) values(?,?,?,?)";
        return jdbcTemplate.update(sql,user.getFirstName(),user.getLastName(),user.getEmail(),user.getPass()) == 1;
    }
}
