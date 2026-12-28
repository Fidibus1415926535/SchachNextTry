package components.pieces;
import components.Board;
import components.Color;
import game.Move;
import game.Movetype;
import java.awt.Point;
import java.util.ArrayList;

public class King extends Piece{
    final static int KING_BASE_VALUE = 100;
    private boolean unmoved;

    public King(Color color){
        super(color, KING_BASE_VALUE);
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

        moves.addAll(getCastlingMoves(board));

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

    private ArrayList<Move> getCastlingMoves(Board board){
        ArrayList<Move> castlingMoves = new ArrayList<>();
        if (this.getColor() == Color.WHITE){
            Point a1 = new Point(0, 0);
            Point b1 = new Point(1, 0);//ich will nicht extra hierfür den ioc konsultieren
            Point c1 = new Point(2, 0);
            Point d1 = new Point(3, 0);
            if (board.getPieceAt(b1) == null
            && board.getPieceAt(c1) == null
            && board.getPieceAt(d1) == null
            && this.hasNotBeenMoved()
            && board.getPieceAt(a1) instanceof Rock
            && board.getPieceAt(a1).hasNotBeenMoved()){
                castlingMoves.add(new Move(new Point(), new Point(), Movetype.CASTLINGLONG));
            }
        }
        return castlingMoves;
    }
}