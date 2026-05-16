package com.tictactoe;


import java.util.Scanner;

public class GameFlow {

    private final GamePlayer player1;
    private final GamePlayer player2;
    private final Scanner scanner;
    int x;

    public GameFlow() {
        System.out.println("enter your name ");
        scanner=new Scanner(System.in);
        String playernane=scanner.nextLine();
        player1 = new GamePlayer(playernane, 'X');
        player2 = new GamePlayer("botplayer", 'O');


    }

    public int botPlayer() {
        return (int) (Math.random() * 9 + 1);
    }

    public void start() {

        GamePlayer currentplayer = player1;
        GameBoard gameboard = new GameBoard();
        gameboard.displayBoard();


        while (true) {
            System.out.println(currentplayer.getName() + "'s move ,symbol is " + currentplayer.getSymbol());

            int position;
            if (currentplayer == player1) {
                System.out.println("enter the position ");
                position = scanner.nextInt();
            } else {
                x = botPlayer();
                System.out.println(x);
                position = x;
            }

            if (!gameboard.placeMove(position, currentplayer.getSymbol())) {
                System.out.println("invalid move");
                continue;
            }
            if (gameboard.isFull()) {
                gameboard.displayBoard();
                System.out.println("its draw");
                break;
            }

            if (gameboard.checkWin(currentplayer.getSymbol())) {
                gameboard.displayBoard();
                System.out.println(currentplayer.getName() + "wins");
                break;
            }
            currentplayer = (currentplayer == player1) ? player2 : player1;

        }
    }


}
