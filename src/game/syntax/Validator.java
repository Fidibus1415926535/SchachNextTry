package game.syntax;
//singleton class

import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Validator{

    private static Validator instance = null;


    private Validator(){};

    public static synchronized Validator getInstance(){
        if (instance == null) instance = new Validator();
        return instance;
    }


    public boolean validateInputString(String userInput){
        //String pieceChars = "KQRBNP";
        if (userInput.equals("O-O-O") || userInput.equals("O-O")) return true;
        String boardLetters = "abcdefgh";
        String boardNumbers = "12345678";
        //Format: b1-c3
        if (userInput.length() == 5 
        && boardLetters.indexOf(userInput.charAt(0)) != -1
        && boardNumbers.indexOf(userInput.charAt(1)) != -1
        && userInput.charAt(2) == '-'
        && boardLetters.indexOf(userInput.charAt(3)) != -1
        && boardNumbers.indexOf(userInput.charAt(4)) != -1){
            return true;
        }
        return false;
    }

    public Move getMatchingMove(ArrayList<Move> moves, Move userMove) throws NoValidMoveFoundException{
        for (Move move : moves) {
            if (move.oldCoord.equals(userMove.oldCoord)
            && move.newCoord.equals(userMove.newCoord)){
                return move;
            }
        }
        throw new NoValidMoveFoundException();
    }

    public boolean pointOnBoard(Point p){
        return !(p.x > 7 || p.x < 0 || p.y > 7 || p.y < 0);
    }

}