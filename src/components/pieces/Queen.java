package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Queen extends Piece implements Movable{
    final static int QUEEN_BASE_VALUE = 9;

    public Queen(Color color){
        super(color, QUEEN_BASE_VALUE);
    }    
    public ArrayList<Move> getMoves(Board b, Point coords){
        ArrayList<Move> moves = new ArrayList<>();

        return moves;
    }
}