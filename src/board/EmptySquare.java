package board;

import pieces.Piece;

public class EmptySquare extends Piece{

    @Override
    public boolean getMovement(int row, int col) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("This is an empty square, it should not be able should not be able move");
    }//getMovement

    @Override
    public boolean getMovement(BoardSquare newSquare, BoardSquare oldSquare) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("This is an empty square, it should not be able should not be able move");
    }
    
}
