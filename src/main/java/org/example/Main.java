package org.example;

import org.example.persistence.dao.BoardDAO;
import org.example.persistence.dao.CardDAO;
import org.example.persistence.dao.ColumnDAO;
import org.example.persistence.entity.ColumnEntity;
import org.example.persistence.ui.MenuBoard;
import org.flywaydb.core.Flyway;

import java.util.Scanner;

public class Main {
    private final static BoardDAO boardDAO = new BoardDAO();
    private final static ColumnDAO columnDAO = new ColumnDAO();
    private final static CardDAO cardDAO = new CardDAO();
    private final static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        var flyway = Flyway.configure()
                .dataSource(System.getenv("DB_URL"), System.getenv("DB_USER"), System.getenv("DB_PASSWORD"))
                .load();
        flyway.migrate();
        System.out.println("OK");

        MenuBoard.ShowMenuBoard();



        // TESTE DE BOARD

//        var board = new BoardEntity();
//        board.setName("Trabalho da Faculdade X");
//        boardDAO.insert(board);
//
//        var board2 = new BoardEntity();
//        board2.setName("Trabalho da Faculdade Y");
//        boardDAO.insert(board2);
//
//        System.out.println(boardDAO.findAll());
//        System.out.println(boardDAO.findById(2));
//
//        boardDAO.delete(2);
//
//        var board3 = new BoardEntity();
//        board3.setId(1);
//        board3.setName("Trabalho da Faculdade - Eng. Software");
//        boardDAO.uptade(board3);

        // TESTE DE BOARD
//          var column = new ColumnEntity();
//          column.setBoard_id(1);
//          column.setName("XUnda");
//          column.setType("FINAL");
//          column.setOrderIndex(3);
//          columnDAO.insert(column);
//          var column2 = new ColumnEntity();
//          column2.setBoard_id(1);
//          column2.setName("Inicial");
//          column2.setType("INICIAL");
//          column2.setOrderIndex(2);
//          columnDAO.insert(column2);
//
//
//          System.out.println(columnDAO.findAll());
//          System.out.println(columnDAO.findById(2));
//
//          columnDAO.delete(2);
//
//          var column5 = new ColumnEntity();
//          column5.setId(1);
//          column5.setBoard_id(1);
//          column5.setName("Sei lá");
//          column5.setType("INICIAL");
//          column5.setOrderIndex(2);
//          columnDAO.uptade(column5);
//        var scanner = new Scanner(System.in);


//        var card = new CardEntity();
//        card.setColumn_id(1);
//        card.setTitulo("Atividade02");
//        card.setDescricao("Atividade02- Atividade");
//        card.setDataCriacao(OffsetDateTime.now());
//        card.setBloqueado(false);
//        card.setDescricaoBloqueado(null);
//        cardDAO.insert(card);

//        System.out.println(cardDAO.findAll());
//        System.out.println(cardDAO.findById(2));

//        cardDAO.delete(4);

//        var card2 = new CardEntity();
//        card2.setId(3);
//        card2.setColumn_id(1);
//        card2.setTitulo("Atividade0XXX");
//        card2.setDescricao("Atividade0XXX- Atividade");
//        card2.setDataCriacao(OffsetDateTime.now());
//        card2.setBloqueado(false);
//        card2.setDescricaoBloqueado(null);
//        cardDAO.uptade(card2);

    }
}