package dao;

import entity.ItemEntity;
import entity.TagEntity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import static dao.DBconfig.getStatement;
import static dao.DBconfig.prepareStatement;

public class TagDao {
    private static final String SQL_GET_TAGS =
            "SELECT * FROM tag t " +
                    "INNER JOIN item_tag it ON it.tag_id = t.id " +
                    "INNER JOIN item i ON it.item_id = i.id " +
                    "WHERE i.id = ?;";
    private static final String SQL_GET_ALL_TAGS = "SELECT * FROM tag;";

    public List<TagEntity> getTags(){
        List<TagEntity> list = new ArrayList<>();
        Statement statement = getStatement();
        try {
            ResultSet rs = statement.executeQuery(SQL_GET_ALL_TAGS);
            TagEntity tag = convertFromResultSet(rs);
            while (tag != null){
                list.add(tag);
                tag = convertFromResultSet(rs);
            }
            return list;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return list;
        }
    }
    public List<TagEntity> getTags(long itemId){
        List<TagEntity> list = new ArrayList<>();
        PreparedStatement preparedStatement = prepareStatement(SQL_GET_TAGS);
        try {
            preparedStatement.setLong(1, itemId);
            ResultSet rs = preparedStatement.executeQuery();
            TagEntity tag = convertFromResultSet(rs);
            while (tag != null){
                list.add(tag);
                tag = convertFromResultSet(rs);
            }
            return list;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return list;
        }
    }
    private TagEntity convertFromResultSet(ResultSet rs) throws SQLException {
        if (rs.next()) {
            return new TagEntity(
                    rs.getLong("id"),
                    rs.getString("name")
            );
        }
        return null;
    }
}