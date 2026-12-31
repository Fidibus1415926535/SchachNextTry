package components;

import components.pieces.*;
import game.Move;
import game.Movetype;
import java.awt.Point;
import java.util.ArrayList;
import java.util.Scanner;

public class Board{
    private Piece [][] board = new Piece[8][8]; //first coord is x, second is y
    private Color currentTurnColor;
    private Scanner sc;
    
    public Board(Color color){
        this.currentTurnColor = color;
        this.sc = new Scanner(System.in);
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
        Piece[][] oldBoard = copyBoard(this.board);
        for (int i = moves.size() - 1; i >= 0; i--){
            Move current = moves.get(i);
            applyTestMove(current);
            if (isCurrentTurnKingThreatened()) moves.remove(i);
            this.board = copyBoard(oldBoard);
        }
        return moves;
    }

    private Piece[][] copyBoard(Piece[][] oldBoard) {
        Piece[][] copy = new Piece[8][8];
        for (int x = 0; x < 8; x++) {
            copy[x] = oldBoard[x].clone();
        }
    return copy;
}

    private ArrayList<Move> getThreateningMoves(Color color){
        ArrayList<Move> moves = new ArrayList<>();
        for (int i = 0; i < 8; i++){
            for (int j = 0; j < 8; j++){
                Point currentPoint = new Point(i, j);
                Piece currentPiece = getPieceAt(currentPoint);
                if (currentPiece == null) {
                    continue;
                }
                if (currentPiece.getColor() == color) {
                    moves.addAll(currentPiece.getThreateningMoves(this, currentPoint));
                }
            }
        }
        return moves;
    }

    public boolean isCurrentTurnKingThreatened(){
        Point p = getKingCoord(currentTurnColor);
        return isFieldThreatened(p);
    }

    private Point getKingCoord(Color color){
        for (int x = 0; x < 8; x++){
            for (int y = 0; y < 8; y++){
                Piece piece = getPieceAt(new Point(x, y));
                if (piece instanceof King && piece.getColor() == color){
                    return new Point(x, y);
                }
            }
        }
        return null;
    }

    public boolean isFieldThreatened(Point p){
        Color oppColor = getOppColor();
        ArrayList<Move> opponentMoves = getThreateningMoves(oppColor); 
        for (Move m : opponentMoves){
            if (m.newCoord.equals(p)) return true;
        }
        return false;
    }

    private Color getOppColor(){
        return currentTurnColor == Color.WHITE ? Color.BLACK : Color.WHITE;
    }

    public void applyMove(Move m){
        switch (m.movetype) {
            case Movetype.NORMAL -> handleNormalMove(m);
            case Movetype.CASTLINGLONG -> handleCastlingLongMove();
            case Movetype.CASTLINGSHORT -> handleCastlingShortMove();
            case Movetype.ENPASSANTE -> handleEnPassanteMove(m);
            case Movetype.ENPASSANTABLE -> handleEnPassantableMove(m);
            case Movetype.CONVERSION -> handleConversionMove(m);
        }
        checkForPassedPawns();
        toggleTurnColor();
    }

    private void applyTestMove(Move m){
        switch (m.movetype) {
            case Movetype.NORMAL -> handleNormalMove(m);
            case Movetype.CASTLINGLONG -> handleCastlingLongMove();
            case Movetype.CASTLINGSHORT -> handleCastlingShortMove();
            case Movetype.ENPASSANTE -> handleEnPassanteMove(m);
            case Movetype.ENPASSANTABLE -> handleEnPassantableMove(m);
            case Movetype.CONVERSION -> handleConversionMove(m);
        }
    }

    private void handleConversionMove(Move m){
        this.board[m.newCoord.x][m.newCoord.y] = m.conversionPiece;
        this.board[m.oldCoord.x][m.oldCoord.y] = null;
    }

    private void handleEnPassanteMove(Move m){
        Piece piece = getPieceAt(m.oldCoord);
        int yOffset = this.currentTurnColor == Color.WHITE? -1 : 1;
        this.board[m.newCoord.x][m.newCoord.y] = piece;
        this.board[m.newCoord.x][m.newCoord.y + yOffset] = null;
        this.board[m.oldCoord.x][m.oldCoord.y] = null;
    }

    private void handleEnPassantableMove(Move m){
        Piece piece = getPieceAt(m.oldCoord);
        int yOffset = this.currentTurnColor == Color.WHITE? -1 : 1;
        this.board[m.newCoord.x][m.newCoord.y] = piece;
        this.board[m.newCoord.x][m.newCoord.y + yOffset] = new EnPassanteFlag(Color.GHOST);
        this.board[m.oldCoord.x][m.oldCoord.y] = null;
    }

