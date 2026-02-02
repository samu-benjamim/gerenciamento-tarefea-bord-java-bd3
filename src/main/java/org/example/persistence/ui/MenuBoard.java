package org.example.persistence.ui;

import org.example.persistence.dao.BoardDAO;
import org.example.persistence.entity.BoardEntity;

import java.util.Scanner;

public class MenuBoard {
    private final static BoardDAO boardDAO = new BoardDAO();
    private final static Scanner scanner = new Scanner(System.in);

    public static void ShowMenuBoard(){
        do {
            System.out.println("Sistema de Gerenciamento de Tarefas:");
            System.out.println("1- Criar novo Board");
            System.out.println("2- Listar Board");
            System.out.println("3- Selecionar Board");
            System.out.println("4- Excluir Board");
            System.out.println("5- Sair");
            var option = scanner.nextLine();

            switch (option) {
                case "1" -> CreateBoard();
                case "2" -> ShowBoards();
                case "3" -> SelectBoard();
                case "4" -> DeleteBoards();
                case "5" -> {
                    System.out.println("Encerrando o jogo.");
                    System.exit(0);
                }
                default -> System.out.println("Opção inválida.");
            }
        } while (true);
    }
    public static void CreateBoard() {
        var board = new BoardEntity();
        String nameBoard;
        System.out.println("Criar Board:");
        System.out.println("Digite o nome do Board");
        nameBoard = scanner.nextLine();
        board.setName(nameBoard);

        boardDAO.insert(board);
        MenuColumn.ColumnDefault(board);
    }

    public static void ShowBoards() {

        System.out.println(boardDAO.findAll());
    }


    public static void SelectBoard() {
        System.out.println("Criar Board:");
        System.out.println("Digite o nome do Board");
        var idBoard = scanner.nextLong();
        MenuColumn.ShowMenuColumn(boardDAO.findById(idBoard));
    }

    public static void DeleteBoards() {
        long idBoard;
        System.out.println("Deletar Board:");
        System.out.println("Digite o id do Board");
        idBoard = Long.parseLong(scanner.nextLine());
        boardDAO.delete(idBoard);
    }
}
