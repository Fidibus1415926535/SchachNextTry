package game;

import java.awt.Point;

public class Move{
    public Point oldCoord;
    public Point newCoord;

    public Move(Point oldCoord, Point newCoord){
        this.oldCoord = oldCoord;
        this.newCoord = newCoord;
    }

    @Override
    public String toString(){
        return "Move: from(" + oldCoord.x + ", " + oldCoord.y + ") to (" + newCoord.x + ", " + newCoord.y + ")\n";
    }
}