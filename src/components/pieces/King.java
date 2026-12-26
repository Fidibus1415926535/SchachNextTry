package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class King extends Piece implements Movable{
    final static int KING_BASE_VALUE = 100;

    public King(Color color){
        super(color, KING_BASE_VALUE);
    }    
    public ArrayList<Move> getMoves(Board b, Point coords){
        ArrayList<Move> moves = new ArrayList<>();

        return moves;
    }
}