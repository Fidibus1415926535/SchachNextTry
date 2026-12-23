package components.pieces;
import components.pieces.Piece;
import components.Color;

public class Queen extends Piece{
    final static int PAWN_BASE_VALUE = 9;

    public Queen(Color color){
        super(color, PAWN_BASE_VALUE);
    }    
}