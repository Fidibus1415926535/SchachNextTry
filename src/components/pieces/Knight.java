package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Knight extends Piece{
    final static int KNIGHT_BASE_VALUE = 3;

    public Knight(Color color){
        super(color, KNIGHT_BASE_VALUE);
    }  

    @Override
    public ArrayList<Move> getMoves(Board board, Point currentPieceCoords){

        ArrayList<Move> moves = new ArrayList<>();

        for (int i = 0; i < 8; i++){
        Point offsetCoords = new Point(currentPieceCoords);
            switch (i) {
                case 0 ->  {
                    offsetCoords.x += 2;
                    offsetCoords.y += 1;
                }
                case 1 ->  {
                    offsetCoords.x += 2;
                    offsetCoords.y -= 1;
                }
                case 2 ->  {
                    offsetCoords.x -= 2;
                    offsetCoords.y += 1;
                }
                case 3 -> {
                    offsetCoords.x -= 2;
                    offsetCoords.y -= 1;
                }
                case 4 ->  {
                    offsetCoords.x += 1;
                    offsetCoords.y += 2;
                }
                case 5 ->  {
                    offsetCoords.x += 1;
                    offsetCoords.y -= 2;
                }
                case 6 ->  {
                    offsetCoords.x -= 1;
                    offsetCoords.y += 2;
                }
                default -> {
                    offsetCoords.x -= 1;
                    offsetCoords.y -= 2;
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