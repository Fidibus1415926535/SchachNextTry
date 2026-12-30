package components.pieces;

import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class EnPassanteFlag extends Piece{

    final static int FLAG_BASE_VALUE = 0;
    private int lifeSpan;

    public EnPassanteFlag(Color color){
        super(color, FLAG_BASE_VALUE);
        this.lifeSpan = 2;
    }
    
    public boolean decreaseLifeSpan(){
        this.lifeSpan--;
        return (this.lifeSpan <= 0);
    }

    @Override
    public ArrayList<Move> getMoves(Board board, Point point){return null;}
}