package org.example.persistence.dao;

import com.mysql.cj.jdbc.StatementImpl;
import org.example.persistence.ConnectionUtil;
import org.example.persistence.entity.BoardEntity;
import org.example.persistence.entity.ColumnEntity;

import java.sql.SQLException;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

import static java.time.ZoneOffset.UTC;

public class BoardDAO {

    public void insert(final BoardEntity entity){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "INSERT INTO boards (name) values (?);"
                )
        ){
            statement.setString(1, entity.getName());
            statement.executeUpdate();
            if (statement instanceof StatementImpl impl)
                entity.setId(impl.getLastInsertID());
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public BoardEntity findById(final long id){
        var board = new BoardEntity();
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "SELECT * FROM boards WHERE id = ?;"
                )
        ){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            if (resultSet.next()) {
                board.setId(resultSet.getLong("id"));
                board.setName(resultSet.getString("name"));
            }

        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return board;
    }

    public List<BoardEntity> findAll(){
        List<BoardEntity> boards = new ArrayList<>();
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "SELECT * FROM boards;"
                )
        ){
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            while (resultSet.next()){
                var board = new BoardEntity();
                board.setId(resultSet.getLong("id"));
                board.setName(resultSet.getString("name"));
                boards.add(board);
            }
        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return boards;
    }

    public void delete(final long id){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement("DELETE FROM boards WHERE id = ?")
        ){
            statement.setLong(1, id);
            statement.executeUpdate();
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public void uptade(final BoardEntity entity){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "UPDATE boards set name = ? WHERE id = ?; "
                )
        ){
            statement.setString(1, entity.getName());
            statement.setLong(2, entity.getId());
            statement.executeUpdate();
            if (statement instanceof StatementImpl impl)
                entity.setId(impl.getLastInsertID());
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

}
