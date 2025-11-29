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

public class ItemDao {
    private static final String SQL_SUBLIST = "SELECT * FROM item ORDER BY id OFFSET ? LIMIT ?;";
    private static final String SQL_GET_ONE = "SELECT * FROM item WHERE id = ?;";
    private static final String SQL_DELETE_ONE = "DELETE FROM item WHERE id = ?;";
    private static final String SQL_COUNT = "SELECT count(*) FROM item;";
    private static final String SQL_INSERT = "INSERT INTO item (name, description, price) VALUES(?, ?, ?);";
    private static final String SQL_GET_CART_ITEMS =
            "SELECT i.id, i.name, i.description, i.price FROM item i " +
            "INNER JOIN cart c ON c.itemid = i.id " +
                    "WHERE c.userid = ?;";

    public boolean create(ItemEntity entity) {
        try{
            PreparedStatement preparedStatement = prepareStatement(SQL_INSERT);
            preparedStatement.setString(1, entity.getName());
            preparedStatement.setString(2, entity.getDescription());
            preparedStatement.setInt(3, entity.getPrice());
            return preparedStatement.executeUpdate() != 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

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
            rs.next();
            return rs.getInt("count");
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }
    public int count(List<Long> tagIds){
        Statement statement = getStatement();
        try {
            String sql_tag_ids = "(";
            for (int i = 0; i < tagIds.size() - 1; i++){
                sql_tag_ids += tagIds.get(i) + ", ";
            }
            sql_tag_ids += tagIds.getLast() + ")";
            String sql = "SELECT count(*) " +
                    "FROM item i " +
                    "WHERE i.id IN (" +
                    "   SELECT it.item_id " +
                    "   FROM item_tag it " +
                    "   JOIN tag t ON it.tag_id = t.id " +
                    "   WHERE t.id IN " + sql_tag_ids +
                    "   GROUP BY it.item_id, t.id " +
                    "   HAVING COUNT(DISTINCT t.id) = " + tagIds.size() +
                    ");";
            ResultSet rs = statement.executeQuery(sql);
            rs.next();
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
                    rs.getString("description"),
                    rs.getInt("price")
            );
        }
        return null;
    }
    public List<ItemEntity> getCartItems(long userId){
        List<ItemEntity> list = new ArrayList<>();
        PreparedStatement preparedStatement = prepareStatement(SQL_GET_CART_ITEMS);
        try{
            preparedStatement.setLong(1, userId);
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
    public List<ItemEntity> getListWithTags(int start, int count, List<Long> tagIds){
        String sql_tag_ids = "(";
        for (int i = 0; i < tagIds.size() - 1; i++){
            sql_tag_ids += tagIds.get(i) + ", ";
        }
        sql_tag_ids += tagIds.getLast() + ")";
        String sql = "SELECT i.* " +
                "FROM item i " +
                "WHERE i.id IN (" +
                "   SELECT it.item_id " +
                "   FROM item_tag it " +
                "   JOIN tag t ON it.tag_id = t.id " +
                "   WHERE t.id IN " + sql_tag_ids +
                "   GROUP BY it.item_id" +
                "   HAVING COUNT(DISTINCT t.id) = " + tagIds.size() +
                "   ORDER BY i.id OFFSET ? LIMIT ?" +
                ");";
        List<ItemEntity> list = new ArrayList<>();
        PreparedStatement preparedStatement = prepareStatement(sql);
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
}