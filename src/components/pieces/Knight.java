package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Knight extends Piece implements Movable{
    final static int KNIGHT_BASE_VALUE = 3;

    public Knight(Color color){
        super(color, KNIGHT_BASE_VALUE);
    }    
    public ArrayList<Move> getMoves(Board b, Point coords){
        ArrayList<Move> moves = new ArrayList<>();

        return moves;
    }
}