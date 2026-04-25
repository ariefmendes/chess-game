package view;

import chess.model.*;

import javax.swing.*;
import java.awt.*;

public class ChessGUI {

    private static GameController controller;
    private static JButton[][] btn = new JButton[8][8];

    private static int sr = -1, sc = -1;

    private static JLabel turnLabel;
    private static JLabel capW, capB;

    private static boolean[][] valid = new boolean[8][8];

    private static final Color LIGHT = new Color(240, 217, 181);
    private static final Color DARK  = new Color(181, 136, 99);
    private static final Color HIGHLIGHT = new Color(120, 200, 120);

    public static void main(String[] args) {

        Board board = new Board();
        controller = new GameController(board);

        JFrame f = new JFrame("Chess Game");
        f.setSize(600, 700);
        f.setLayout(new BorderLayout());
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel grid = new JPanel(new GridLayout(8,8));

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {

                JButton b = new JButton();

                b.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 20));
                b.setFocusPainted(false);
                b.setBorderPainted(false);
                b.setOpaque(true);

                btn[r][c] = b;

                int rr = r, cc = c;
                b.addActionListener(e -> click(rr, cc));

                grid.add(b);
            }
        }

        turnLabel = new JLabel("Giliran: PUTIH");
        capW = new JLabel("Putih mati: ");
        capB = new JLabel("Hitam mati: ");

        JPanel top = new JPanel(new GridLayout(3,1));
        top.add(capB);
        top.add(turnLabel);

        JPanel bottom = new JPanel();
        bottom.add(capW);

        f.add(top, BorderLayout.NORTH);
        f.add(grid, BorderLayout.CENTER);
        f.add(bottom, BorderLayout.SOUTH);

        updateBoard();
        f.setVisible(true);
    }

    static void click(int r, int c) {

        Board b = controller.getBoard();
        Piece clicked = b.getPiece(r, c);

        if (sr == -1) {

            if (clicked == null) return;
            if (clicked.isWhite() != controller.isWhiteTurn()) return;

            sr = r;
            sc = c;

            showMoves(r, c);
            return;
        }

        boolean ok = controller.move(sr, sc, r, c);

        sr = -1;
        sc = -1;

        clearMoves();
        updateBoard();

        if (ok) {

            boolean white = controller.isWhiteTurn();

            // 🔥 CHECK / CHECKMATE ALERT
            if (controller.isCheck(white)) {
                if (controller.isCheckmate(white)) {
                    JOptionPane.showMessageDialog(null,
                            (white ? "PUTIH" : "HITAM") + " KALAH (CHECKMATE)");
                } else {
                    JOptionPane.showMessageDialog(null,
                            (white ? "PUTIH" : "HITAM") + " DALAM CHECK!");
                }
            }

            turnLabel.setText(white ? "PUTIH" : "HITAM");
            updateCaptured();
        }
    }

    static void showMoves(int r, int c) {

        Board b = controller.getBoard();
        Piece p = b.getPiece(r, c);

        clearMoves();

        if (p == null) return;

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                if (p.isValidMove(i, j, b)) {
                    valid[i][j] = true;
                }
            }
        }

        updateBoard();
    }

    static void clearMoves() {
        for (int i = 0; i < 8; i++)
            for (int j = 0; j < 8; j++)
                valid[i][j] = false;
    }

    static void updateBoard() {

        Board b = controller.getBoard();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {

                JButton x = btn[r][c];
                Piece p = b.getPiece(r, c);

                x.setText(p == null ? "" : symbol(p));

                if ((r + c) % 2 == 0) x.setBackground(LIGHT);
                else x.setBackground(DARK);

                if (valid[r][c]) {
                    x.setBackground(HIGHLIGHT);
                }
            }
        }
    }

    static void updateCaptured() {

        String w = "Putih mati: ";
        for (Piece p : controller.getCapturedWhite())
            w += symbol(p) + " ";

        String b = "Hitam mati: ";
        for (Piece p : controller.getCapturedBlack())
            b += symbol(p) + " ";

        capW.setText(w);
        capB.setText(b);
    }

    static String symbol(Piece p) {

        if (p instanceof Pawn) return p.isWhite() ? "♙" : "♟";
        if (p instanceof Rook) return p.isWhite() ? "♖" : "♜";
        if (p instanceof Knight) return p.isWhite() ? "♘" : "♞";
        if (p instanceof Bishop) return p.isWhite() ? "♗" : "♝";
        if (p instanceof Queen) return p.isWhite() ? "♕" : "♛";
        if (p instanceof King) return p.isWhite() ? "♔" : "♚";

        return "";
    }
}