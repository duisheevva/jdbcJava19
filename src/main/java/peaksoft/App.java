package peaksoft;

import peaksoft.config.DataBaseConfig;
import peaksoft.models.User;
import peaksoft.service.UserService;
import peaksoft.service.userImpl.UserServiceImpl;

/**
 * Hello world!
 *
 */
public class App {
    public static void main( String[] args ) {
        UserService userService = new UserServiceImpl();
//        userService.createUserTable();
//        System.out.println(userService.saveUser(new User("Nurperi","Esenbaieva","n@gmail.com")));
        System.out.println(userService.getByIdUser(3L));
    }
}
