package chess.pieces;

public class Knight extends Figure {
    public Knight() {
        super();
        setPieceName("Knight");
    }

    public Knight(String color, char col, int row) {
        super(color, col, row);
        setPieceName("Knight");
        setImagePath(color.equals("WHITE") ? "images/wn.png" : "images/bn.png");
    }

    // VERIFY IF PIECE CAN MOVE TO GIVEN POSITION BY FOLLOWING CHESS RULES
    @Override
    public boolean moveTo(char targetCol, int targetRow) {
        int dc = Math.abs(targetCol - getCol());
        int dr = Math.abs(targetRow - getRow());
        return (dc == 2 && dr == 1) || (dc == 1 && dr == 2);
    }

    @Override
    public String toString() {
        return color + " " + pieceName + " at " + col + row;
    }
}
