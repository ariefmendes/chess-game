package chess.model;

public class Knight extends Piece {

    public Knight(int row, int col, boolean isWhite) {
        super(row, col, isWhite);
    }

    @Override
    public boolean isValidMove(int newRow, int newCol, Board board) {
        int dr = Math.abs(newRow - row);
        int dc = Math.abs(newCol - col);

        return (dr == 2 && dc == 1) || (dr == 1 && dc == 2);
    }
}