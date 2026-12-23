package components.pieces;
import components.pieces.Piece;
import components.Color;

public class Rock extends Piece{
    final static int PAWN_BASE_VALUE = 5;

    public Rock(Color color){
        super(color, PAWN_BASE_VALUE);
    }    
}