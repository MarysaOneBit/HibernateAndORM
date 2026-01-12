package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.sql.SQLOutput;
import java.util.Arrays;
import java.util.List;

public class MainApp {
    public static void main(String[] args) throws SQLException {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        UserService userService = context.getBean(UserService.class);

//        User user1 = new User("User1", "Lastname1", "user1@mail.ru");
//        user1.setCar(new Car("BMW", 2345));
//
//        User user2 = new User("User2", "Lastname2", "user2@mail.ru");
//        user2.setCar(new Car("Audi", 5423));
//
//        User user3 = new User("User3", "Lastname3", "user3@mail.ru");
//        user3.setCar(new Car("Honda", 1245));
//
//        User user4 = new User("User4", "Lastname4", "user4@mail.ru");
//        user4.setCar(new Car("Tank", 4124));
//
//        List<User> usersArr = Arrays.asList(user1, user2, user3, user4);
//        usersArr.forEach(userService::add);

//        List<User> users = userService.listUsers();
//        for (User userParam : users) {
//            System.out.println("Id = " + userParam.getId());
//            System.out.println("First Name = " + userParam.getFirstName());
//            System.out.println("Last Name = " + userParam.getLastName());
//            System.out.println("Email = " + userParam.getEmail());
//            System.out.println("------Car--------");
//            System.out.println("Model = " + userParam.getCar().getModel());
//            System.out.println("Series = " + userParam.getCar().getSeries());
//        }

        User user = userService.getUser("Audi", 5423);
        System.out.println("The user's car");
        System.out.println("User.FirstName = " + user.getFirstName());
        System.out.println("User.LastName = " + user.getLastName());
        System.out.println("User.Email = " + user.getEmail());

        context.close();
    }
}
