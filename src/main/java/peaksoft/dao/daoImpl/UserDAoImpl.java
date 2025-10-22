package peaksoft.dao.daoImpl;

import peaksoft.config.DataBaseConfig;
import peaksoft.dao.UserDao;
import peaksoft.models.User;

import java.sql.*;
import java.util.List;

public class UserDAoImpl implements UserDao {

    @Override
    public void createUserTable() {
        try{
            Connection connection = DataBaseConfig.getConnection();
            Statement statement = connection.createStatement();
            statement.executeUpdate("""
                                        create table users (
                                        id serial primary key,
                                        first_name varchar,
                                        last_name varchar,
                                        email varchar)
                    """);
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }

    @Override
    public String saveUser(User user) {
        String sql = """
                insert into users (first_name,last_name,email)
                values (?,?,?)
                """;
        try{
            PreparedStatement preparedStatement = DataBaseConfig.getConnection().prepareStatement(sql);
            preparedStatement.setString(1,user.getFirstName());
            preparedStatement.setString(2,user.getLastName());
            preparedStatement.setString(3,user.getEmail());
            preparedStatement.executeUpdate();
            return "Successfully saved!";
        }catch (SQLException e){
            return e.getMessage();
        }
    }

    @Override
    public List<User> getAllUsers() {
        return null;
    }

    @Override
    public User getByIdUser(Long id) {
        String sql = "select * from users where id = ?";
        User user = new User();
        try{
            PreparedStatement preparedStatement = DataBaseConfig.getConnection().prepareStatement(sql);
            preparedStatement.setLong(1,id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                user.setId(resultSet.getLong("id"));
                user.setFirstName(resultSet.getString("first_name"));
                user.setLastName(resultSet.getString("last_name"));
                user.setEmail(resultSet.getString("email"));
            }

        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
        return user;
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
