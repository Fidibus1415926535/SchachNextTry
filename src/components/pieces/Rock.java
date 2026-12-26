package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Rock extends Piece implements Movable{
    final static int ROCK_BASE_VALUE = 5;

    public Rock(Color color){
        super(color, ROCK_BASE_VALUE);
    }  

    public ArrayList<Move> getMoves(Board board, Point currentPieceCoords){

        ArrayList<Move> moves = new ArrayList<>();
        boolean[] directions = new boolean[4];
        Point offsetCoords = new Point(currentPieceCoords);

        for (int i = 0; i < 4; i++){

            while (directions[i]){

                switch (i) {
                    case 0: {
                        offsetCoords.y += 1;
                        break;
                    }
                    case 1: {
                        offsetCoords.y -= 1;
                        break;
                    }
                    case 2: {
                        offsetCoords.x += 1;
                        break;
                    } 
                    default: offsetCoords.x -= 1;
                        break;
                }

                if (!board.pointOnBoard(offsetCoords)){
                    directions[i] = false;
                    continue;
                }
                Piece piece = board.getPieceAt(offsetCoords);
                if (piece == null) {
                    moves.add(new Move(currentPieceCoords, offsetCoords));
                } else {
                    if (piece.getColor() != this.getColor()){
                        moves.add(new Move(currentPieceCoords, offsetCoords));
                    }
                    directions[i] = false;
                }
            }
        }
        
        return moves;
    }
}