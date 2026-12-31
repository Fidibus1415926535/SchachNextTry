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
        moves.addAll(getNormalMoves(board, currentPieceCoords));

        return moves;
    }

    private ArrayList<Move> getNormalMoves(Board board, Point currentPieceCoords){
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

    private ArrayList<Move> getCastlingMoves(Board board){
        ArrayList<Move> castlingMoves = new ArrayList<>();
        if (this.getColor() == Color.WHITE){
            Point a1 = new Point(0, 0);
            Point b1 = new Point(1, 0);
            Point c1 = new Point(2, 0);
            Point d1 = new Point(3, 0);
            Point e1 = new Point(4, 0);
            Point f1 = new Point(5, 0);
            Point g1 = new Point(6, 0);
            Point h1 = new Point(7, 0);
            if (board.getPieceAt(b1) == null //many castle conditions
            && board.getPieceAt(c1) == null
            && board.getPieceAt(d1) == null
            && board.getPieceAt(e1) instanceof King 
            && this.hasNotBeenMoved()
            && board.getPieceAt(a1) instanceof Rock
            && board.getPieceAt(a1).getColor() == Color.WHITE
            && !board.isFieldThreatened(c1)
            && !board.isFieldThreatened(d1)
            && !board.isFieldThreatened(e1)
            && board.getPieceAt(a1).hasNotBeenMoved()){
                castlingMoves.add(new Move(new Point(), new Point(), Movetype.CASTLINGLONG));
            }
            if (board.getPieceAt(f1) == null
            && board.getPieceAt(g1) == null
            && board.getPieceAt(e1) instanceof King 
            && this.hasNotBeenMoved()
            && board.getPieceAt(h1) instanceof Rock
            && board.getPieceAt(h1).getColor() == Color.WHITE
            && !board.isFieldThreatened(e1)
            && !board.isFieldThreatened(f1)
            && !board.isFieldThreatened(g1)
            && board.getPieceAt(h1).hasNotBeenMoved()){
                castlingMoves.add(new Move(new Point(), new Point(), Movetype.CASTLINGSHORT));
            }
        } else {
            Point a8 = new Point(0, 7);
            Point b8 = new Point(1, 7);
            Point c8 = new Point(2, 7);
            Point d8 = new Point(3, 7);
            Point e8 = new Point(4, 7);
            Point f8 = new Point(5, 7);
            Point g8 = new Point(6, 7);
            Point h8 = new Point(7, 7);
            if (board.getPieceAt(b8) == null
            && board.getPieceAt(c8) == null
            && board.getPieceAt(d8) == null
            && board.getPieceAt(e8) instanceof King 
            && this.hasNotBeenMoved()
            && board.getPieceAt(a8) instanceof Rock
            && board.getPieceAt(a8).getColor() == Color.BLACK
            && board.getPieceAt(a8).hasNotBeenMoved()){
                castlingMoves.add(new Move(new Point(), new Point(), Movetype.CASTLINGLONG));
            }
            if (board.getPieceAt(f8) == null
            && board.getPieceAt(g8) == null
            && board.getPieceAt(e8) instanceof King 
            && this.hasNotBeenMoved()
            && board.getPieceAt(h8) instanceof Rock
            && board.getPieceAt(h8).getColor() == Color.BLACK
            && board.getPieceAt(h8).hasNotBeenMoved()){
                castlingMoves.add(new Move(new Point(), new Point(), Movetype.CASTLINGSHORT));
            }
        }
        return castlingMoves;
    }
}