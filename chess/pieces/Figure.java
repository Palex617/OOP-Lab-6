package chess.pieces;
import chess.interfaces.IntFigure;

public abstract class Figure implements IntFigure {
    protected String pieceName;
    public String color;
    public char col; 
    public int row;
    public String imagePath;

    public Figure() {
        this.color = "";
        this.col = '0';
        this.row = 0;
    }

    public Figure(String color, char col, int row) {
        this.color = color;
        this.col = col;
        this.row = row;
    }

    // GETTERS
    public String getPieceName() {return pieceName;}
    public String getColor() {return color;}
    public char getCol() {return col;}
    public int getRow() {return row;}
    public String getImagePath() {return imagePath;}

    // SETTERS
    public void setPieceName(String pieceName) {this.pieceName = pieceName;}
    public void setCol(char col) {this.col = col;}
    public void setRow(int row) {this.row = row;}
    public void setImagePath(String imagePath) {this.imagePath = imagePath;}

    public abstract String toString();
}
