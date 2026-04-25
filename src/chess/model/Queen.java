package chess.model;

public class Queen extends Piece {

    public Queen(int row, int col, boolean isWhite) {
        super(row, col, isWhite);
    }

    @Override
    public boolean isValidMove(int r, int c, Board board) {

        if (r == row && c == col) return false;

        // gerak rook + bishop (gabungan)
        if (r == row || c == col) {
            return true; // (nanti bisa kamu upgrade blocking)
        }

        if (Math.abs(r - row) == Math.abs(c - col)) {
            return true;
        }

        return false;
    }
}