    private void handleNormalMove(Move m){
        Piece piece = getPieceAt(m.oldCoord);
        if (piece instanceof Rock || piece instanceof King){
            piece.notifyAboutMove();
        }
        this.board[m.newCoord.x][m.newCoord.y] = piece;
        this.board[m.oldCoord.x][m.oldCoord.y] = null;
    }

    private void handleCastlingShortMove(){
        if (currentTurnColor == Color.WHITE){
            Point e1 = new Point(4, 0);
            Point f1 = new Point(5, 0);
            Point g1 = new Point(6, 0);
            Point h1 = new Point(7, 0); 
            Piece rock = getPieceAt(h1);
            Piece king = getPieceAt(e1);
            this.board[g1.x][g1.y] = king;
            this.board[f1.x][f1.y] = rock;
            this.board[h1.x][h1.y] = null;
            this.board[e1.x][e1.y] = null;
        } else {
            Point e8 = new Point(4, 7);
            Point f8 = new Point(5, 7);
            Point g8 = new Point(6, 7);
            Point h8 = new Point(7, 7); 
            Piece rock = getPieceAt(h8);
            Piece king = getPieceAt(e8);
            this.board[g8.x][g8.y] = king;
            this.board[f8.x][f8.y] = rock;
            this.board[h8.x][h8.y] = null;
            this.board[e8.x][e8.y] = null;
        }
    }

    private void handleCastlingLongMove(){
        if (currentTurnColor == Color.WHITE){
            Point a1 = new Point(0, 0);
            Point e1 = new Point(4, 0);
            Point c1 = new Point(2, 0);
            Point d1 = new Point(3, 0); 
            Piece rock = getPieceAt(a1);
            Piece king = getPieceAt(e1);
            this.board[c1.x][c1.y] = king;
            this.board[d1.x][d1.y] = rock;
            this.board[a1.x][a1.y] = null;
            this.board[e1.x][e1.y] = null;
        } else {
            Point a8 = new Point(0, 7);
            Point e8 = new Point(4, 7);
            Point c8 = new Point(2, 7);
            Point d8 = new Point(3, 7); 
            Piece rock = getPieceAt(a8);
            Piece king = getPieceAt(e8);
            this.board[c8.x][c8.y] = king;
            this.board[d8.x][d8.y] = rock;
            this.board[a8.x][a8.y] = null;
            this.board[e8.x][e8.y] = null;
        }
    }

    private void checkForPassedPawns(){
        for (int i = 0; i < 8; i++){
            if (board[i][0] instanceof Pawn){
                Point p = new Point(i, 0);
                convertPassedPawn(p);
            }
            if (board[i][7] instanceof Pawn){
                Point p = new Point(i, 7);
                convertPassedPawn(p);
            }
        }
    }

    private void convertPassedPawn(Point p){
        System.out.print("UMWANDLUNG: Wähle eine Figur (Q/R/B/N) >>> ");
        char pieceChar = sc.next().toUpperCase().charAt(0);
        String pieceChars = "QRBN";
        while (pieceChars.indexOf(pieceChar) == -1){
            System.out.println();
            System.out.print("Please enter the piece you want to convert your pawn to >>>");
            pieceChar = sc.next().toUpperCase().charAt(0);
        }
        switch (pieceChar) {
            case 'Q' -> board[p.x][p.y] = new Queen(currentTurnColor);
            case 'R' -> board[p.x][p.y] = new Rock(currentTurnColor);
            case 'B' -> board[p.x][p.y] = new Bishop(currentTurnColor);
            case 'N' -> board[p.x][p.y] = new Knight(currentTurnColor);
        }
    }

    public void reduceFlagLife(){
        for (int i = 0; i < 8; i++){
            Piece potentialFlag = board[i][2];
            Piece potentialFlag2 = board[i][5]; //other side
            if (potentialFlag instanceof EnPassanteFlag ef){
                if (ef.decreaseLifeSpan()) board[i][2] = null;
            }
            if (potentialFlag2 instanceof EnPassanteFlag ef2){
                if (ef2.decreaseLifeSpan()) board[i][5] = null;
            }
        }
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
                //s += isFieldThreatened(new Point(x, y)) ? 'T' : ' ';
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
        this.board[4][4] = new Pawn(Color.BLACK);
    }
}