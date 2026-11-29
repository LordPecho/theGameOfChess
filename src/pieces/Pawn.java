package pieces;

import board.BoardSquare;

/**
 * Class for the chess pieces of type: pawn
 * 
 * this is a child of => Piece
 * @author Almir
 *
 * Piece
 */

public class Pawn extends Piece  {

    private int startingRow;
    private int movement1Square = 1; 
    private int movement2Squares = 2; 
    //The default value = pawn
    /**
     * Set the pawn piece
     * This is used to set the initial location of the pawn
     * 
     * @param row set it to inital pawn location(row)
     * @param col set it to inital pawn location(collumn)
     * @param isWhite set the color of the Piece true = WHITE; false = BLACK
     */
    public Pawn(int row, int col, boolean isWhite){
        // using the parent constructor
        super(row, col, isWhite, "pawn");
        if(!isWhite){
            this.movement1Square *= -1; 
            this.movement2Squares *= -1; 
        }
        this.startingRow = row;
    }//Pawn

    /**    (non-Javadoc)
     * 
     * @see pieces.Piece#getMovement(int, int)
     */    
    @Override 
    public boolean getMovement(int rowInput, int colInput){

        if((this.getCol() == colInput && this.getRow() + movement1Square == rowInput) || 
            (this.getCol() == colInput) && this.getRow() + movement2Squares == rowInput && this.getRow() == startingRow){
            return true;
        }
        else{
            return false;
        }
    }//getMovement

    @Override
    public boolean getMovement(BoardSquare newSquare, BoardSquare oldSquare) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMovement'");
    }

}//Pawn end of class
