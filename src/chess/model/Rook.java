package chess.model;

public class Rook extends Piece {

    public Rook(int row, int col, boolean isWhite) {
        super(row, col, isWhite);
    }

    @Override
    public boolean isValidMove(int newRow, int newCol, Board board) {

        if (row != newRow && col != newCol) return false;

        int rStep = Integer.compare(newRow, row);
        int cStep = Integer.compare(newCol, col);

        int r = row + rStep;
        int c = col + cStep;

        while (r != newRow || c != newCol) {
            if (board.getPiece(r, c) != null) return false;
            r += rStep;
            c += cStep;
        }

        return true;
    }
}