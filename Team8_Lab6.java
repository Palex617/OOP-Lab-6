/* Lab 6: GUI, collections and Unit Testing
 * Authors: Alex Loya, Daniel Calderon Delgado, Jeliel Vidrio
 * Description: Program uses a collection and GUI.
 */

import java.util.*;
import java.util.List;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import chess.pieces.*;

public class Team8_Lab6 {
    public static void main(String[] args) {
        /* Lab 6 Project overview
         * 
         * If not, the piece keeps its position and an error message is displayed. 
         * 
         * 
         * 
         * Constraints
         * Note for moving chess pieces. The logic to ask user to move one piece at a time is similar to Lab 2 so you cannot use the logic to move pieces used in lab 4.
         * 
         * 
         */
        Scanner input = new Scanner(System.in);
        //HashSet
        Set<String> pieceSet = new HashSet<String>();
        
        // MODIFY CODE FOR ERROR HANDLING, USER INPUT HANDLING
        Figure[] pieces = new Figure[12];
        pieces[0] = new Pawn("WHITE", 'F', 2);
        pieces[1] = new Rook("WHITE", 'A', 1);
        pieces[2] = new Knight("WHITE", 'B', 1);
        pieces[3] = new Bishop("WHITE", 'C', 1);
        pieces[4] = new King("WHITE", 'D', 1);
        pieces[5] = new Queen("WHITE", 'E', 1);
        pieces[6] = new Pawn("BLACK", 'F', 7);
        pieces[7] = new Rook("BLACK", 'A', 8);
        pieces[8] = new Knight("BLACK", 'B', 8);
        pieces[9] = new Bishop("BLACK", 'C', 8);
        pieces[10] = new King("BLACK", 'E', 8);
        pieces[11] = new Queen("BLACK", 'D', 8);
        
        
        /*List<String> chessTypes = Arrays.asList("PAWN", "ROOK", "KNIGHT", "BISHOP", "QUEEN", "KING");
        System.out.println("Please enter your six pieces.");
        for (int i = 0; i < 6; i++) {
            System.out.println("\nPiece #" + (i+1) + ": ");
            String piece;
            while (true) {
                try {
                    System.out.println("Please select a chess piece: PAWN, ROOK, KNIGHT, BISHOP, QUEEN, and KING");
                    //List<String> chessTypes = Arrays.asList("PAWN", "ROOK", "KNIGHT", "BISHOP", "QUEEN", "KING");
                    piece = input.nextLine().toUpperCase();
                    if (chessTypes.contains(piece)) {break;}
                    else {throw new InvalidPieceNameException("Invalid type. Please try again.");}
                } catch (InvalidPieceNameException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
            }
            String color;
            while (true) {
                try {
                    System.out.println("Please select a color: WHITE, BLACK");
                    color = input.nextLine().toUpperCase();
                    if (!color.equals("WHITE") && !color.equals("BLACK")) {
                        throw new InvalidPieceColorException("Invalid color. Please try again");
                    }
                    break;
                } catch (InvalidPieceColorException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
            }
            char column;
            while (true) {
                try {              
                    System.out.println("Please select column: A-H");
                    column = input.nextLine().toUpperCase().charAt(0);
                    if (column < 'A' || column > 'H') {
                        throw new InvalidColumnException("Invalid column. Please try again with A-H");
                    }
                    break;
                } catch (InvalidColumnException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
            }
            int row;
            while (true) {
                try {              
                    System.out.println("Please select row: 1-8");
                    row = input.nextInt();
                    input.nextLine();
                    if (row < 1 || row > 8) {
                        throw new InvalidRowException("Invalid row. Please try again from 1-8");
                    }
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Invalid row. Please try again with an integer");
                    input.next();
                    continue;
                } catch (InvalidRowException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
            }
            switch (piece) {
                case "PAWN":
                    pieces[i] = new Pawn(color, column, row);
                    break;
                case "ROOK":
                    pieces[i] = new Rook(color, column, row);
                    break;
                case "KNIGHT":
                    pieces[i] = new Knight(color, column, row); 
                    break;
                case "BISHOP":
                    pieces[i] = new Bishop(color, column, row);
                    break;
                case "QUEEN":
                    pieces[i] = new Queen(color, column, row);
                    break;
                case "KING":
                    pieces[i] = new King(color, column, row);
                    break;
                default:
                    break;
            }
        }
        System.out.print("\n");*/

        // Initialize frame
        JFrame frame = new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);

