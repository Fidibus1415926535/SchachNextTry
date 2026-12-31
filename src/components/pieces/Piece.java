package components.pieces;

import components.Board;
import components.Color;
import game.Move;
import game.syntax.Validator;
import java.awt.Point;
import java.util.ArrayList;

public abstract class Piece{
    private Color color;    
    private int value; //maybe the value will be different from the base value
    private int baseValue; 
    protected Validator validator;
    
    public Piece(Color color, int baseValue){
        this.color = color;
        this.baseValue = baseValue;
        this.value = this.baseValue;
        this.validator = Validator.getInstance();
    }

    public abstract ArrayList<Move> getMoves(Board board, Point coords);

    public ArrayList<Move> getThreateningMoves(Board board, Point coords){
        return getMoves(board, coords);
    }

    public Color getColor(){
        return this.color;
    }

    public void notifyAboutMove(){}
    public boolean hasNotBeenMoved(){return false;}

    @Override
    public String toString(){
        if (this instanceof Pawn) return this.color == Color.WHITE? "P" : "p";
        else if (this instanceof Bishop) return this.color == Color.WHITE? "B" : "b";
        else if (this instanceof Knight) return this.color == Color.WHITE? "N" : "n";
        else if (this instanceof Rock) return this.color == Color.WHITE? "R" : "r";
        else if (this instanceof Queen) return this.color == Color.WHITE? "Q" : "q";
        else if (this instanceof EnPassanteFlag) return " ";
        return this.color == Color.WHITE? "K" : "k"; //default King
    }
}