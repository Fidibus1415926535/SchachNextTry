package game;

import components.pieces.Piece;
import java.awt.Point;

public class Move{
    public Piece piece;
    public Point oldCoord;
    public Point newCoord;

    public Move(Piece piece, Point oldCoord, Point newCoord){
        this.piece = piece;
        this.oldCoord = oldCoord;
        this.newCoord = newCoord;
    }
}