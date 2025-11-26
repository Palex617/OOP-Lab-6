package chess.pieces;

public class King extends Queen {
    public King() {
        super();
        setPieceName("King");
    }

    public King(String color, char col, int row) {
        super(color, col, row);
        setPieceName("King");
        setImagePath(color.equals("WHITE") ? "images/wk.png" : "images/bk.png");
    }

    // VERIFY IF PIECE CAN MOVE TO GIVEN POSITION BY FOLLOWING CHESS RULES
    @Override
    public boolean moveTo(char targetCol, int targetRow) {
        int dc = Math.abs(targetCol - getCol());
        int dr = Math.abs(targetRow - getRow());
        return super.moveTo(targetCol, targetRow) && (dc <= 1 && dr <= 1);
    }
}
