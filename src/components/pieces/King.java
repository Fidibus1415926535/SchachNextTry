package components.pieces;
import components.pieces.Piece;
import components.Color;

public class King extends Piece{
    final static int KING_BASE_VALUE = 100;

    public King(Color color){
        super(color, KING_BASE_VALUE);
    }    
}