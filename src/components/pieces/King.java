package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class King extends Piece{
    final static int KING_BASE_VALUE = 100;

    public King(Color color){
        super(color, KING_BASE_VALUE);
    }    

    @Override
    public ArrayList<Move> getMoves(Board board, Point currentPieceCoords){

        ArrayList<Move> moves = new ArrayList<>();

        for (int i = 0; i < 8; i++){
        Point offsetCoords = new Point(currentPieceCoords);
            switch (i) {
                case 0 ->  {
                    offsetCoords.x += 1;
                }
                case 1 ->  {
                    offsetCoords.x -= 1;
                }
                case 2 ->  {
                    offsetCoords.y += 1;
                }
                case 3 -> {
                    offsetCoords.y -= 1;
                }
                case 4 ->  {
                    offsetCoords.x += 1;
                    offsetCoords.y += 1;
                }
                case 5 ->  {
                    offsetCoords.x += 1;
                    offsetCoords.y -= 1;
                }
                case 6 ->  {
                    offsetCoords.x -= 1;
                    offsetCoords.y += 1;
                }
                default -> {
                    offsetCoords.x -= 1;
                    offsetCoords.y -= 1;
                }
            }
            if (!this.validator.pointOnBoard(offsetCoords)){
                continue;
            } 
            Piece piece = board.getPieceAt(offsetCoords);
            if (piece == null) {
                moves.add(new Move(currentPieceCoords, offsetCoords));
            } else {
                if (piece.getColor() != this.getColor()){
                    moves.add(new Move(currentPieceCoords, offsetCoords));
                }
            }
        }
        return moves;
    }
}