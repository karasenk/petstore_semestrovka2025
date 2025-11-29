package dao;


import entity.ItemCartEntity;
import entity.ItemEntity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static dao.DBconfig.prepareStatement;

public class CartDao {
    private static final String SQL_ADD_NEW_ITEM = "INSERT INTO cart (userid, itemid) VALUES (?, ?);";
    private static final String SQL_GET_ITEM_COUNT = "SELECT count FROM cart WHERE userid = ? and itemid = ?;";
    private static final String SQL_UPDATE_COUNT = "UPDATE cart SET count = ? WHERE userid = ? and itemid = ?;";
    private static final String SQL_DELETE = "DELETE FROM cart WHERE userid = ? and itemid = ?;";
    private static final String SQL_DELETE_CART = "DELETE FROM cart WHERE userid = ?;";

    public void create(long userId, long itemId){
        try {
            PreparedStatement preparedStatement = prepareStatement(SQL_ADD_NEW_ITEM);
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, itemId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public int getItemCount(long userId, long itemId){
        try {
            PreparedStatement preparedStatement = prepareStatement(SQL_GET_ITEM_COUNT);
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, itemId);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()){
                return rs.getInt("count");
            }
            return 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }
    public void updateItemCount(int count, long userId, long itemId){
        try{
            PreparedStatement preparedStatement = prepareStatement(SQL_UPDATE_COUNT);
            preparedStatement.setInt(1, count);
            preparedStatement.setLong(2, userId);
            preparedStatement.setLong(3, itemId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void delete(long userId, long itemId){
        try{
            PreparedStatement preparedStatement = prepareStatement(SQL_DELETE);
            preparedStatement.setLong(1, userId);
            preparedStatement.setLong(2, itemId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    public void delete(long userId){
        try{
            PreparedStatement preparedStatement = prepareStatement(SQL_DELETE_CART);
            preparedStatement.setLong(1, userId);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
