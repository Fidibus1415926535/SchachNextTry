package components.pieces;

import components.pieces.Piece;
import components.Color;

public class Pawn extends Piece{
    final static int PAWN_BASE_VALUE = 1;

    public Pawn(Color color){
        super(color, PAWN_BASE_VALUE);
    }    
}