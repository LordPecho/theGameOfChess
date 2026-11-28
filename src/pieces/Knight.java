package pieces;

import board.BoardSquare;

/**
 * Class for the chess pieces of type: knight
 * 
 * this is a child of => Piece
 * @author Almir
 *
 * Piece
 */

public class Knight extends Piece  {
   
    public Knight(){
        this.setTypeOfPiece("knight");
    }
    //The default value = knight
    /**
     * Set the knight piece
     * This is used to set the initial location of the knight
     * 
     * @param row set it to inital knight location(row)
     * @param col set it to inital knight location(collumn)
     * @param isWhite set the color of the Piece true = WHITE; false = BLACK
     */
    public Knight(int row, int col, boolean isWhite){
        // using the parent constructor
        super(row, col, isWhite, "knight");
    }//Knight

    @Deprecated 
    @Override
    public boolean getMovement(int rowInput, int colInput) {
        if(((this.getCol() + 2 == colInput || 
            this.getCol() - 2 == colInput) && 
            (this.getRow() + 1 == rowInput ||  
            this.getRow() - 1 == rowInput)) ||
            ((this.getRow() + 2 == rowInput || 
            this.getRow() - 2 == rowInput) && 
            (this.getCol() + 1 == colInput ||  
            this.getCol() - 1 == colInput))){
                return true;
            }else{
                return false;
            }
        }//getMovements
        
    @Override
    public boolean getMovement(BoardSquare newSquare, BoardSquare oldSquare) {
        
        if(((!newSquare.isEmpty() && newSquare.getPiece().getPieceColor() != this.getPieceColor()) ||
            newSquare.isEmpty()) &&

                (((oldSquare.getCol() + 2 == newSquare.getCol() ||
                 oldSquare.getCol() - 2 == newSquare.getCol()) && 
                    (oldSquare.getRow() + 1 == newSquare.getRow() ||
                    oldSquare.getRow() - 1 == newSquare.getRow())) ||

                ((oldSquare.getRow() + 2 == newSquare.getRow() ||
                 oldSquare.getRow() - 2 == newSquare.getRow()) &&
                    (oldSquare.getCol() + 1 == newSquare.getCol() ||
                     oldSquare.getCol() - 1 == newSquare.getCol())))){
            return true;
        
    }
        else{
            return false;
    }
    

    }//getMovement

}
