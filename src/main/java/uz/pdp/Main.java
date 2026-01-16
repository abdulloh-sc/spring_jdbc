package uz.pdp;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.user.User;
import uz.pdp.user.UserDAO;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ioc_settings.xml");
        UserDAO userDAO = context.getBean(UserDAO.class);


//        userDAO.save(createUser("alice", "alice123", 25));
//        userDAO.save(createUser("bob", "bob123", 28));
//        userDAO.save(createUser("charlie", "charlie123", 22));

//        User userDAOById = userDAO.findById(3);
//        System.out.println("userDAO.FindById() -> " + userDAOById);

//        List<User> users = userDAO.findAll();
//        users.forEach(System.out::println);
        List<User> usersByAge = userDAO.findByAge(23, 30);
        usersByAge.forEach(System.out::println);


    }

    private static User createUser(String username, String password, int age) {
        return User.builder()
                .username(username)
                .password(password)
                .age(age)
                .build();
    }

}