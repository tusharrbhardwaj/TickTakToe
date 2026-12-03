import java.util.Random;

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
                //Checking the winning combinations for this empty square.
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

                    //Returning the square if the other two cells belong to the given player.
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
     * Return a legal cell, or -1 when the game is over
     */
    public int bestMove(TicTacToe game) {
        //Checking whether the game has already ended and returning -1 if it has

        if (game.isGameFinished() != TicTacToe.UNDECIDED) {
            return -1;
        }

        //Checking whether the computer (O) can win in one move using winInOneMove
        int winning_move = winInOneMove(game, TicTacToe.PLAYER_O);
        if (winning_move != -1) {
            return winning_move;
        }

        //Checking whether the opponent (X) can win in one move using winInOneMove
        int blocking_move = winInOneMove(game, TicTacToe.PLAYER_X);
        if (blocking_move != -1) {

            //If so, return that position so the computer can block it.
            return blocking_move;
        }

        //Storing the positions of all empty cells on the board.
        int[] empty_cells = new int[9];
        int empty_count = 0;

        for (int each_cell = 0; each_cell < 9; each_cell++) {
            if (game.getCell(each_cell) == TicTacToe.EMPTY) {
                empty_cells[empty_count] = each_cell;
                empty_count += 1;
            }
        }

        ///Picking a random index from the stored positions and returning that cell.
        Random random = new Random();
        int random_index = random.nextInt(empty_count);
        return empty_cells[random_index];
    }
}