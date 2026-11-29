import board.CreationOfThePieces;
import pieces.Pawn;


public class App {



    public static void main(String[] args) throws Exception {

        Pawn pawn = new Pawn(6, 0, false);
        pawn.testMovement();
        
        CreationOfThePieces board = new CreationOfThePieces();
        board.testPieceLocations();

        // board.testPieceMovement(1, 1);

        //knight.testTheBoardMovement(board.getBoard(), board.getSingleBoardSquare(0, 1));

    }
}
