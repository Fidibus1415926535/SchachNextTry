package game;

import components.Board;
import components.pieces.Piece;
import java.awt.Point;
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

            System.out.println();
            this.board.printBoard();
            System.out.print("Enter your move >>> ");

            String userInput = sc.next(); //Format: Nb1-c3 or b1-c3

            try{
                Move move = convertToMove(userInput);
                board.applyMove(move);
            } catch (Exception e) {
                if (e instanceof InvalidMoveSyntaxException){
                    System.out.println("Invalid input: Expected format: a1-b2.");
                    continue;
                }
            }

        }
    }

    private Move convertToMove(String userInput) throws InvalidMoveSyntaxException{
        boolean validMove = validMove(userInput);
        if (!validMove) throw new InvalidMoveSyntaxException();
        //expects b1-c3 format. if implement the other format as well
        //I have to convert the format to this standardized format before 
        Point oldCoord = extractCoord(userInput.substring(0, 2)); 
        Point newCoord = extractCoord(userInput.substring(3, 5));
        Piece piece = this.board.getPieceAt(oldCoord); 
        Move move = new Move(piece, oldCoord, newCoord);

        return move;
    }

    private Point extractCoord(String s){
        Point p = new Point();
        p.x = s.charAt(0) - 'a';
        p.y = s.charAt(1) - '0' - 1;
        return p;
    }

    private boolean validMove(String userInput){
        String pieceChars = "KQRBNP";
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
}