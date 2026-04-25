package chess.model;

public abstract class Piece {
    protected int row, col;
    protected boolean isWhite;

    public Piece(int row, int col, boolean isWhite) {
        this.row = row;
        this.col = col;
        this.isWhite = isWhite;
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public boolean isWhite() { return isWhite; }

    public void setPosition(int r, int c) {
        this.row = r;
        this.col = c;
    }

    public abstract boolean isValidMove(int r, int c, Board board);
}