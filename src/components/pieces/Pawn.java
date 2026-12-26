package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Pawn extends Piece implements Movable{
    final static int PAWN_BASE_VALUE = 1;

    public Pawn(Color color){
        super(color, PAWN_BASE_VALUE);
    }    
    public ArrayList<Move> getMoves(Board b, Point coords){
        ArrayList<Move> moves = new ArrayList<>();

        return moves;
    }
}