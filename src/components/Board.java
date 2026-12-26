package components;

import components.pieces.*;
import game.Move;
import java.awt.Point;

public class Board{
    private Piece [][] board = new Piece[8][8]; //first coord is x, second is y
    private Color nextTurn;
    

    public Board(){
        initTestLineup();
    }

    public boolean pointOnBoard(Point p){
        return !(p.x > 7 || p.x < 0 || p.y > 7 || p.y < 0);
    }

    public void applyMove(Move m){
        Piece piece = getPieceAt(m.oldCoord);
        this.board[m.newCoord.x][m.newCoord.y] = piece;
        this.board[m.oldCoord.x][m.oldCoord.y] = null;
    }

    public Piece getPieceAt(Point p){
        return this.board[p.x][p.y];
    }

    @Override
    public String toString(){
        String s = "\n";
        for (int y = 7; y >= 0; y--){
            s += y + 1;
            s += '|';

            for (int x = 0; x < 8; x++){
                Piece piece = getPieceAt(new Point(x, y));
                s += (getPieceSymbol(piece));
                if (x < 7){
                    s += ' ';
                }
            }
            s += "|\n";
        }
        s += "  a b c d e f g h";
        s += '\n';
        return s;
    }

    private char getPieceSymbol(Piece piece){
        if (piece == null){
            return ' ';
        }
        char symbol = switch (piece){
            case Pawn p -> 'P';
            case Rock r -> 'R';
            case Knight n -> 'N';
            case Bishop b -> 'B';
            case Queen q -> 'Q';
            case King k -> 'K';
            default -> '?';
        };
        return piece.getColor() == Color.white ? symbol : Character.toLowerCase(symbol);
    }
    
    private void initStandartLineup(){
        for (int i = 0; i < 8; i++){
            this.board[i][1] = new Pawn(Color.white);
            this.board[i][6] = new Pawn(Color.black);
        }

        this.board[0][0] = new Rock(Color.white);
        this.board[1][0] = new Knight(Color.white);
        this.board[2][0] = new Bishop(Color.white);
        this.board[3][0] = new Queen(Color.white);
        this.board[4][0] = new King(Color.white);
        this.board[5][0] = new Bishop(Color.white);
        this.board[6][0] = new Knight(Color.white);
        this.board[7][0] = new Rock(Color.white);

        this.board[0][7] = new Rock(Color.black);
        this.board[1][7] = new Knight(Color.black);
        this.board[2][7] = new Bishop(Color.black);
        this.board[3][7] = new Queen(Color.black);
        this.board[4][7] = new King(Color.black);
        this.board[5][7] = new Bishop(Color.black);
        this.board[6][7] = new Knight(Color.black);
        this.board[7][7] = new Rock(Color.black);
    }

    private void initTestLineup(){
        this.board[4][4] = new Rock(Color.white);
    }
}