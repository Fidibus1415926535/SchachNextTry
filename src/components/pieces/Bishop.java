package components.pieces;
import components.pieces.Piece;
import components.Color;

public class Bishop extends Piece{
    final static int PAWN_BASE_VALUE = 3;

    public Bishop(Color color){
        super(color, PAWN_BASE_VALUE);
    }    
}