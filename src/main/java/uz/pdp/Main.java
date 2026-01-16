package uz.pdp;

import org.springframework.context.support.ClassPathXmlApplicationContext;
import uz.pdp.user.User;
import uz.pdp.user.UserDAO;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("ioc_settings.xml");
        UserDAO userDAO = context.getBean(UserDAO.class);


        /// create users and save to database
//        userDAO.save(createUser("alice", "alice123", 25));
//        userDAO.save(createUser("bob", "bob123", 28));
//        userDAO.save(createUser("charlie", "charlie123", 22));

        /// find user by id
//        User userDAOById = userDAO.findById(3);
//        System.out.println("userDAO.FindById() -> " + userDAOById);

        /// find all users
//        List<User> users = userDAO.findAll();
//        users.forEach(System.out::println);

        /// find users by age range
//        List<User> usersByAge = userDAO.findByAge(23, 30);
//        usersByAge.forEach(System.out::println);

        ///  update user by id
//        User user = userDAO.findById(2);
//        user.setUsername("updatedAlice");
//        user.setPassword("newAlicePass");
//        user.setAge(26);
//        userDAO.update(user);

        /// delete user by id
        userDAO.deleteById(3);

    }

    private static User createUser(String username, String password, int age) {
        return User.builder()
                .username(username)
                .password(password)
                .age(age)
                .build();
    }

}