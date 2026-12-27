package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Bishop extends Piece{
    final static int BISHOP_BASE_VALUE = 3;

    public Bishop(Color color){
        super(color, BISHOP_BASE_VALUE);
    }    
    @Override
    public ArrayList<Move> getMoves(Board board, Point coords){
        ArrayList<Move> moves = new ArrayList<>();

        return moves;
    }
}