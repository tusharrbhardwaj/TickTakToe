import java.awt.EventQueue;
import java.io.IOException;

/**
 * Represents a Tic Tac Toe Game
 * X starts
 * O responds
 *
 * Project work
 * Programming 1
 * winter semester 2026/27
 * 
 */
public class TicTacToe {

    // constants and attributes
    public static final int PLAYER_X = 1;
    public static final int PLAYER_O = -1;
    public static final int EMPTY = 0;
    static final int[][] winningCombinations = { { 0, 1, 2 },
            { 3, 4, 5 },
            { 6, 7, 8 },
            { 0, 3, 6 },
            { 1, 4, 7 },
            { 2, 5, 8 },
            { 0, 4, 8 },
            { 2, 4, 6 }
    };
    public static final int DRAW = 2;
    public static final int UNDECIDED = 3;
    private final int[] board = new int[9];
    private boolean gameOver;
    private int currentPlayer = PLAYER_X;
    private int movesPlayed = 0;
    private boolean computerEnabled;
    private final Board view;
    private final ComputerPlayer computer = new ComputerPlayer();
    private final ComputerTurnTimer computer_timer = new ComputerTurnTimer();
    private final AdaptiveDifficulty difficulty = new AdaptiveDifficulty();

    // To make the game Visually appealing we Decided to draw a red line towards the
    // made combination
    private int[] winningPositions; // To save the winning Positions

    /**
     * Realize a move
     */
    public boolean makeMove(int position) {
        // Task 2a: Implement Condition to make a move on the board

        /*
         * Description of important variables and methods that might come in handy while
         * writing code for Task 2a!
         * 
         * 1. board : An integer array with 9 elements
         * Stores the actual game state (PLAYER_X, PLAYER_O or EMPTY).
         * Unlike cells in Board.java, this array represents the underlying game data.
         * 
         * 2. position : Represents the index of the cell clicked by the player.
         * We use this position to access the corresponding element in the board array.
         * 
         * 3. EMPTY : A constant variable defined in TicTacToe.java.
         * Used to determine whether the selected cell is available for a move.
         * 
         * 4. gameOver : A boolean variable which tells us whether the game has already
         * ended.
         * A move should not be executed if its value is true.
         * 
         * 5. currentPlayer : Stores the player whose turn it currently is (PLAYER_X or
         * PLAYER_O).
         * Used to determine which player's symbol should be placed on the board.
         * 
         * 6. movesPlayed : Keeps track of the total number of moves made during the
         * game.
         * This value needs to be updated whenever a valid move is executed.
         * 
         * 7. view.setCell(position, currentPlayer) : Method defined in Board.java which
         * updates the graphical interface
         * by displaying the current player's symbol in the selected cell.
         * 
         * 8. getOpponent(int player) : Method which returns the opponent of the current
         * player.
         * Can be used to switch turns after a successful move.
         * 
         */

        // Ignore clicks while O is waiting to play.
        if (computer_timer.isWaiting()) {
        return false;
}

        // checking whether the game has already ended and whether the selected cell is
        // empty and also if the position lies within grid range
        if (!gameOver && position >= 0 && position <= 8 && board[position] == EMPTY) {

            // Update the underlying game data as well as the graphical interface.
            board[position] = currentPlayer; // Updating underlying array (backend-logic)
            view.setCell(position, currentPlayer); // Updating GUI array
            movesPlayed += 1;

            // Checking the current game state after executing a valid move.
            // Checking the current game state after executing a valid move.
            int result = isGameFinished();

            if (result != UNDECIDED) {
                // Marking the game as finished if a player has won or the game ends in a draw.
                gameOver = true;

                if (computerEnabled) {
                difficulty.recordResult(result);
                }
                // Refreshing the board to display the winning line.
                view.repaintWinningLine();

            } else {
                // Switching to the opponent's turn only if the game is still in progress.
                currentPlayer = getOpponent(currentPlayer);
            }

            // Updating the displayed game status.
            updateTitle();

            playComputerTurn();

            return true;

        }

        return false;
    }

    /*
      Schedules the computer's move after a short delay when it's O's turn.
     */
    private void playComputerTurn() {
    if (!gameOver && computerEnabled && currentPlayer == PLAYER_O) {
        computer_timer.start(() -> {
            int computer_move = difficulty.chooseMove(this, computer);
            if (computer_move != -1) {
                makeMove(computer_move);
            }
         });
     }
    }
    /**
     * check game over
     */

