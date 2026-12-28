package components;

import components.pieces.*;
import game.Move;
import java.awt.Point;
import java.util.ArrayList;

public class Board{
    private Piece [][] board = new Piece[8][8]; //first coord is x, second is y
    private Color currentTurnColor;
    

    public Board(Color color){
        this.currentTurnColor = color;
        initStandartLineup();
    }

    public ArrayList<Move> getMoves(){
        ArrayList<Move> moves = new ArrayList<>();
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                Point currentPoint = new Point(i, j);
                Piece currentPiece = getPieceAt(currentPoint);
                if (currentPiece == null) {
                    continue;
                }
                if (currentPiece.getColor() == currentTurnColor) {
                    moves.addAll(currentPiece.getMoves(this, currentPoint));
                }
            }
        }
        return moves;
    }

    public void applyMove(Move m){
        Piece piece = getPieceAt(m.oldCoord);
        if (piece instanceof Rock || piece instanceof King){
            piece.notifyAboutMove();
        }
        this.board[m.newCoord.x][m.newCoord.y] = piece;
        this.board[m.oldCoord.x][m.oldCoord.y] = null;
        
        toggleTurnColor();
    }

    public Piece getPieceAt(Point p){
        return this.board[p.x][p.y];
    }

    @Override
    public String toString(){
        String s = "\n   a b c d e f g h\n\n";
        for (int y = 7; y >= 0; y--){
            s += y + 1;
            s += ' ';
            for (int x = 0; x < 8; x++){
                Piece piece = getPieceAt(new Point(x, y));
                s+= " ";
                s += (piece != null) ? piece.toString() : ' ';
            }
            s += "  ";
            s += y + 1;
            s += '\n';
        }
        s += "\n   a b c d e f g h\n\n";
        return s;
    }

    private void initStandartLineup(){
        for (int i = 0; i < 8; i++){
            this.board[i][1] = new Pawn(Color.WHITE);
            this.board[i][6] = new Pawn(Color.BLACK);
        }

        this.board[0][0] = new Rock(Color.WHITE);
        this.board[1][0] = new Knight(Color.WHITE);
        this.board[2][0] = new Bishop(Color.WHITE);
        this.board[3][0] = new Queen(Color.WHITE);
        this.board[4][0] = new King(Color.WHITE);
        this.board[5][0] = new Bishop(Color.WHITE);
        this.board[6][0] = new Knight(Color.WHITE);
        this.board[7][0] = new Rock(Color.WHITE);

        this.board[0][7] = new Rock(Color.BLACK);
        this.board[1][7] = new Knight(Color.BLACK);
        this.board[2][7] = new Bishop(Color.BLACK);
        this.board[3][7] = new Queen(Color.BLACK);
        this.board[4][7] = new King(Color.BLACK);
        this.board[5][7] = new Bishop(Color.BLACK);
        this.board[6][7] = new Knight(Color.BLACK);
        this.board[7][7] = new Rock(Color.BLACK);
    }

    private void toggleTurnColor(){
        if (this.currentTurnColor == Color.WHITE) this.currentTurnColor = Color.BLACK;
        else this.currentTurnColor = Color.WHITE;
    }

    private void initTestLineup(){
        this.board[4][6] = new Pawn(Color.BLACK);
        this.board[5][5] = new Queen(Color.WHITE);
        this.board[3][5] = new Queen(Color.BLACK);
    }
}