package chess.pieces;

public class Queen extends Rook{
    public Queen() {
        super();
        setPieceName("Queen");
    }

    public Queen(String color, char col, int row) {
        super(color, col, row);
        setPieceName("Queen");
        setImagePath(color.equals("WHITE") ? "images/wq.png" : "images/bq.png");
    }

    // VERIFY IF PIECE CAN MOVE TO GIVEN POSITION BY FOLLOWING CHESS RULES
    @Override
    public boolean moveTo(char targetCol, int targetRow) {
        int dc = Math.abs(targetCol - getCol());
        int dr = Math.abs(targetRow - getRow());
        return super.moveTo(targetCol, targetRow) || (dc == dr);
    }
}
