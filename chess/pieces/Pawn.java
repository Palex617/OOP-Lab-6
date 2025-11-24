package chess.pieces;

public class Pawn extends Figure {
    public Pawn() {
        super();
        setPieceName("Pawn");
    }

    public Pawn(String color, char col, int row) {
        super(color, col, row);
        setPieceName("Pawn");
        setImagePath(color.equals("WHITE") ? "images/wp.png" : "images/bp.png");
    }

    // VERIFY IF PIECE CAN MOVE TO GIVEN POSITION BY FOLLOWING CHESS RULES
    @Override
    public boolean moveTo(char targetCol, int targetRow) {
        int direction = getColor().equals("White") ? -1 : 1;
        int dc = Math.abs(targetCol - getCol());
        return dc == 0 && (targetRow - getRow()) == direction;
    }

    @Override
    public String toString() {
        return color + " " + pieceName + " at " + col + row;
    }
}
