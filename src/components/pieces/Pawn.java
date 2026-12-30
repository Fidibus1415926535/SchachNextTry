package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import game.Movetype;
import java.awt.Point;
import java.util.ArrayList;

public class Pawn extends Piece{

    final static int PAWN_BASE_VALUE = 1;

    public Pawn(Color color){
        super(color, PAWN_BASE_VALUE);
    }
     @Override
    public ArrayList<Move> getMoves(Board board, Point thisCoords){

        ArrayList<Move> moves = new ArrayList<>();

        for (int i = 0; i < 4; i++){
        Point offsetCoords = new Point(thisCoords);  
            if (this.getColor() == Color.WHITE){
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

            if (piece == null && i == 0){ //Case 2 vor
                int yOffset = this.getColor() == Color.WHITE ? 1 : -1;
                Point inBetweenPoint = new Point(thisCoords.x, thisCoords.y + yOffset);
                Piece inBetweenPiece = board.getPieceAt(inBetweenPoint);
                if (thisCoords.y == 6
                && this.getColor() == Color.BLACK
                && inBetweenPiece == null
                || 
                thisCoords.y == 1 
                && this.getColor() == Color.WHITE
                && inBetweenPiece == null)
                {
                    moves.add(new Move(thisCoords, new Point(offsetCoords), Movetype.ENPASSANTABLE));
                }

            } else if (piece == null && i == 1) { // Case 1 vor
                moves.add(new Move(thisCoords, new Point(offsetCoords)));

            } else { // Case schlagen
                if (piece != null && piece.getColor() != this.getColor() && (i == 2 || i == 3)){
                    if (piece.getColor() == Color.GHOST){
                        moves.add(new Move(thisCoords, new Point(offsetCoords), Movetype.ENPASSANTE));
                    } else {
                    moves.add(new Move(thisCoords, new Point(offsetCoords)));
                    }
                }
            }
        }
        
        return moves;
    }
}