package dao;

import entity.UserEntity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static dao.DBconfig.prepareStatement;

public class UserDao {
    private static final String SQL_GET_USER_BY_ID = "SELECT * FROM usr WHERE id = ?;";
    private static final String SQL_GET_USER_BY_EMAIL = "SELECT * FROM usr WHERE email = ?;";
    private static final String SQL_INSERT = "INSERT INTO usr (email, password, is_admin) VALUES (?, ?, ?);";
    private static final String SQL_DELETE_ONE = "DELETE FROM usr WHERE id = ?;";

    public boolean create(String email, String password, boolean isAdmin) {
        try{
            PreparedStatement preparedStatement = prepareStatement(SQL_INSERT);
            preparedStatement.setString(1, email);
            preparedStatement.setString(2, password);
            preparedStatement.setBoolean(3, isAdmin);
            return preparedStatement.executeUpdate() != 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public boolean create(String email, String password){
        return create(email, password, false);
    }

    public UserEntity get(long id) {
        try {
            PreparedStatement preparedStatement = prepareStatement(SQL_GET_USER_BY_ID);
            preparedStatement.setLong(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            return convertFromResultSet(rs);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
    public UserEntity get(String email) {
        try {
            PreparedStatement preparedStatement = prepareStatement(SQL_GET_USER_BY_EMAIL);
            preparedStatement.setString(1, email);
            ResultSet rs = preparedStatement.executeQuery();
            return convertFromResultSet(rs);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public boolean update(UserEntity entity) {
        return false;
    }

    public boolean delete(long id) {
        try {
            PreparedStatement preparedStatement = prepareStatement(SQL_DELETE_ONE);
            preparedStatement.setLong(1, id);
            return preparedStatement.executeUpdate() != 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    private UserEntity convertFromResultSet(ResultSet rs) throws SQLException {
        if (rs.next()) {
            return new UserEntity(
                    rs.getLong("id"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getBoolean("is_admin")
            );
        }
        return null;
    }
}
