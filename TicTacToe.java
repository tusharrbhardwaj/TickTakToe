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
    public static final int DRAW = 2;
    public static final int UNDECIDED = 3;
    private final int[] board = new int[9];
    private boolean gameOver;
    private int currentPlayer = PLAYER_X;
    private int movesPlayed = 0;
    private boolean computerEnabled;
    private final Board view;
    private final ComputerPlayer computer = new ComputerPlayer();

    /** 
     * Realize a move
     */
    public boolean makeMove(int position) {
        // Task 2: Implement Condition to make a move on the board

        /*
            Description of important variables and methods that might come in handy while writing code for Task 2a!

            1. board : An integer array with 9 elements
                        Stores the actual game state (PLAYER_X, PLAYER_O or EMPTY).
                        Unlike cells in Board.java, this array represents the underlying game data.

            2. position : Represents the index of the cell clicked by the player.
                            We use this position to access the corresponding element in the board array.

            3. EMPTY : A constant variable defined in TicTacToe.java.
                        Used to determine whether the selected cell is available for a move.

            4. gameOver : A boolean variable which tells us whether the game has already ended.
                            A move should not be executed if its value is true.

            5. currentPlayer : Stores the player whose turn it currently is (PLAYER_X or PLAYER_O).
                                Used to determine which player's symbol should be placed on the board.

            6. movesPlayed : Keeps track of the total number of moves made during the game.
                                This value needs to be updated whenever a valid move is executed.

            7. view.setCell(position, currentPlayer) : Method defined in Board.java which updates the graphical interface
                                                        by displaying the current player's symbol in the selected cell.

            8. getOpponent(int player) : Method which returns the opponent of the current player.
                                        Can be used to switch turns after a successful move.

        */

        //checking whether the game has already ended and whether the selected cell is empty and also if the position lies within grid range
        if(!gameOver && position >=0 && position <=8 && board[position] == EMPTY){

            //Update the underlying game data as well as the graphical interface.
            board[position] = currentPlayer;            //Updating underlying array (backend-logic)
            view.setCell(position, currentPlayer);      //Updating GUI array 
            movesPlayed += 1;

            //switch to the opponent's turn.
            currentPlayer = getOpponent(currentPlayer); 

            updateTitle(); //Update Title to update the displayed name for the player
            return true;
        }
        return false;
    }

    /** 
     * check game over
     * */
    public static int isGameFinished() { 
    		// TODO Task 2b
    		return UNDECIDED;
    	}
    
    /** 
     * save a game state 
     */
    public void saveGame(String filename) throws IOException {
        // TODO Task 4
    }
    
    /** 
     * load a game state 
     */
    public void loadGame(String filename) throws IOException {
    		// TODO Task 4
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

    /** start a new game */
    public void newGame() {
        java.util.Arrays.fill(board, EMPTY);
        currentPlayer = PLAYER_X;
        movesPlayed = 0;
        gameOver = false;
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
        String mode = computerEnabled ? "Human vs computer" : "Two players";
        String state = gameOver ? isGameFinished() == DRAW ? "The game is a draw."
                : (isGameFinished() == PLAYER_X ? "X" : "O") + " wins!" : (currentPlayer == PLAYER_X ? "X's turn" : "O's turn");
        view.setTitle("Tic Tac Toe - " + mode);
        view.showStatus(state, computerEnabled);
    }
    
    /** the main method starts the game */
    public static void main(String[] args) { 
    		EventQueue.invokeLater(TicTacToe::new); 
    	}
}
