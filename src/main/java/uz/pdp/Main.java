package uz.pdp;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import uz.pdp.config.AppConfig;
import uz.pdp.user.User;
import uz.pdp.user.UserDAO;

public class Main {
    public static void main(String[] args) {

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class  );
        UserDAO userDAO = context.getBean(UserDAO.class);


        /// create users and save to database
        userDAO.save(createUser("alicwe", "alicwe123", 25));
        userDAO.save(createUser("bobw", "bobw123", 28));
        userDAO.save(createUser("charlwie", "charliew123", 22));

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
//        userDAO.deleteById(3);

    }

    private static User createUser(String username, String password, int age) {
        return User.builder()
                .username(username)
                .password(password)
                .age(age)
                .build();
    }

}