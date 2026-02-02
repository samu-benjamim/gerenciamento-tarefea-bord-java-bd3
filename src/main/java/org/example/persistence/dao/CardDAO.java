package org.example.persistence.dao;

import com.mysql.cj.jdbc.StatementImpl;
import org.example.persistence.ConnectionUtil;
import org.example.persistence.entity.CardEntity;
import org.example.persistence.entity.ColumnEntity;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import static java.time.ZoneOffset.UTC;

public class CardDAO {
    public void insert(final CardEntity entity){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "INSERT INTO cards (column_id, titulo, descricao, data_criacao, bloqueado, descricao_bloqueado) " +
                                "values (?, ?, ?, ?, ?, ?);"
                )
        ){
            statement.setLong(1, entity.getColumn_id());
            statement.setString(2, entity.getTitulo());
            statement.setString(3, entity.getDescricao());
            statement.setTimestamp(4,
                    Timestamp.valueOf(entity.getDataCriacao().atZoneSimilarLocal(UTC).toLocalDateTime())
            );
            statement.setBoolean(5, entity.isBloqueado());
            statement.setString(6, entity.getDescricaoBloqueado());
            statement.executeUpdate();
            if (statement instanceof StatementImpl impl)
                entity.setId(impl.getLastInsertID());
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public CardEntity findById(final long id){
        var card = new CardEntity();
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "SELECT * FROM cards WHERE id = ?;"
                )
        ){
            statement.setLong(1, id);
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            if (resultSet.next()) {
                card.setId(resultSet.getLong("id"));
                card.setColumn_id(resultSet.getLong("column_id"));
                card.setTitulo(resultSet.getString("titulo"));
                card.setDescricao(resultSet.getString("descricao"));
                var birthdayInstant = resultSet.getTimestamp("data_criacao").toInstant();
                card.setDataCriacao(OffsetDateTime.ofInstant(birthdayInstant, UTC));
                card.setBloqueado(resultSet.getBoolean("bloqueado"));
                card.setDescricaoBloqueado(resultSet.getString("descricao_bloqueado"));
            }

        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return card;
    }

    public List<CardEntity> findAll(){
        List<CardEntity> cards = new ArrayList<>();
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "SELECT * FROM cards;"
                )
        ){
            statement.executeQuery();
            var resultSet = statement.getResultSet();
            while (resultSet.next()){
                var card = new CardEntity();
                card.setId(resultSet.getLong("id"));
                card.setColumn_id(resultSet.getLong("column_id"));
                card.setTitulo(resultSet.getString("titulo"));
                card.setDescricao(resultSet.getString("descricao"));
                var birthdayInstant = resultSet.getTimestamp("data_criacao").toInstant();
                card.setDataCriacao(OffsetDateTime.ofInstant(birthdayInstant, UTC));
                card.setBloqueado(resultSet.getBoolean("bloqueado"));
                card.setDescricaoBloqueado(resultSet.getString("descricao_bloqueado"));
                cards.add(card);
            }
        }catch (SQLException ex){
            ex.printStackTrace();
        }
        return cards;
    }

    public void delete(final long id){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement("DELETE FROM cards WHERE id = ?")
        ){
            statement.setLong(1, id);
            statement.executeUpdate();
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    public void uptade(final CardEntity entity){
        try(
                var connection = ConnectionUtil.getConnection();
                var statement = connection.prepareStatement(
                        "UPDATE cards set column_id = ?, titulo = ?, descricao = ?, data_criacao = ?, bloqueado = ?, descricao_bloqueado = ? WHERE id = ? "
                )
        ){
            statement.setLong(1, entity.getColumn_id());
            statement.setString(2, entity.getTitulo());
            statement.setString(3, entity.getDescricao());
            statement.setTimestamp(4,
                    Timestamp.valueOf(entity.getDataCriacao().atZoneSimilarLocal(UTC).toLocalDateTime())
            );
            statement.setBoolean(5, entity.isBloqueado());
            statement.setString(6, entity.getDescricaoBloqueado());
            statement.setLong(7, entity.getId());
            statement.executeUpdate();
            if (statement instanceof StatementImpl impl)
                entity.setId(impl.getLastInsertID());
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }

    private String formatOffsetDateTime(final OffsetDateTime dateTime){
        var utcDatetime = dateTime.withOffsetSameInstant(UTC);
        return utcDatetime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}
