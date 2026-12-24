package game;

import components.Board;
import java.util.ArrayList;

public class Game{
    private Board board;
    private ArrayList<Move> moveHistory; 

    public Game(){
        this.board = new Board();
        this.moveHistory = new ArrayList<>();
    }
}