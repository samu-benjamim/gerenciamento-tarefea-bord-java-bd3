package org.example.persistence.dao;

import com.mysql.cj.jdbc.StatementImpl;
import org.example.persistence.ConnectionUtil;
import org.example.persistence.entity.BoardEntity;
import org.example.persistence.entity.ColumnEntity;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ColumnDAO {
    public void insert(final ColumnEntity entity){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "INSERT INTO columns (board_id, name, type, order_index) " +
                                "values (?, ?, ?, ?);"
                )
        ){
            statement.setLong(1, entity.getBoard_id());
            statement.setString(2, entity.getName());
            statement.setString(3, entity.getType());
            statement.setLong(4, entity.getOrderIndex());
            statement.executeUpdate();
            if (statement instanceof StatementImpl impl)
                entity.setId(impl.getLastInsertID());
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public ColumnEntity findById(final long id){
        var column = new ColumnEntity();
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "SELECT * FROM columns WHERE id = ?;"
                )
        ){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            if (resultSet.next()) {
                column.setId(resultSet.getLong("id"));
                column.setBoard_id(resultSet.getLong("board_id"));
                column.setName(resultSet.getString("name"));
                column.setType(resultSet.getString("type"));
                column.setOrderIndex(resultSet.getLong("order_index"));
            }

        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return column;
    }

    public List<ColumnEntity> findAll(long id){
        List<ColumnEntity> columns = new ArrayList<>();
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "SELECT * FROM columns WHERE board_id = ? ;"
                )
        ){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            while (resultSet.next()){
                var column = new ColumnEntity();
                column.setId(resultSet.getLong("id"));
                column.setBoard_id(resultSet.getLong("board_id"));
                column.setName(resultSet.getString("name"));
                column.setType(resultSet.getString("type"));
                column.setOrderIndex(resultSet.getLong("order_index"));
                columns.add(column);
            }
        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return columns;
    }

    public void delete(final long id){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement("DELETE FROM columns WHERE id = ?")
        ){
            statement.setLong(1, id);
            statement.executeUpdate();
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public void uptade(final ColumnEntity entity){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "UPDATE columns set board_id = ?, name = ?, type = ?, order_index = ? WHERE id = ?; "
                )
        ){
            statement.setLong(1, entity.getBoard_id());
            statement.setString(2, entity.getName());
            statement.setString(3, entity.getType());
            statement.setLong(4, entity.getOrderIndex());
            statement.setLong(5, entity.getId());
            statement.executeUpdate();
            if (statement instanceof StatementImpl impl)
                entity.setId(impl.getLastInsertID());
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }
}
