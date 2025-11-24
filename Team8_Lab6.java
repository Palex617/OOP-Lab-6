/* Lab 6: GUI, collections and Unit Testing
 * Authors: Alex Loya, Daniel Calderon Delgado, Jeliel Vidrio
 * Description: Program uses a collection and GUI.
 */

import java.io.*;
import java.util.*;
import java.util.List;
import java.awt.*;
import javax.swing.*;
import chess.pieces.*;

public class Team8_Lab6 {
    public static void main(String[] args) {
        /* Lab 6 Project overview
         * Users can select a chess piece, set its initial coordinate and color, and the piece is placed 
         * in the board if the information is correct. Display a chess board of 8x8. It is not required to 
         * label rows and columns (extra credit if you do +20%). Then the user is prompt for a target 
         * position and system checks that the piece can move there. If valid move, the piece is moved to 
         * the new position(in the GUI). If not, the piece keeps its position and an error message is 
         * displayed. After this, user may select:
         * a) another target position, (no need to replace piece)
         * b) another piece, or (clear board and place piece)
         * c) terminate.
         * User cannot select the same piece twice (use a set from Java Collections to control this).
         * 
         * Constraints
         * Note for moving chess pieces. The logic to ask user to move one piece at a time is similar to Lab 2 so you cannot use the logic to move pieces used in lab 4.
         * 
         * SECTION A - GUI and back end.
         * Use a collection to make sure that a chess piece is not use more than once.
         * Note: Just use a Java collection. You do not have to write the code for a collection,
         * you just have to create a variable that is of type collection and use it; for example a set.
         * 
         * GUI PART
         * 2a. Create a user interface that allows user to select a chess piece. You may use drop down list (reviewed in class). .
         * 2b. Create a user interface to request color, and initial X and Y positions. Use labels and edit boxes to gather information. 
         *     If information is incorrect, send a dialog box with the error message.
         * 2c. Create a user interface to request the final X and Y position that the piece will use to verify the move. 
         *     Use labels and edit boxes to gather information and use a button to both verify input values and display 
         *     the result of the verification. If piece cannot move to final destination, send a dialog box with the error message.
         * NOTE: Section a, b and c should be in the same user interface.
         */
        Scanner input = new Scanner(System.in);
        //Figure[] pieces = new Figure[6];
        Figure[] pieces = new Figure[12];

        // MODIFY CODE FOR ERROR HANDLING, USER INPUT HANDLING
        List<String> chessTypes = Arrays.asList("PAWN", "ROOK", "KNIGHT", "BISHOP", "QUEEN", "KING");
        pieces[0] = new Pawn("WHITE", 'F', 2);
        pieces[1] = new Rook("WHITE", 'A', 1);
        pieces[2] = new Knight("WHITE", 'B', 1);
        pieces[3] = new Bishop("WHITE", 'C', 1);
        pieces[4] = new King("WHITE", 'D', 1);
        pieces[5] = new Queen("WHITE", 'E', 1);
        pieces[6] = new Pawn("BLACK", 'A', 7);
        pieces[7] = new Rook("BLACK", 'A', 8);
        pieces[8] = new Knight("BLACK", 'B', 8);
        pieces[9] = new Bishop("BLACK", 'C', 8);
        pieces[10] = new King("BLACK", 'E', 8);
        pieces[11] = new Queen("BLACK", 'D', 8);
        /* 
        System.out.println("Please enter your six pieces.");
        for (int i = 0; i < 6; i++) {
            System.out.println("\nPiece #" + (i+1) + ": ");
            String piece;
            while (true) {
                try {
                    System.out.println("Please select a chess piece: PAWN, ROOK, KNIGHT, BISHOP, QUEEN, and KING");
                    //List<String> chessTypes = Arrays.asList("PAWN", "ROOK", "KNIGHT", "BISHOP", "QUEEN", "KING");
                    piece = input.nextLine().toUpperCase();
                    if (chessTypes.contains(piece)) {
                        break;
                    }
                    else {
                        throw new InvalidPieceNameException("Invalid type. Please try again.");
                    }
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

        // GUI SECTION
        // Initialize frame
        JFrame frame = new JFrame("Chess");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 800);

        // Specify which cells
        JPanel boardContinerPanel = new JPanel(new GridLayout(8,8)); // Panel will contain a 8x8 grid of something
        JPanel [][] boardCells = new JPanel[8][8];

        Color white = new Color(235, 236, 208);
        Color black = new Color(115, 149, 82);
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                JPanel boardCell = new JPanel(new GridBagLayout()); // Gridbag ensures centered content
                boolean isWhite = (row + col) % 2 == 0;
                boardCell.setBackground(isWhite ? white : black);
                boardCells[row][col] = boardCell; // Save reference
                boardContinerPanel.add(boardCell);
            }
        }
        // Control Panel w/ dropdowns and buttons
        JPanel controlPanel = new JPanel();

        // Combo boxes
        String[] rowIndicies = {"1", "2", "3", "4", "5", "6", "7", "8"};
        String[] colIndicies = {"A", "B", "C", "D", "E", "F", "G", "H"};
        JComboBox<String> rowSelector = new JComboBox<>(rowIndicies);
        JComboBox<String> colSelector = new JComboBox<>(colIndicies);

        // Buttons
        JButton placePieceButton = new JButton("Place Piece");

        // Add components to control panel
        controlPanel.add(new JLabel("Row"));
        controlPanel.add(rowSelector);
        
        controlPanel.add(new JLabel("Col"));
        controlPanel.add(colSelector);

        controlPanel.add(placePieceButton);

        frame.add(controlPanel, BorderLayout.SOUTH);
        frame.add(boardContinerPanel, BorderLayout.CENTER);

        // Initial piece setup
        for (int i = 0; i < pieces.length; i++) {
            placeImage(boardCells, (8 - pieces[i].getRow()), (pieces[i].getCol() - 65), pieces[i].getImagePath());
        }

        // Listeners
        placePieceButton.addActionListener(e -> {
            int row = 8 - Integer.parseInt((String) rowSelector.getSelectedItem());
            int col = ((String) colSelector.getSelectedItem()).charAt(0) - 'A';

            // Check if place is taken
            if (boardCells[row][col].getComponentCount() > 0 ) {
                JOptionPane.showMessageDialog(frame, "Place is not empty");
                return;
            }
            
            // Dialog box confirming placement
            JOptionPane.showMessageDialog(frame, "Place " + " at " + row + ", " + col);
        });
        frame.setVisible(true);

        System.out.println(pieces.length);





        /* prompt user for target position column, row.
        determine if the target position is within the chess boundary.
        Shall traverse the array to determine if the target position is correct based on the type of chess piece and an original position.
        Shall not use any “if” or “switch” statement when traversing the array
        Inform users of the result for each piece */
        boolean movePiece = true;
        while (movePiece) {
            int i;
            while (true) {
                try {
                    System.out.println("Select a piece to move: PAWN, ROOK, KNIGHT, BISHOP, QUEEN, and KING");
                    String piece = input.nextLine().toUpperCase();
                    for (i = 0; i < 6; i++) {
                        if (i == 6 || !chessTypes.contains(piece)) throw new InvalidPieceNameException("Chess piece not found, try again.");
                        if (piece.equalsIgnoreCase(pieces[i].getPieceName())) break;
                    }
                    break;
                } catch (InvalidPieceNameException e) {
                    System.out.println(e.getMessage());
                    continue;
                }
            }
            
            boolean diffPosition = true;
            while (diffPosition) {
                char targetCol;
                while (true) {
                    try {
                        System.out.println("Please select a target column: A-H");
                        targetCol = input.nextLine().toUpperCase().charAt(0);
                        // CHECK BOUNDARIES
                        while (true) {
                            if ('A' <= targetCol && targetCol <='H') break;
                            else throw new InvalidColumnException("Invalid column: \"" + targetCol + "\" Please select again");
                        }
                        break;
                    } catch (InvalidColumnException e) {
                        System.out.println(e.getMessage());
                        continue;
                    }
                }
                int targetRow;
                while (true) {
                    try {
                        System.out.println("Please select a target row: 1-8");
                        targetRow = input.nextInt();
                        input.nextLine();
                        while (true) {
                            if (1 <= targetRow && targetRow <= 8) break;
                            else throw new InvalidRowException("Invalid row: \"" + targetRow + "\" Please select again");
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
                
                if (pieces[i].moveTo(targetCol, targetRow)) {
                    System.out.println(pieces[i].getPieceName() + " can move to position " + targetCol + ", " + targetRow);
                    while (true) {
                        System.out.println("Would you like to check a different position? Y/N");
                        String answer = input.nextLine();
                        if (answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y")) break;
                        else if (answer.equalsIgnoreCase("no") || answer.equalsIgnoreCase("n")) {
                            diffPosition = false;
                            break;
                        }
                        else System.out.println("Please select either yes or no.");
                    }
                }
                else {
                    System.out.println("Piece cannot legally move to given target position (" + pieces[i].getCol() + pieces[i].getRow() + "->" + targetCol + targetRow + ". Please select again");
                    continue;
                }
            }
            System.out.println("Would you like to try a different piece? Y/N");
            while (true) {
                String answer = input.nextLine();
                if (answer.equalsIgnoreCase("yes") || answer.equalsIgnoreCase("y")) {
                    break;
                }
                else if (answer.equalsIgnoreCase("no") || answer.equalsIgnoreCase("n")) {
                    System.out.println("Thank you for playing!");
                    movePiece = false;
                    break;
                }
                else System.out.println("Please select yes or no.");
            }
        }      
        input.close();
    }
    private static void placeImage(JPanel [][] boardCells, int row, int col, String imagePath) {
        boardCells[row][col].removeAll(); // Clear existing content

        // Resize image
        ImageIcon icon = new ImageIcon(imagePath);
        Image scaledImage = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        
        JLabel pieceLabel = new JLabel(scaledIcon);
        boardCells[row][col].add(pieceLabel); // place image to show new content
        boardCells[row][col].revalidate();
        boardCells[row][col].repaint();
    }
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