        // Specify which cells
        JPanel boardContinerPanel = new JPanel(new GridLayout(8,8)); // Panel will contain a 8x8 grid of something
        JPanel [][] boardCells = new JPanel[8][8];

        Color white = new Color(235, 236, 208); // Beige???
        Color black = new Color(115, 149, 82); // Dark green
        Color lightred = new Color(235, 125, 106);
        Color darkred = new Color(211, 108, 80);

        // Creating and refactoring the label positioning used on the side of the board for rows and columns
        GridBagConstraints gbc = new GridBagConstraints(); 
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                // Creating checkerboard pattern for the chessboard
                JPanel boardCell = new JPanel(new GridBagLayout());
                boolean isWhite = (row + col) % 2 == 0;
                boardCell.setBackground(isWhite ? white : black);

                // Creating labels for certain cells
                if (row == 7) {
                    JLabel label = new JLabel(String.valueOf((char)('A' + col)));
                    label.setForeground(isWhite ? black : white); // Reversed colored text
                    label.setFont(label.getFont().deriveFont(16f)); // Font size
                    gbc.insets = new Insets(0, 0, 4, 6); // Text padding
                    gbc.anchor = GridBagConstraints.SOUTHEAST;
                    boardCell.add(label, gbc);
                }
                if (col == 0) {
                    JLabel label = new JLabel(String.valueOf(8 - row));
                    label.setForeground(isWhite ? black : white); // Reversed colored text
                    label.setFont(label.getFont().deriveFont(16f)); // Font size
                    gbc.insets = new Insets(4, 4, 0, 0); // Text padding
                    gbc.anchor = GridBagConstraints.NORTHWEST;
                    boardCell.add(label, gbc);
                }

                // Save changes to board
                boardCells[row][col] = boardCell;
                boardContinerPanel.add(boardCell);

                // Variables needed else error: Local variable col is required to be final or effectively final based on its usage
                int clickedRow = row;
                int clickedCol = col;
                
