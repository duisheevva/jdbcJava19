package peaksoft.service;

import peaksoft.models.User;

import java.util.List;

public interface UserService {
    void createUserTable();
    String saveUser(User user);
    List<User> getAllUsers();
    User getByIdUser(Long id);
    String updateUser(Long id,User user);
    String deleteUser(Long id);
}
