import chess.interfaces.IntChessBoard;

public class Chessboard implements IntChessBoard {
    int MAX_ROW = 8;
    int MIN_ROW = 1;
    public enum COLUMNS {
        A, B, C, D, E, F, G, H;
    }

    /* public Chessboard() {
        sizeCol = 8;
        sizeRow = 8;
    } */

    public static boolean isWithinCOLUMNS(char col) {
        for (COLUMNS column : COLUMNS.values()) {
            if (column.name().charAt(0) == col) return true;
        }
        return false;
    }

    public boolean verifyCoordinate(char col, int row) {
        if (isWithinCOLUMNS(col) && MIN_ROW <= row && row <= MAX_ROW) return true;
        else return false;
    }
}
