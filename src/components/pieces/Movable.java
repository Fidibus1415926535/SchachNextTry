package components.pieces;

import java.awt.Point;

public interface Movable{
    public void move(int x, int y);
    public Point getCoords();
    //public getCaptured(); maybe idk yet
}