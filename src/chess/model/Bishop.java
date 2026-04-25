package chess.model;

public class Bishop extends Piece {

    public Bishop(int row, int col, boolean isWhite) {
        super(row, col, isWhite);
    }

    @Override
    public boolean isValidMove(int newRow, int newCol, Board board) {

        if (Math.abs(newRow - row) != Math.abs(newCol - col)) return false;

        int rStep = Integer.compare(newRow, row);
        int cStep = Integer.compare(newCol, col);

        int r = row + rStep;
        int c = col + cStep;

        while (r != newRow) {
            if (board.getPiece(r, c) != null) return false;
            r += rStep;
            c += cStep;
        }

        return true;
    }
}