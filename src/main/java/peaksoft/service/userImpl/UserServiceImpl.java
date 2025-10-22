package peaksoft.service.userImpl;

import peaksoft.dao.UserDao;
import peaksoft.dao.daoImpl.UserDAoImpl;
import peaksoft.models.User;
import peaksoft.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService {
    private final UserDao userDao = new UserDAoImpl();
    @Override
    public void createUserTable() {
        userDao.createUserTable();
    }

    @Override
    public String saveUser(User user) {
        return userDao.saveUser(user);
    }

    @Override
    public List<User> getAllUsers() {
        return null;
    }

    @Override
    public User getByIdUser(Long id) {
        return userDao.getByIdUser(id);
    }

    @Override
    public String updateUser(Long id, User user) {
        return null;
    }

    @Override
    public String deleteUser(Long id) {
        return null;
    }
}
