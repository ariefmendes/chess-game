package ai;

import chess.model.*;
import java.util.*;

public class MinimaxAI {

    public Move getBestMove(Board board) {
        List<Move> moves = getAllMoves(board, false);
        return moves.isEmpty() ? null : moves.get(0);
    }

    private List<Move> getAllMoves(Board board, boolean white) {
        List<Move> moves = new ArrayList<>();

        for (int fr = 0; fr < 8; fr++) {
            for (int fc = 0; fc < 8; fc++) {
                Piece p = board.getPiece(fr, fc);

                if (p != null && p.isWhite() == white) {
                    for (int tr = 0; tr < 8; tr++) {
                        for (int tc = 0; tc < 8; tc++) {

                            if (p.isValidMove(tr, tc, board)) {
                                moves.add(new Move(fr, fc, tr, tc));
                            }
                        }
                    }
                }
            }
        }

        return moves;
    }
}