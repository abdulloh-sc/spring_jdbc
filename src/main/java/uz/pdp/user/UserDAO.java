package uz.pdp.user;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UserDAO {
    private final JdbcTemplate jdbcTemplate;

    public UserDAO(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public void save(User user){
        String sql = "insert into users (username, password, age) values (?, ?, ?)";
        jdbcTemplate.update(sql, user.getUsername(), user.getPassword(), user.getAge());
    }

    public User findById(Integer id){
        String sql = "select * from users where id = ?";
        return jdbcTemplate.queryForObject(sql, new UserRowMapper(), id);
    }

    public List<User> findAll(){
        return jdbcTemplate.query("select * from users", new UserRowMapper());
    }
    public List<User> findByAge(int fromAge, int toAge){
        return jdbcTemplate.query(
                "select * from users where age > ? and age < ?",
                new UserRowMapper(), fromAge, toAge);
    }
}
