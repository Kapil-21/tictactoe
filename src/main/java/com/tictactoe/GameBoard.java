package com.tictactoe;

public class GameBoard {

    private char symbolArray[];

    public GameBoard() {
        symbolArray = new char[12];
        initialize();

    }

    private void initialize() {
        for (int i = 0; i <= 9; i++) {

            symbolArray[i] = '-';
        }
    }

    public void displayBoard() {
        for (int i = 1; i <= 9; i++) {
            if (i == 4 || i == 7) {
                System.out.println();
            }
            System.out.println(symbolArray[i]);

        }
    }

    public Boolean placeMove(int choosenNumber, char symbol) {
        if (choosenNumber < 0 || choosenNumber > 9) {
            return false;
        }
        symbolArray[choosenNumber] = symbol;
        return true;
    }


    public Boolean checkWin(char symbol) {
        if (
                (symbolArray[1] == symbol && symbolArray[2] == symbol && symbolArray[3] == symbol) ||
                        (symbolArray[4] == symbol && symbolArray[5] == symbol && symbolArray[6] == symbol) ||
                        (symbolArray[7] == symbol && symbolArray[8] == symbol && symbolArray[9] == symbol) ||
                        (symbolArray[3] == symbol && symbolArray[6] == symbol && symbolArray[9] == symbol) ||
                        (symbolArray[2] == symbol && symbolArray[5] == symbol && symbolArray[8] == symbol) ||
                        (symbolArray[1] == symbol && symbolArray[4] == symbol && symbolArray[7] == symbol) ||
                        (symbolArray[1] == symbol && symbolArray[5] == symbol && symbolArray[9] == symbol) ||
                        (symbolArray[3] == symbol && symbolArray[5] == symbol && symbolArray[7] == symbol)


        ) {
            return true;
        }
        return false;
    }

    public Boolean isFull() {
        for (int i = 1; i <= 9; i++) {
            if ('-' == symbolArray[i]) {
                return false;
            }
        }
        return true;

    }




}
