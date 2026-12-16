public class Piece {

    private int color = 1;

    private int validPieceLocation(int xPos) {
        int yPos = 5;
        while (Board.connectFour [yPos][xPos - 1] != 0 && yPos > 0) {
            yPos--;
        }
            return yPos;
    }

    public void newPiece(int xPos) {
        if (validPieceLocation(xPos) == -1) {
            System.out.println("No valid position in this column");
        }
       else if (gameWin(xPos)) {
            Board.connectFour[validPieceLocation(xPos)][xPos - 1] = color;
            System.out.println("Player " + color + " wins the game");
//            gameOver();

        }
        else { 
            Board.connectFour[validPieceLocation(xPos)][xPos - 1] = color;
            System.out.println(color + " piece has been placed on " + "(" + xPos + ", " + validPieceLocation(xPos) + ")");
            swapPieceColor(color);
        }
    }

    private void swapPieceColor(int inputColor) {
        if (inputColor == 1) {
            color = 2;
        }
        else {
            color = 1;
        }
    }

        private boolean gameWin() {
            int vertWinCheck = 0;
            int horzWinCheck = 0;
            int diagLeftWinCheck = 0;
            int diagRightWinCheck = 0;

            for (int i = 0; i <= 5; i++) {
            
                for (int k = 0; k <= 6; k++) {
                    if(k <= 3) {
                        horzWinCheck = 0;
                        for (int h = 1; h <= 3; h++) {
                            if(Board.connectFour[i][k] == Board.connectFour[i][k + h]) {
                                horzWinCheck++;
                                if(horzWinCheck >= 4) {
                                    return true;
                                }
                            }
                        }
                    }
                
            }
        }

                if (vertWinCheck >= 4 || horzWinCheck >=4 || diagLeftWinCheck >= 4 || diagRightWinCheck >= 4) {
                    return true;
                }
                else {
                    return false;
                }
            
    }


    



}
