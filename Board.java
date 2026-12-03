import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
/** 
 * Represents the game board GUI as a 3x3 grid of buttons 
 * and handles button clicks to execute game moves
 */
public class Board extends JFrame {
    
	// constants 
	private final CellButton[] cells = new CellButton[9];
    private final TicTacToe game;
    private final JLabel status = new JLabel("X's turn", SwingConstants.CENTER);
    private final JLabel modeLabel = new JLabel("TWO PLAYERS", SwingConstants.CENTER);
    private final Color background = new Color(15, 23, 42);
    private final Color surface = new Color(30, 41, 59);
    private final Color border = new Color(51, 65, 85);
    private final Color muted = new Color(148, 163, 184);
    private final Color xColor = new Color(122, 184, 0);
    private final Color oColor = new Color(251, 191, 36);

    
    /**
     * Mark a position (cell) with a player (X or O)
     */
    public void setCell(int position, int player) {
        // TASK 1 : Mark a specific cell on the game board with the symbol of the current player (X or O).

        /*
            Description of important methods and variables that might come in handy while writing code for Task !

            1. cells : A 9-element array
                        To determine the current cell on which the player clicked, we can use array traversing (cells[position]) 
                        as we got "position" as the parameter to this method.

            2. Player variables : PLAYER_O & PLAYER_X (As defined in TicTacToe.java by profesor)
                        We use the same variable (TicTacToe.PLAYER_O) to avoid redundency of variables.

            3. setLabel : method of the button class used to set the label of a field button
                        We accessed button through cells (decsribed in 1) to change their label according to player using conditional statements.
        */
        if (player == TicTacToe.PLAYER_O){
            cells[position].setLabel("O");
        }
        else if (player == TicTacToe.PLAYER_X){
            cells[position].setLabel(("X"));
        }
    }
    
    /******************************************************/
    /***** No changes necessary from this point onward ****/
    /******************************************************/
    
    /** Constructor */
    public Board(TicTacToe game) {
        super("Tic Tac Toe");
        this.game = game;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel root = new JPanel(new BorderLayout(0, 20));
        root.setBackground(background);
        root.setBorder(new EmptyBorder(26, 28, 26, 28));
        setContentPane(root);

        JPanel header = new JPanel(new GridLayout(3, 1, 0, 5));
        header.setOpaque(false);
        JLabel heading = new JLabel("TIC TAC TOE", SwingConstants.CENTER);
        heading.setForeground(Color.WHITE);
        heading.setFont(new Font("SansSerif", Font.BOLD, 29));
        modeLabel.setForeground(muted);
        modeLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        status.setForeground(new Color(226, 232, 240));
        status.setFont(new Font("SansSerif", Font.PLAIN, 16));
        header.add(heading);
        header.add(modeLabel);
        header.add(status);
        root.add(header, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(3, 3, 10, 10));
        grid.setBackground(background);
        for (int i = 0; i < cells.length; i++) {
            final int position = i;
            CellButton cell = new CellButton();
            cell.setFont(new Font("SansSerif", Font.BOLD, 64));
            cell.setForeground(xColor);
            cell.setBackground(surface);
            cell.setOpaque(true);
            cell.setFocusPainted(false);
            cell.setBorder(new LineBorder(border, 1, true));
            cell.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            cell.addActionListener(e -> game.makeMove(position));
            cells[i] = cell;
            grid.add(cell);
        }
        root.add(grid, BorderLayout.CENTER);

        JPanel controls = new JPanel(new GridLayout(2, 2, 10, 10));
        controls.setOpaque(false);
        JButton restart = control("New game");
        restart.addActionListener(e -> game.newGame());
        JButton mode = control("Switch mode");
        mode.addActionListener(e -> game.toggleComputer());
        JButton save = control("Save game");
        save.addActionListener(e -> chooseFile(false));
        JButton load = control("Load game");
        load.addActionListener(e -> chooseFile(true));
        controls.add(restart);
        controls.add(mode);
        root.add(controls, BorderLayout.SOUTH);
        setMinimumSize(new Dimension(380, 500));
        setSize(490, 610);
        setLocationRelativeTo(null);
    }

    /** Set up the control buttons */
    private JButton control(String title) {
        JButton button = new JButton(title);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(51, 65, 85));
        button.setOpaque(true);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(13, 8, 13, 8));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return button;
    }

    /** Update the visible game status without changing the model */
    public void showStatus(String message, boolean computerEnabled) {
        status.setText(message);
        modeLabel.setText(computerEnabled ? "VS COMPUTER" : "TWO PLAYERS");
    }

    /** choose a file to be loaded */
    private void chooseFile(boolean loading) {
        JFileChooser chooser = new JFileChooser();
        chooser.setSelectedFile(new java.io.File("game.txt"));
        int answer = loading ? chooser.showOpenDialog(this) : chooser.showSaveDialog(this);
        if (answer != JFileChooser.APPROVE_OPTION) return;
        try {
            String path = chooser.getSelectedFile().getPath();
            if (loading) game.loadGame(path); else game.saveGame(path);
        } catch (java.io.IOException ex) {
            System.out.println("File operation failed: " + ex.getMessage());
        }
    }

    /** clear the field */
    public void clear() {
        for (CellButton cell : cells) cell.setLabel("");
    }
    
    /** just a small adapter */
    private static final long serialVersionUID = 1L;
    private static class CellButton extends JButton {
        private static final long serialVersionUID = 1L;
		CellButton() { super(""); }
        public void setLabel(String label) { setText(label); }
    }
}
