package pieces;

import board.BoardSquare;

/**
 * Class for the chess pieces
 * @author Almir
 *
 * Piece
 */


public abstract class Piece {
    
    private String typeOfPiece;
    //attribute(marker) to check piece color
    private Boolean isWhite;
    //attribute(marker) to check if the piece is selected
    private Boolean isSelected;
    //attributes(markers) that indicate the location of the piece 
    private int row;
    private int col;


    public Piece(){}

    /**
     * Constructor to set the values of the piece 
     * location (row,col) 
     * color(isWhite: true=WHITE; false=BLACK)
     * type [set the type of the piece (can be: pawn, rook, knight, bishop, queen, king)]
     * 
     * @param row row id of the piece
     * @param col collumn id of the piece
     * @param isWhite set the piece color (true=WHITE; false=BLACK)
     * @param type set the type of the piece (can be: pawn, rook, knight, bishop, queen, king)
     */
    public Piece(int row, int col,boolean isWhite, String type){
        //unsure if row and col is needed anymore in the Piece class since BoardSquare exists 
        this.row = row;
        this.col = col;
        this.isWhite = isWhite;
        this.typeOfPiece = type;
    }
    //The geter Methods:
    /**
     * Returns the row of this piece
     * @return row (int)
     * 
     * getType
     */
    public int getRow(){
        return this.row;
    }
    /**
     * Returns the collumn of this piece
     * 
     * @return col (int)
     * 
     * getType
     */
    public int getCol(){
        return this.col;
    }

    //The setter Methods:
    /**
     * Method to set the initial coordinates(board location) of the piece
     * 
     * @param newRow row of the piece
     * @param newCol collumn of the piece
     */
    public void setCord(int newRow, int newCol){
        this.row = newRow;
        this.col = newCol;
    }

    /**
     * Movement for the Piece,
     * it will move according to the type of piece
     * 
     * 
     * still unfinished:
     * 
     * implementation needed for attacking(pawns) 
     * checking for occupied spots on the board 
     * 
     * @param row the row number of the piece
     * @param col the collumn number of the piece
     * @return boolean
     */
    public abstract boolean getMovement(int row, int col);
    // piece to be implimented in the future

    /**
     * Movement for the Piece,
     * it will move according to the type of piece
     * implementation for a specific square on the board
     * 
     * WIP
     * only the knights are implemented
     * 
     * @param newSquare the new square on the board where the piece should move
     * @param oldSquare the old square on the board where the piece should move
     * @return boolean
     */
    public abstract boolean getMovement(BoardSquare newSquare, BoardSquare oldSquare);
    public void getAttack(int row, int col){
        //attacking logic
    }


    /**
     * Sets the type of piece should only be: pawn; rook; knight; bishop; queen; king
     * 
     * @param type this is the type of piece, can be: pawn; rook; knight; bishop; queen; king
     */
    protected void setTypeOfPiece(String type){
        this.typeOfPiece = type;
    }

    /**
     * gets type of piece should only be: pawn; rook; knight; bishop; queen; king
     * 
     * @return typeOfPiece can be: pawn; rook; knight; bishop; queen; king
     */
    public String getTypeOfPiece(){
        return this.typeOfPiece;
    }

    /**
     * Returns boolean for if the piece is selected
     * 
     * @return isSelected return true/false if the piece is selected
     */
    public boolean getIsSelected(){
        return this.isSelected;
    }

    /**
     * Set if the specific piece isSelected
     * 
     * this is not implemented and is subject to change;
     * 
     * @param isSelected
     */
    public void setIsSelected(boolean isSelected){
        this.isSelected = isSelected;
    }
   
    /**
     * Set piece color white or black(true or false)
     * to set the piece color to white must be set to true
     * to set the piece color to black must be set to false
     * @param isWhite boolean value true = WHITE; false = BLACK
     */
    protected void setPieceColor(boolean isWhite){
        this.isWhite = isWhite;
    }

    /**
     * Returns the color of the piece
     * note: not the actual color but returns boolean
     * true = WHITE; false = BLACK
     * 
     * @return this.isWhite - return the check for the color of the piece(true = WHITE; false = BLACK)
     */
    public boolean getPieceColor(){
        return this.isWhite;
    }

    
    public void testMovement(){
        for (int i=0; i<8; i++){
            String temp = "";
            for (int j = 0; j<8; j++){
                if(this.getMovement(i,j)){
                    temp= temp + i + j + "T" +" ";
                }else{
                    temp= temp + i + j + "F" +" ";
                }
                
            }
            System.out.println(temp +"\n");
            
        }
    }// testMovement()
    public void testTheBoardMovement(BoardSquare board[][], BoardSquare oldSquare){
        for (int i=0; i<8; i++){
            String temp = "";
            for (int j = 0; j<8; j++){
                if(this.getMovement(board[i][j], oldSquare)){
                    temp= temp + i + j + "T" +" ";
                }else{
                    temp= temp + i + j + "F" +" ";
                }
                
            }
            System.out.println(temp +"\n");
            
        }
    }//testTheBoardMovement
}
