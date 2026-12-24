package game;

import components.Board;
import java.util.ArrayList;
import java.util.Scanner;

public class Game{
    private Board board;
    private ArrayList<Move> moveHistory;
    private boolean gameRunning = true; 
    private Scanner sc;

    public Game(){
        this.sc = new Scanner(System.in);
        this.board = new Board();
        this.moveHistory = new ArrayList<>();
        runGame();
    }

    private void runGame(){
        while (gameRunning){
            this.board.printBoard();
            String userInput = sc.next(); //Format: Nb1-c3 or b1-c3
            try{
                Move move = convertToMove(userInput);
            } catch (Exception e) {
                if (e instanceof InvalidMoveSyntaxException){
                    System.out.println("Invalid input: Expected format: Nb1-c3 or b1-c3 e.g.");
                    continue;
                }
            }
        }
    }

    private Move convertToMove(String userInput) throws InvalidMoveSyntaxException{
        boolean validMove = validMove(userInput);
        if (!validMove) throw new InvalidMoveSyntaxException();
        return null;
    }

    private boolean validMove(String userInput){
        String pieceChars = "KQRBNP";
        String boardLetters = "abcdefgh";
        String boardNumbers = "12345678";
        if (userInput.length() == 6){ //Format 1: Nb1-c3
            if (pieceChars.indexOf(userInput.charAt(0)) != -1
            && boardLetters.indexOf(userInput.charAt(1)) != -1
            && boardNumbers.indexOf(userInput.charAt(2)) != -1
            && userInput.charAt(3) == '-'
            && boardLetters.indexOf(userInput.charAt(4)) != -1
            && boardNumbers.indexOf(userInput.charAt(5)) != -1){
                return true;
            }
        }
        else if (userInput.length() == 5){ //Format 2: b1-c3
            if (boardLetters.indexOf(userInput.charAt(0)) != -1
            && boardNumbers.indexOf(userInput.charAt(1)) != -1
            && userInput.charAt(2) == '-'
            && boardLetters.indexOf(userInput.charAt(3)) != -1
            && boardNumbers.indexOf(userInput.charAt(4)) != -1){
                return true;
            }
        }
        return false;
    }
}