                boardCell.addMouseListener(new MouseAdapter() {
                    public void mouseClicked(MouseEvent e) {
                        // Converting board's positions to chess positions. Example: row=7, col=0 -> col=A row=1

                        // First click
                        if (clickedSelectFrom.getText().equals("none")) {
                            colSelectGUI = clickedCol;
                            rowSelectGUI = clickedRow;
                            colSelect = (char) ('A' + clickedCol);
                            rowSelect = 8 - clickedRow;

                            // Check if clicked cell has chess piece to paint all legal moves
                            int fromLabelCount = (rowSelectGUI == 7 ? 1 : 0) + (colSelectGUI == 0 ? 1 : 0);
                            if (boardCells[rowSelectGUI][colSelectGUI].getComponentCount() > fromLabelCount) { 
                                Figure selectMoving = searchFigure(pieces, colSelect, rowSelect);

                                // if piece has been moved already, don't let the user select it again
                                if (pieceSet.contains(selectMoving.getColor() + " " + selectMoving.getPieceName())) {
                                    String message = "Piece has already been moved once!";
                                    System.out.println(message);
                                    JOptionPane.showMessageDialog(frame, message);
                                    clickedSelectFrom.setText("none");
                                    clickedMoveTo.setText("none");
                                    paintBoard(boardCells);
                                    return;
                                }
                                paintValidMoves(boardCells, selectMoving);
                            }
                            else {
                                String message = "No piece at current cell!";
                                System.out.println(message);
                                JOptionPane.showMessageDialog(frame, message);
                                clickedSelectFrom.setText("none");
                                clickedMoveTo.setText("none");
                                paintBoard(boardCells);
                                return;
                            }

                            // {p}aint clicked cell as red
                            boolean isWhiteSelect = (rowSelectGUI + colSelectGUI) % 2 == 0;
                            boardCells[rowSelectGUI][colSelectGUI].setBackground(isWhiteSelect ? lightred : darkred);
                            boardCells[rowSelectGUI][colSelectGUI].repaint();

                            clickedSelectFrom.setText(colSelect + "" + rowSelect); // Update control panel component
                            System.out.println("Clicked square: " + colSelect + rowSelect + ", " + clickedRow + ", " + clickedCol);
                        } 
                        
                        // Second click
                        else if (clickedMoveTo.getText().equals("none")) {
                            colMoveToGUI = clickedCol;
                            rowMoveToGUI = clickedRow;
                            colMoveTo = (char) ('A' + clickedCol);
                            rowMoveTo = 8 - clickedRow;

                            paintBoard(boardCells); // Paint all cells back to normal

                            // Paint both clicked cells as red
                            boolean isWhiteSelect = (rowSelectGUI + colSelectGUI) % 2 == 0;
                            boolean isWhiteMoveTo = (rowMoveToGUI + colMoveToGUI) % 2 == 0;
                            boardCells[rowSelectGUI][colSelectGUI].setBackground(isWhiteSelect ? lightred : darkred);
                            boardCells[rowSelectGUI][colSelectGUI].repaint();
                            boardCells[rowMoveToGUI][colMoveToGUI].setBackground(isWhiteMoveTo ? lightred : darkred);
                            boardCells[rowMoveToGUI][colMoveToGUI].repaint();
                            
                            clickedMoveTo.setText((char) ('A' + clickedCol) + "" + rowMoveTo); // Update control panel component
                            System.out.println("Clicked square: " + colMoveTo + rowMoveTo + ", " + clickedRow + ", " + clickedCol);
                        }
                    }
                });
            }
        }
        // Initial piece setup
        for (int i = 0; i < pieces.length; i++) {
            placeImage(boardCells, (8 - pieces[i].getRow()), (pieces[i].getCol() - 65), pieces[i].getImagePath());
        }

        // Control Panel w/ dropdowns and buttons
        JPanel controlPanel = new JPanel();

        // Buttons
        JButton movePieceButton = new JButton("Move Piece");
        JButton terminateButton = new JButton("Terminate");

        // Add components to control panel
        controlPanel.add(new JLabel("Select from:"));
        clickedSelectFrom = new JLabel("none");
        controlPanel.add(clickedSelectFrom);
        
        controlPanel.add(new JLabel("Move to:"));
        clickedMoveTo = new JLabel("none");
        controlPanel.add(clickedMoveTo);

        controlPanel.add(movePieceButton);
        controlPanel.add(terminateButton);

        frame.add(controlPanel, BorderLayout.SOUTH);
        frame.add(boardContinerPanel, BorderLayout.CENTER);

        // Add and define button listeners to control panel
        movePieceButton.addActionListener(e -> {
            // Check if cell is has a chess piece along with labels
            int fromLabelCount = (rowSelectGUI == 7 ? 1 : 0) + (colSelectGUI == 0 ? 1 : 0);
            int toLabelCount   = (rowMoveToGUI == 7 ? 1 : 0) + (colMoveToGUI == 0 ? 1 : 0);
            String message = "";
            if (colSelect == colMoveTo && rowSelect == rowMoveTo) { // Check if both positions are the same
                // Output message result
                message = "Cannot select the same place";
                System.out.println(message);
                JOptionPane.showMessageDialog(frame, message);

                // After button press, reset selection and highlighted cells
                clickedSelectFrom.setText("none");
                clickedMoveTo.setText("none");
                paintBoard(boardCells);
            } else if (!(boardCells[rowSelectGUI][colSelectGUI].getComponentCount() > fromLabelCount)) { // Check if initial position is empty
                // Output message result
                message = "Cannot select empty place at " + colSelect+ rowSelect;
                System.out.println(message);
                JOptionPane.showMessageDialog(frame, message);

                // After button press, reset selection and highlighted cells
                clickedSelectFrom.setText("none");
                clickedMoveTo.setText("none");
                paintBoard(boardCells);
            } else if (!searchFigure(pieces, colSelect, rowSelect).moveTo(colMoveTo, rowMoveTo)) { // Check if desired move is illegal
                // Output message result
                Figure selectMoving = searchFigure(pieces, colSelect, rowSelect); // Find the selected chess piece
                String selectColor = selectMoving.getColor().substring(0,1) + selectMoving.getColor().substring(1).toLowerCase(); // Save its color from "WHITE" to "White"
                message = "Cannot move the " + selectColor + " " + selectMoving.getPieceName() + " to an illegal place";
                System.out.println(message);
                JOptionPane.showMessageDialog(frame, message);

                // After button press, reset selection and highlighted cells
                clickedSelectFrom.setText("none");
                clickedMoveTo.setText("none");
                paintBoard(boardCells);
            } else if (boardCells[rowMoveToGUI][colMoveToGUI].getComponentCount() > toLabelCount) { // Check if space moving towards is already taken up by another piece
                // Output message result
                Figure selectMoving = searchFigure(pieces, colSelect, rowSelect); // Find the selected chess piece
                Figure occupiedBy = searchFigure(pieces, colMoveTo, rowMoveTo); // Find the occupied chess piece
                String selectColor = selectMoving.getColor().substring(0,1) + selectMoving.getColor().substring(1).toLowerCase(); // Save its color from "WHITE" to "White"
                String occupiedColor = occupiedBy.getColor().substring(0,1) + occupiedBy.getColor().substring(1).toLowerCase(); // Save its color from "WHITE" to "White"
                message = "Cannot move " + selectColor + " " + selectMoving.getPieceName() + " to an occupied place taken by " + occupiedColor + " " + occupiedBy.getPieceName();
                System.out.println(message);
                JOptionPane.showMessageDialog(frame, message);

                // After button press, reset selection and highlighted cells
                clickedSelectFrom.setText("none");
                clickedMoveTo.setText("none");
                paintBoard(boardCells);
            } else { // ---------------------------- GAME LOGIC GOES IN HERE  ----------------------------
                Figure movedPiece = searchFigure(pieces, colSelect, rowSelect); // Find piece that was moved
                pieceSet.add(movedPiece.getColor() + " " + movedPiece.getPieceName());   // Add it to set
                // remove piece image from last position
                removeImage(boardCells, (8 - movedPiece.getRow()), movedPiece.getCol() - 65);
                // Change selected piece's position and place image there
                movedPiece.setCol(colMoveTo);
                movedPiece.setRow(rowMoveTo);
                placeImage(boardCells, (8 - movedPiece.getRow()), (movedPiece.getCol() - 65), movedPiece.getImagePath());
                message = "Piece is okay to move!";
                System.out.println(message);
                JOptionPane.showMessageDialog(frame, message);
                clickedSelectFrom.setText("none");
                clickedMoveTo.setText("none");
                paintBoard(boardCells);
            }
        });
        terminateButton.addActionListener(e -> {
            frame.dispose(); // Close frame window
            System.exit(0); // Terminate program
        });
        frame.setVisible(true);
        input.close();
    }
    
    private static void placeImage(JPanel [][] boardCells, int row, int col, String imagePath) {
        boardCells[row][col].removeAll(); // Clear existing content

        Color white = new Color(235, 236, 208);
        Color black = new Color(115, 149, 82);
        boolean isWhite = (row + col) % 2 == 0;
        // Creating and refactoring the label positioning used on the side of the board for rows and columns
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;

        // Recreating labels for certain cells
        if (row == 7) {
            JLabel label = new JLabel(String.valueOf((char)('A' + col)));
            label.setForeground(isWhite ? black : white); // Reversed colored text
            label.setFont(label.getFont().deriveFont(16f)); // Font size
            gbc.insets = new Insets(0, 0, 4, 6); // Text padding
            gbc.anchor = GridBagConstraints.SOUTHEAST;
            boardCells[row][col].add(label, gbc);
        }
        if (col == 0) {
            JLabel label = new JLabel(String.valueOf(8 - row));
            label.setForeground(isWhite ? black : white); // Reversed colored text
            label.setFont(label.getFont().deriveFont(16f)); // Font size
            gbc.insets = new Insets(4, 4, 0, 0); // Text padding
            gbc.anchor = GridBagConstraints.NORTHWEST;
            boardCells[row][col].add(label, gbc);
        }

        // Resize image
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(100, 100, Image.SCALE_AREA_AVERAGING);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);

        JLabel pieceLabel = new JLabel(scaledIcon); // Save resized image
        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        boardCells[row][col].add(pieceLabel, gbc); // Add image to cell
        boardCells[row][col].revalidate();
        boardCells[row][col].repaint();
    }
    public static Figure searchFigure(Figure[] pieces, char col, int row) {
        for (int i = 0; i < pieces.length; i++) { // for all existing chess pieces
            if (pieces[i].getCol() == col && pieces[i].getRow() == row) // check if they match given coords
                return pieces[i];
        }
        return null;
    }
    public static void paintValidMoves(JPanel [][] boardCells, Figure movingPiece) {
        Color white = new Color(245, 246, 130); // light yellow
        Color black = new Color(185, 202, 67); // dark yellow
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                if (movingPiece.moveTo((char)('A' + col), 8-row)) { // if piece can move there
                    boolean isWhite = (row + col) % 2 == 0;
                    boardCells[row][col].setBackground(isWhite ? white : black);
                    boardCells[row][col].repaint();
                }
            }
        }
    }
    public static void paintBoard(JPanel [][] boardCells) {
        Color white = new Color(235, 236, 208);
        Color black = new Color(115, 149, 82);
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                boolean isWhite = (row + col) % 2 == 0;
                boardCells[row][col].setBackground(isWhite ? white : black);
                boardCells[row][col].repaint();
            }
        }
    }

    private static void removeImage(JPanel [][] boardCells, int row, int col) {
        boardCells[row][col].removeAll(); // Clear existing content

        Color white = new Color(235, 236, 208);
        Color black = new Color(115, 149, 82);
        boolean isWhite = (row + col) % 2 == 0;

        // Creating and refactoring the label positioning used on the side of the board for rows and columns
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1;
        gbc.weighty = 1;

        // Recreating labels for certain cells
        if (row == 7) {
            JLabel label = new JLabel(String.valueOf((char)('A' + col)));
            label.setForeground(isWhite ? black : white); // Reversed colored text
            label.setFont(label.getFont().deriveFont(16f)); // Font size
            gbc.insets = new Insets(0, 0, 4, 6); // Text padding
            gbc.anchor = GridBagConstraints.SOUTHEAST;
            boardCells[row][col].add(label, gbc);
        }
        if (col == 0) {
            JLabel label = new JLabel(String.valueOf(8 - row));
            label.setForeground(isWhite ? black : white); // Reversed colored text
            label.setFont(label.getFont().deriveFont(16f)); // Font size
            gbc.insets = new Insets(4, 4, 0, 0); // Text padding
            gbc.anchor = GridBagConstraints.NORTHWEST;
            boardCells[row][col].add(label, gbc);
        }

        gbc.insets = new Insets(0, 0, 0, 0);
        gbc.anchor = GridBagConstraints.CENTER;
        boardCells[row][col].revalidate();
        boardCells[row][col].repaint();
    }

    static JLabel clickedSelectFrom;
    static JLabel clickedMoveTo;
    static int rowSelectGUI;
    static int colSelectGUI;
    static char colSelect;
    static int rowSelect;
    static int rowMoveToGUI;
    static int colMoveToGUI;
    static char colMoveTo;
    static int rowMoveTo;
}

class InvalidPieceNameException extends Exception {
    public InvalidPieceNameException(String message) {super(message);}
}
class InvalidPieceColorException extends Exception {
    public InvalidPieceColorException(String message) {super(message);}
}
class InvalidColumnException extends Exception {
    public InvalidColumnException(String message) {super(message);}
}
class InvalidRowException extends Exception {
    public InvalidRowException(String message) {super(message);}
}
