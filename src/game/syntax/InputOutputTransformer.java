package game.syntax;
//singleton class

import game.Move;
import java.awt.Point;

public class InputOutputTransformer{

    private static InputOutputTransformer instance = null;
    private Validator validator;

    private InputOutputTransformer(){
        this.validator = Validator.getInstance();
    };

    public static synchronized InputOutputTransformer getInstance(){
        if (instance == null) instance = new InputOutputTransformer();
        return instance;
    }

    public Move convertToMove(String userInput) throws InvalidMoveSyntaxException{
        boolean validMove = validator.validateInputString(userInput);
        if (!validMove) throw new InvalidMoveSyntaxException();
        //expects b1-c3 format. if implement the other format as well
        //I have to convert the format to this standardized format before 
        Point oldCoord = extractCoord(userInput.substring(0, 2)); 
        Point newCoord = extractCoord(userInput.substring(3, 5));
        Move move = new Move(oldCoord, newCoord);
        return move;
    }

    public Point extractCoord(String s){
        Point p = new Point();
        p.x = s.charAt(0) - 'a';
        p.y = s.charAt(1) - '0' - 1;
        return p;
    }

    public String extractString(Point p){
        String s = "";
        s += (char) ('a' + p.x);
        s += (char) ('0' + p.y + 1);
        return s;
    }
}