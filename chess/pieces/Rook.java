package chess.pieces;

public class Rook extends Figure {
    public Rook() {
        super();
        setPieceName("Rook");
    }

    public Rook(String color, char col, int row) {
        super(color, col, row);
        setPieceName("Rook");
        setImagePath(color.equals("WHITE") ? "images/wr.png" : "images/br.png");
    }

    // VERIFY IF PIECE CAN MOVE TO GIVEN POSITION BY FOLLOWING CHESS RULES
    @Override
    public boolean moveTo(char targetCol, int targetRow) {
        int dc = Math.abs(targetCol - getCol());
        int dr = Math.abs(targetRow - getRow());
        return dc == 0 || dr == 0;
    }

    @Override
    public String toString() {
        return color + " " + pieceName + " at " + col + row;
    }
}
