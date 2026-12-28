package game;

import game.syntax.InputOutputTransformer;
import java.awt.Point;

public class Move{
    public Point oldCoord;
    public Point newCoord;
    public InputOutputTransformer iot;
    public Movetype movetype;

    public Move(Point oldCoord, Point newCoord){
        this.oldCoord = oldCoord;
        this.newCoord = newCoord;
        this.iot = InputOutputTransformer.getInstance();
        this.movetype = Movetype.NORMAL;
    }

    public Move(Point oldCoord, Point newCoord, Movetype movetype){
        this(oldCoord, newCoord);
        this.movetype = movetype;
    }

    @Override
    public String toString(){
        if (this.movetype == Movetype.CASTLINGLONG) return "Move: O-O-O";
        if (this.movetype == Movetype.CASTLINGSHORT) return "Move: O-O";
        String oldString = iot.extractString(oldCoord);
        String newString = iot.extractString(newCoord);
        return "Move: from " + oldString.charAt(0) + oldString.charAt(1) + " to " + newString.charAt(0) + newString.charAt(1);
    }
}