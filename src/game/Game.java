package game;

import components.Board;
import components.Color;
import game.syntax.InputOutputTransformer;
import game.syntax.InvalidMoveSyntaxException;
import game.syntax.NoValidMoveFoundException;
import game.syntax.Validator;
import java.util.ArrayList;
import java.util.Scanner;

public class Game{
    private Board board;
    private ArrayList<Move> moveHistory;
    private boolean gameRunning = true; 
    private Scanner sc;
    
    private Validator validator;
    private InputOutputTransformer iot;

    public Game(){
        this.sc = new Scanner(System.in);
        this.board = new Board(Color.WHITE);
        this.moveHistory = new ArrayList<>();
        this.validator = Validator.getInstance();
        this.iot = InputOutputTransformer.getInstance();
        runGame();
    }

    private void runGame(){
        while (gameRunning){

            System.out.print(this.board);
            ArrayList<Move> moves = board.getMoves();
            System.out.println("MovesAnzahl: " + moves.size() + '\n');
            moves.forEach(System.out::println);
            System.out.println();
            
            System.out.print("Enter your move >>> ");
            String userInput = sc.next(); //Format: Nb1-c3 or b1-c3

            try{
                Move move = iot.convertToMove(userInput);
                Move validMove = validator.getMatchingMove(moves, move);
                board.applyMove(validMove);
                board.reduceFlagLife();
            } catch (Exception e) {
                if (e instanceof InvalidMoveSyntaxException){
                    System.out.println("Invalid input: Expected format: a1-b2.");
                    continue;
                }
                if (e instanceof NoValidMoveFoundException){
                    System.out.println("Invalid Input: Could not find matching valid move");
                    continue;
                }
            }
        }
    }

}