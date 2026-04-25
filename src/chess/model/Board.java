package chess.model;

public class Board {

    private Piece[][] board = new Piece[8][8];

    public Board() {
        init();
    }

    public Piece getPiece(int r, int c) {
        return board[r][c];
    }

    public void setPiece(int r, int c, Piece p) {
        board[r][c] = p;
        if (p != null) p.setPosition(r, c);
    }

    private void init() {

        for (int c = 0; c < 8; c++) {
            board[1][c] = new Pawn(1, c, false);
            board[6][c] = new Pawn(6, c, true);
        }

        board[0][0] = new Rook(0,0,false);
        board[0][7] = new Rook(0,7,false);
        board[7][0] = new Rook(7,0,true);
        board[7][7] = new Rook(7,7,true);

        board[0][1] = new Knight(0,1,false);
        board[0][6] = new Knight(0,6,false);
        board[7][1] = new Knight(7,1,true);
        board[7][6] = new Knight(7,6,true);

        board[0][2] = new Bishop(0,2,false);
        board[0][5] = new Bishop(0,5,false);
        board[7][2] = new Bishop(7,2,true);
        board[7][5] = new Bishop(7,5,true);

        board[0][3] = new Queen(0,3,false);
        board[7][3] = new Queen(7,3,true);

        board[0][4] = new King(0,4,false);
        board[7][4] = new King(7,4,true);
    }
}