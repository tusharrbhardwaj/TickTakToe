
/** 
 * Realizes a computer player 
 */
public class ComputerPlayer {

    /** 
     * Return a winning cell or -1 if none exists. 
     */
    public int winInOneMove(TicTacToe game, int player) {
        // TODO Task 3
        int square = 0;

    while (square < 9) {
        if (game.getCell(square) == TicTacToe.EMPTY) {
            for (int[] combination : TicTacToe.winningCombinations) {
                boolean containsSquare = false;
                int matchingMarks = 0;

                for (int position : combination) {
                    if (position == square) {
                        containsSquare = true;
                    } else if (game.getCell(position) == player) {
                        matchingMarks++;
                    }
                }

                if (containsSquare && matchingMarks == 2) {
                    return square;
                }
            }
        }

        square++;
    }

        return -1;
    }

    /** 
     * Return a legal cell, or -1 when the game is over. 
     */
    public int bestMove(TicTacToe game) {
        // TODO Task 3
        return -1;
    }
}
