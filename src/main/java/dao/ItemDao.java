package dao;

import entity.ItemEntity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import static dao.DBconfig.getStatement;
import static dao.DBconfig.prepareStatement;

public class ItemDao implements CRUDinterface<ItemEntity> {
    private static final String SQL_SUBLIST = "SELECT * FROM item ORDER BY id OFFSET ? LIMIT ?;";
    private static final String SQL_GET_ONE = "SELECT * FROM item WHERE id = ?;";
    private static final String SQL_DELETE_ONE = "DELETE FROM item WHERE id = ?;";
    private static final String SQL_COUNT = "SELECT count(*) FROM item;";
    private static final String SQL_INSERT = "INSERT INTO item VALUES (?, ?, ?, ?, ?);";

    @Override
    public boolean create(ItemEntity entity) {
        try{
            PreparedStatement preparedStatement = prepareStatement(SQL_INSERT);
            preparedStatement.setLong(1, entity.getId());
            preparedStatement.setString(2, entity.getName());
            preparedStatement.setString(5, entity.getDescription());
            return preparedStatement.executeUpdate() != 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    @Override
    public ItemEntity get(long id) {
        try {
            PreparedStatement preparedStatement = prepareStatement(SQL_GET_ONE);
            preparedStatement.setLong(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            return convertFromResultSet(rs);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    @Override
    public boolean update(ItemEntity entity) {
        return false;
    }

    @Override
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
    public List<ItemEntity> getAll(int start, int count){
        List<ItemEntity> list = new ArrayList<>();
        PreparedStatement preparedStatement = prepareStatement(SQL_SUBLIST);
        try {
            preparedStatement.setInt(1, start);
            preparedStatement.setInt(2, count);
            ResultSet rs = preparedStatement.executeQuery();
            ItemEntity item = convertFromResultSet(rs);
            while (item != null){
                list.add(item);
                item = convertFromResultSet(rs);
            }
            return list;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return list;
        }
    }
    public int count(){
        Statement statement = getStatement();
        try {
            ResultSet rs = statement.executeQuery(SQL_COUNT);
            return rs.getInt("count");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        }

    }
    private ItemEntity convertFromResultSet(ResultSet rs) throws SQLException {
        if (rs.next()) {
            return new ItemEntity(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getString("description")
            );
        }
        return null;
    }
}
