package chess.pieces;

public class Bishop extends Figure {
    public Bishop() {
        super();
        setPieceName("Bishop");
    }

    public Bishop(String color, char col, int row) {
        super(color, col, row);
        setPieceName("Bishop");
        setImagePath(color.equals("WHITE") ? "images/wb.png" : "images/bb.png");
    }

    // VERIFY IF PIECE CAN MOVE TO GIVEN POSITION BY FOLLOWING CHESS RULES
    @Override
    public boolean moveTo(char targetCol, int targetRow) {
        int dc = Math.abs(targetCol - getCol());
        int dr = Math.abs(targetRow - getRow());
        return dc == dr;
    }

    @Override
    public String toString() {
        return color + " " + pieceName + " at " + col + row;
    }
}
