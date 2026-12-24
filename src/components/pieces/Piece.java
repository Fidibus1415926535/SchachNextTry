package components.pieces;
import components.Color;
import java.awt.Point;
public class Piece{
    private Point coords;
    private Color color;    
    private int value; //maybe the value will be different from the base value
    private int baseValue; 
    
    public Piece(Color color, int baseValue){
        this.color = color;
        this.baseValue = baseValue;
        this.value = this.baseValue;
    }

    public Color getColor(){
        return this.color;
    }
}