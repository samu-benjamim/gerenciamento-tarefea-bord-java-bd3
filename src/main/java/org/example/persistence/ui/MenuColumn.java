package org.example.persistence.ui;

import org.example.persistence.dao.BoardDAO;
import org.example.persistence.dao.ColumnDAO;
import org.example.persistence.entity.BoardEntity;
import org.example.persistence.entity.ColumnEntity;

import java.util.Scanner;

public class MenuColumn {
    private final static ColumnDAO columnDAO = new ColumnDAO();
    private final static Scanner scanner = new Scanner(System.in);
    static BoardEntity boardAtual;

    public static void ShowMenuColumn(BoardEntity board){
            boardAtual = board;
        do {
            System.out.println("Sistema de Gerenciamento de Tarefas:");
            System.out.println("1- Criar novo Column");
            System.out.println("2- Listar Column");
            System.out.println("3- Selecionar Column");
            System.out.println("4- Excluir Column");
            System.out.println("5- Sair");
            var option = scanner.nextLine();

            switch (option) {
                case "1" -> CreateColumn();
                case "2" -> ShowColumn();
                case "5" -> {
                    System.out.println("Encerrando o jogo.");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida.");
            }
        } while (true);
    }

    public static void ColumnDefault(BoardEntity board){
        long idBoard = board.getId();
        ColumnEntity inicio = new ColumnEntity();
        inicio.setBoard_id(idBoard);
        inicio.setName("Inicio");
        inicio.setType("INICIAL");
        inicio.setOrderIndex(1);
        inicio.setCards(null);
        ColumnEntity cancelado = new ColumnEntity();
        cancelado.setBoard_id(idBoard);
        cancelado.setName("Cancelado");
        cancelado.setType("CANCELAMENTO");
        cancelado.setOrderIndex(-2);
        cancelado.setCards(null);
        ColumnEntity finalizado = new ColumnEntity();
        finalizado.setBoard_id(idBoard);
        finalizado.setName("Finalizado");
        finalizado.setType("FINAL");
        finalizado.setOrderIndex(-1);
        finalizado.setCards(null);
        ColumnEntity pendente = new ColumnEntity();
        pendente.setBoard_id(idBoard);
        pendente.setName("Pendente");
        pendente.setType("PENDENTE");
        pendente.setOrderIndex(2);
        pendente.setCards(null);
        columnDAO.insert(inicio);
        columnDAO.insert(finalizado);
        columnDAO.insert(cancelado);
        columnDAO.insert(pendente);
    }

    public static void CreateColumn(){
        var coluna = new ColumnEntity();
        coluna.setBoard_id(boardAtual.getId());
        coluna.setType("PENDENTE");
        coluna.setType("PENDENTE");
        coluna.setOrderIndex(3);
        System.out.println("Criar uma nova coluna:");
        System.out.println("Digite o nome do coluna");
        var nameColuna = scanner.nextLine();
        coluna.setName(nameColuna);

        columnDAO.insert(coluna);
    }

    public static void ShowColumn() {
        System.out.println(columnDAO.findAll(boardAtual.getId()));
    }

}
