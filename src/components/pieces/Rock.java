package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Rock extends Piece{
    final static int ROCK_BASE_VALUE = 5;
    private boolean unmoved;

    public Rock(Color color){
        super(color, ROCK_BASE_VALUE);
        this.unmoved = true;
    }

    @Override
    public void notifyAboutMove(){
        this.unmoved = false;
    }

    @Override
    public boolean hasNotBeenMoved(){
        return this.unmoved;
    }

    @Override
    public ArrayList<Move> getMoves(Board board, Point currentPieceCoords){

        ArrayList<Move> moves = new ArrayList<>();
        boolean[] directions = {true, true, true, true};

        for (int i = 0; i < 4; i++){
            Point offsetCoords = new Point(currentPieceCoords);
            while (directions[i]){  
                switch (i) {
                    case 0 ->  {
                        offsetCoords.y += 1;
                    }
                    case 1 ->  {
                        offsetCoords.y -= 1;
                    }
                    case 2 ->  {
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