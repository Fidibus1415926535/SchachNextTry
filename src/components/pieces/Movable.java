package components.pieces;

import components.Board;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public interface Movable{
    public ArrayList<Move> getMoves(Board b, Point coords);
}