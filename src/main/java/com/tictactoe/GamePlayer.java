package com.tictactoe;

public class GamePlayer {

    private String  playername;
    private char symbol;

    public GamePlayer(String playername, char symbol){
        this.playername=playername;
        this.symbol=symbol;

    }
    public String getName(){
        return playername ;
    }

    public char getSymbol(){
        return symbol;
    }


}