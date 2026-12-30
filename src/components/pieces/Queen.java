package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Arrays;

public class Queen extends Piece{
    final static int QUEEN_BASE_VALUE = 9;

    public Queen(Color color){
        super(color, QUEEN_BASE_VALUE);
    }    
    @Override
    public ArrayList<Move> getMoves(Board board, Point currentPieceCoords){

        ArrayList<Move> moves = new ArrayList<>();
        boolean[] directions = new boolean[8];
        Arrays.fill(directions, true);

        for (int i = 0; i < 8; i++){
            Point offsetCoords = new Point(currentPieceCoords);
            while (directions[i]){  
                switch (i) {
                    case 0 ->  {
                        offsetCoords.x += 1;
                        offsetCoords.y += 1;
                    }
                    case 1 ->  {
                        offsetCoords.x += 1;
                        offsetCoords.y -= 1;
                    }
                    case 2 ->  {
                        offsetCoords.x -= 1;
                        offsetCoords.y += 1;
                    }
                    case 3 -> {
                        offsetCoords.x -= 1;
                        offsetCoords.y -= 1;
                    }
                    case 4 ->  {
                        offsetCoords.y += 1;
                    }
                    case 5 ->  {
                        offsetCoords.y -= 1;
                    }
                    case 6 ->  {
                        offsetCoords.x += 1;
                    }
                    default -> offsetCoords.x -= 1;
                }
                if (!this.validator.pointOnBoard(offsetCoords)){
                    directions[i] = false;
                    continue;
                }
                Piece piece = board.getPieceAt(offsetCoords);
                if (piece == null) {
                    moves.add(new Move(currentPieceCoords, new Point(offsetCoords)));
                } else {
                    if (piece.getColor() != this.getColor()){
                        moves.add(new Move(currentPieceCoords, new Point(offsetCoords)));
                    }
                    if (piece.getColor() != Color.GHOST) directions[i] = false;
                }
            }
        }
        return moves;
    }
}