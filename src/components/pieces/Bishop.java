package components.pieces;
import components.pieces.Piece;
import components.Color;

public class Bishop extends Piece{
    final static int BISHOP_BASE_VALUE = 3;

    public Bishop(Color color){
        super(color, BISHOP_BASE_VALUE);
    }    
}