import board.CreationOfThePieces;


public class App {



    public static void main(String[] args) throws Exception {

        
        CreationOfThePieces board = new CreationOfThePieces();
        board.testPieceLocations();

        board.testPieceMovement(4, 4);

        //knight.testTheBoardMovement(board.getBoard(), board.getSingleBoardSquare(0, 1));

    }
}
