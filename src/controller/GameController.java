package chess.model;

import java.util.*;

public class GameController {

    private Board board;
    private boolean whiteTurn = true;

    private List<Piece> capWhite = new ArrayList<>();
    private List<Piece> capBlack = new ArrayList<>();

    public GameController(Board board) {
        this.board = board;
    }

    public Board getBoard() {
        return board;
    }

    public boolean isWhiteTurn() {
        return whiteTurn;
    }

    public List<Piece> getCapturedWhite() {
        return capWhite;
    }

    public List<Piece> getCapturedBlack() {
        return capBlack;
    }

    // =========================
    // MOVE
    // =========================
    public boolean move(int fr, int fc, int tr, int tc) {

        Piece p = board.getPiece(fr, fc);
        if (p == null) return false;
        if (p.isWhite() != whiteTurn) return false;

        if (!p.isValidMove(tr, tc, board)) return false;

        // simulate move (anti illegal self-check)
        Piece target = board.getPiece(tr, tc);

        board.setPiece(tr, tc, p);
        board.setPiece(fr, fc, null);

        boolean stillCheck = isCheck(p.isWhite());

        // undo kalau bikin diri sendiri check
        board.setPiece(fr, fc, p);
        board.setPiece(tr, tc, target);

        if (stillCheck) return false;

        // real move
        target = board.getPiece(tr, tc);

        if (target != null) {
            if (target.isWhite()) capWhite.add(target);
            else capBlack.add(target);
        }

        board.setPiece(tr, tc, p);
        board.setPiece(fr, fc, null);

        whiteTurn = !whiteTurn;
        return true;
    }

    // =========================
    // FIND KING
    // =========================
    private Piece findKing(boolean white) {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = board.getPiece(r, c);
                if (p instanceof King && p.isWhite() == white) {
                    return p;
                }
            }
        }
        return null;
    }

    // =========================
    // CHECK
    // =========================
    public boolean isCheck(boolean whiteKing) {

        Piece king = findKing(whiteKing);
        if (king == null) return false;

        int kr = king.getRow();
        int kc = king.getCol();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {

                Piece p = board.getPiece(r, c);

                if (p != null && p.isWhite() != whiteKing) {
                    if (p.isValidMove(kr, kc, board)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    // =========================
    // CHECKMATE
    // =========================
    public boolean isCheckmate(boolean whiteKing) {

        if (!isCheck(whiteKing)) return false;

        for (int fr = 0; fr < 8; fr++) {
            for (int fc = 0; fc < 8; fc++) {

                Piece p = board.getPiece(fr, fc);

                if (p == null || p.isWhite() != whiteKing) continue;

                for (int tr = 0; tr < 8; tr++) {
                    for (int tc = 0; tc < 8; tc++) {

                        if (!p.isValidMove(tr, tc, board)) continue;

                        Piece target = board.getPiece(tr, tc);

                        // simulate
                        board.setPiece(tr, tc, p);
                        board.setPiece(fr, fc, null);

                        boolean stillCheck = isCheck(whiteKing);

                        // undo
                        board.setPiece(fr, fc, p);
                        board.setPiece(tr, tc, target);

                        if (!stillCheck) {
                            return false; // masih ada jalan keluar
                        }
                    }
                }
            }
        }

        return true;
    }
}