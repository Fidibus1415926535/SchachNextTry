package components.pieces;
import components.pieces.Piece;
import components.Color;

public class Knight extends Piece{
    final static int KNIGHT_BASE_VALUE = 3;

    public Knight(Color color){
        super(color, KNIGHT_BASE_VALUE);
    }    
}