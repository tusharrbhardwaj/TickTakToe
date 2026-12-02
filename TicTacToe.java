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
    private int movesPlayed;
    private boolean computerEnabled;
    private final Board view;
    private final ComputerPlayer computer = new ComputerPlayer();

    /** 
     * Realize a move
     */
    public boolean makeMove(int position) {
        // TODO Task 2a and 3
    		view.setCell(position, currentPlayer);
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
