public class ConnectFour {
    public static void main(String[] args) {

        Piece control = new Piece();
        Board boardy = new Board();

        control.newPiece(1);
        control.newPiece(2);
        control.newPiece(1);
        control.newPiece(3);
        control.newPiece(1);
        control.newPiece(4);
        control.newPiece(1);
        control.newPiece(2);
        boardy.printBoard();




    }
}
