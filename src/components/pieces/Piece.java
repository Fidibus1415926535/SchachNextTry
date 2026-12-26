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

    @Override
    public String toString(){
        if (this instanceof Pawn) return this.color == Color.white? "P" : "p";
        else if (this instanceof Bishop) return this.color == Color.white? "B" : "b";
        else if (this instanceof Knight) return this.color == Color.white? "N" : "n";
        else if (this instanceof Rock) return this.color == Color.white? "R" : "r";
        else if (this instanceof Queen) return this.color == Color.white? "Q" : "q";
        return this.color == Color.white? "K" : "k"; //default King
    }
}