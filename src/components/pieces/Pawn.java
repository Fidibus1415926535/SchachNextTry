package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Pawn extends Piece{
    final static int PAWN_BASE_VALUE = 1;

    public Pawn(Color color){
        super(color, PAWN_BASE_VALUE);
    }
     @Override
    public ArrayList<Move> getMoves(Board board, Point currentPieceCoords){

        ArrayList<Move> moves = new ArrayList<>();

        for (int i = 0; i < 4; i++){
        Point offsetCoords = new Point(currentPieceCoords);  
            if (this.getColor() == Color.white){
                switch (i) {
                    case 0 ->  {
                        offsetCoords.y += 2;
                    }
                    case 1 ->  {
                        offsetCoords.y += 1;
                    }
                    case 2 ->  {
                        offsetCoords.x += 1;
                        offsetCoords.y += 1;
                    }
                    default -> {
                        offsetCoords.x -= 1;
                        offsetCoords.y += 1;
                    }
                }
            } else {
                switch (i) {
                    case 0 ->  {
                        offsetCoords.y -= 2;
                    }
                    case 1 ->  {
                        offsetCoords.y -= 1;
                    }
                    case 2 ->  {
                        offsetCoords.x += 1;
                        offsetCoords.y -= 1;
                    }
                    default -> {
                        offsetCoords.x -= 1;
                        offsetCoords.y -= 1;
                    }
                } 
            }

            if (!this.validator.pointOnBoard(offsetCoords)){
                continue;
            }
            Piece piece = board.getPieceAt(offsetCoords);
            if (piece == null && i == 0){
                if ((currentPieceCoords.y == 6 && this.getColor() == Color.black)
                || (currentPieceCoords.y == 1 && this.getColor() == Color.white)){
                    moves.add(new Move(currentPieceCoords, new Point(offsetCoords)));
                }
            } else if (piece == null && i == 1) {
                moves.add(new Move(currentPieceCoords, new Point(offsetCoords)));
            } else {
                if (piece != null && piece.getColor() != this.getColor() && (i == 2 || i == 3)){
                    moves.add(new Move(currentPieceCoords, new Point(offsetCoords)));
                }
            }
        }
        
        return moves;
    }
}