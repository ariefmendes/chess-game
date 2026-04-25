package chess.model;

public class Pawn extends Piece {

    public Pawn(int row, int col, boolean isWhite) {
        super(row, col, isWhite);
    }

    @Override
    public boolean isValidMove(int r, int c, Board board) {

        int dir = isWhite ? -1 : 1; // 🔥 putih naik, hitam turun

        // maju 1 kotak
        if (c == col && r == row + dir && board.getPiece(r, c) == null) {
            return true;
        }

        // maju 2 kotak dari posisi awal
        if (c == col &&
            ((isWhite && row == 6) || (!isWhite && row == 1)) &&
            r == row + 2 * dir &&
            board.getPiece(row + dir, c) == null &&
            board.getPiece(r, c) == null) {
            return true;
        }

        // makan diagonal
        if (Math.abs(c - col) == 1 && r == row + dir) {
            Piece target = board.getPiece(r, c);
            return target != null && target.isWhite() != isWhite;
        }

        return false;
    }
}