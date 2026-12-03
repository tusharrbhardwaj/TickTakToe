import java.util.Random;
/**
 * Adjusts the computer's difficulty based on the player's results.
 * Two wins or three draws in a row raise it one level. Two losses in a row lower it.
 * Easy picks randomly, Medium uses bestMove(), and Hard looks ahead with minimax.
 */
final class AdaptiveDifficulty {
    private static final int EASY = 0;
    private static final int MEDIUM = 1;
    private static final int HARD = 2;
    private static final String[] LEVEL_NAMES = {"Easy", "Medium", "Hard"};

    private final Random random = new Random();
    private int level = EASY;
    private int last_result = TicTacToe.UNDECIDED;
    private int streak = 0;

    String getLabel() {
        return LEVEL_NAMES[level];
    }

    void recordResult(int result) {
        // Starting a new streak whenever the result changes.
        if (result != last_result) {
            last_result = result;
            streak = 0;
        }
        streak += 1;

        int required_games = 2;
        if (result == TicTacToe.DRAW) {
            required_games = 3;
        }

        if (streak == required_games) {
            if (result == TicTacToe.PLAYER_O) {
                if (level > EASY) {
                    level -= 1;
                }
            } else if (level < HARD) {
                level += 1;
            }
            streak = 0;
        }
    }

    int chooseMove(TicTacToe game, ComputerPlayer computer) {
        if (level == MEDIUM) {
            return computer.bestMove(game);
        }

        // Copying the board so Hard can try moves without changing the real game.
        int[] board_copy = new int[9];
        for (int each_cell = 0; each_cell < board_copy.length; each_cell++) {
            board_copy[each_cell] = game.getCell(each_cell);
        }

        if (level == EASY) {
            return randomMove(board_copy);
        }

        return hardMove(board_copy);
    }

    private int randomMove(int[] board) {
        int[] empty_cells = new int[board.length];
        int empty_count = 0;

        for (int each_cell = 0; each_cell < board.length; each_cell++) {
            if (board[each_cell] == TicTacToe.EMPTY) {
                empty_cells[empty_count] = each_cell;
                empty_count += 1;
            }
        }

        if (empty_count == 0) {
            return -1;
        }

        // Picking only from the positions we actually stored.
        int random_index = random.nextInt(empty_count);
        return empty_cells[random_index];
    }

    private int hardMove(int[] board) {
        int best_move = -1;
        int best_score = Integer.MIN_VALUE;

        // Trying each possible O move and clearing it before trying the next one.
        for (int each_cell = 0; each_cell < board.length; each_cell++) {
            if (board[each_cell] == TicTacToe.EMPTY) {
                board[each_cell] = TicTacToe.PLAYER_O;
                int score = minimax(board, TicTacToe.PLAYER_X, 1);
                board[each_cell] = TicTacToe.EMPTY;

                if (score > best_score) {
                    best_score = score;
                    best_move = each_cell;
                }
            }
        }

        return best_move;
    }

    private int minimax(int[] board, int player, int depth) {
        // Scoring a finished game so O prefers quicker wins and later losses.
        for (int[] each_combo : TicTacToe.winningCombinations) {
            int sum = 0;

            for (int each_cell : each_combo) {
                sum += board[each_cell];
            }

            if (sum == 3) {
                return depth - 10;
            } else if (sum == -3) {
                return 10 - depth;
            }
        }

        boolean computer_turn = player == TicTacToe.PLAYER_O;
        int best_score = Integer.MAX_VALUE;
        if (computer_turn) {
            best_score = Integer.MIN_VALUE;
        }

        boolean has_empty_cell = false;

        // Looking ahead by letting O pick the highest score and X pick the lowest.
        for (int each_cell = 0; each_cell < board.length; each_cell++) {
            if (board[each_cell] == TicTacToe.EMPTY) {
                has_empty_cell = true;
                board[each_cell] = player;
                int score = minimax(board, -player, depth + 1);
                board[each_cell] = TicTacToe.EMPTY;

                if (computer_turn) {
                    best_score = Math.max(best_score, score);
                } else {
                    best_score = Math.min(best_score, score);
                }
            }
        }

        if (!has_empty_cell) {
            return 0;
        }

        return best_score;
    }
}