    // CORRECTION NOTICED :
    /*
     * The following method (isGameFinished()) is defined as static however it
     * requires access non static method (board)
     * to calculate the winning situation.
     * And in the Project Description provided this method is not intended to be
     * static, hence we changed this method to non-static by removing the keyword.
     */
    public int isGameFinished() {

        // Task 2b: Implement game-ending conditions and detect the winner or a draw.

        // Resetting winning positions before checking the board.
        winningPositions = null;

        // Iterating through each possible winning combination.
        for (int[] each_combo : winningCombinations) {
            int sum = 0;

            // Calculating the sum of the three cell values.
            for (int each_cell : each_combo) {
                sum += board[each_cell];
            }

            // Checking whether either player has won.
            if (sum == 3) {
                winningPositions = each_combo;
                return PLAYER_X;
            } else if (sum == -3) {
                winningPositions = each_combo;
                return PLAYER_O;
            }
        }

        // Checking whether all nine moves have been played.
        if (movesPlayed == 9) {
            winningPositions = null;
            return DRAW;
        }

        // The game is still in progress.
        return UNDECIDED;
    }

    /**
     * save a game state
     */
    public void saveGame(String filename) throws IOException {
        // Task 4: Save the current game state to a file.
        // The TicTacToeFileIO utility validates the board and handles writing
        // the nine cell values to the specified file.
        TicTacToeFileIO.save(filename, board);
    }

    /**
     * load a game state
     */
    public void loadGame(String filename) throws IOException {
        // Task 4: Load a previously saved game state from a file.
        // The loaded board is copied into the existing board array, after which
        // the game variables and graphical interface are restored.
        int[] loadedBoard = TicTacToeFileIO.load(filename);
        computer_timer.cancel();
        // Syntax used : System.arraycopy(source, sourcePosition, destination,
        // destinationPosition, length);
        System.arraycopy(loadedBoard, 0, board, 0, 9);

        // Counting the moves made by each player to restore the correct game state.
        movesPlayed = 0;

        int moves_X = 0;
        int moves_O = 0;

        for (int cell : board) {
            if (cell == PLAYER_X) {
                moves_X++;
            } else if (cell == PLAYER_O) {
                moves_O++;
            }
        }

        movesPlayed = moves_X + moves_O;

        // Determining whose turn it is based on the number of moves made by each
        // player.
        // X starts, so X plays when both players have made an equal number of moves.
        if (moves_X == moves_O) {
            currentPlayer = PLAYER_X;
        } else {
            currentPlayer = PLAYER_O;
        }

        // The following condition checks whether the loaded board represents a finished
        // game
        int result = isGameFinished();
        gameOver = (result != UNDECIDED);

        view.clear();

        for (int i = 0; i < board.length; i++) {
            if (board[i] != EMPTY) {
                view.setCell(i, board[i]);
            }
        }

        view.repaintWinningLine();
        updateTitle();
        playComputerTurn();
    }

    /******************************************************/
    /***** No changes necessary from this point onward ****/
    /******************************************************/

    /** constructor */
    public TicTacToe() {
        view = new Board(this);
        view.setVisible(true);
        updateTitle();
    }

    /** useful getters */
    public int getCell(int position) {
        return board[position];
    }

    public int getCurrentPlayer() {
        return currentPlayer;
    }

    public int getOpponent(int player) {
        return -player;
    }

    /*
     * Adding Public getter for winning position to make it accessable to board.java
     * to draw a line through Winning cordinates
     */
    public int[] getWinningPositions() {
        return winningPositions;
    }

    /** start a new game */
    public void newGame() {
        computer_timer.cancel();
        java.util.Arrays.fill(board, EMPTY);
        currentPlayer = PLAYER_X;
        movesPlayed = 0;
        gameOver = false;
        winningPositions = null; // To prevent the game to carry on last winning cells to not draw any line
        view.clear();
        updateTitle();
    }

    /** switch computer mode */
    public void toggleComputer() {
        computerEnabled = !computerEnabled;
        newGame();
    }

    /** update the string above the fields */
    private void updateTitle() {
        String mode = computerEnabled
        ? "Human vs computer (" + difficulty.getLabel() + ")"
        : "Two players";
        String state = gameOver ? isGameFinished() == DRAW ? "The game is a draw."
                : (isGameFinished() == PLAYER_X ? "X" : "O") + " wins!"
                : (currentPlayer == PLAYER_X ? "X's turn" : "O's turn");
        view.setTitle("Tic Tac Toe - " + mode);
        view.showStatus(state, computerEnabled);
    }

    /** the main method starts the game */
    public static void main(String[] args) {
        EventQueue.invokeLater(TicTacToe::new);
    }
}
