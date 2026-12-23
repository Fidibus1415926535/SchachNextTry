package components.pieces;
import components.pieces.Piece;
import components.Color;

public class Queen extends Piece{
    final static int QUEEN_BASE_VALUE = 9;

    public Queen(Color color){
        super(color, QUEEN_BASE_VALUE);
    }    
}