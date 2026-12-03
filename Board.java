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

    // Changing color theme to make it look more pretty and stand out
    private final Color background = new Color(7, 28, 24); // Deep emerald
    private final Color surface = new Color(16, 53, 43); // Dark green cells
    private final Color border = new Color(28, 73, 59); // Emerald borders
    private final Color muted = new Color(142, 214, 179); // Soft mint
    private final Color xColor = new Color(214, 185, 120); // Champagne gold
    private final Color oColor = new Color(142, 214, 179); // Mint green

    private final Color headingColor = new Color(245, 235, 209); // Warm ivory
    private final Color accent = new Color(214, 185, 120); // Gold accent

    // To Mark the winning combination on the board
    private JPanel grid;

    /**
     * Mark a position (cell) with a player (X or O)
     */
    public void setCell(int position, int player) {
        // TASK 1 : Mark a specific cell on the game board with the symbol of the
        // current player (X or O).

        /*
         * Description of important methods and variables that might come in handy while
         * writing code for Task !
         * 
         * 1. cells : A 9-element array
         * To determine the current cell on which the player clicked, we can use array
         * traversing (cells[position])
         * as we got "position" as the parameter to this method.
         * 
         * 2. Player variables : PLAYER_O & PLAYER_X (As defined in TicTacToe.java by
         * profesor)
         * We use the same variable (TicTacToe.PLAYER_O) to avoid redundency of
         * variables.
         * 
         * 3. setLabel : method of the button class used to set the label of a field
         * button
         * We accessed button through cells (decsribed in 1) to change their label
         * according to player using conditional statements.
         */
        if (player == TicTacToe.PLAYER_O) {
            // Setting oColor which was unused
            cells[position].setForeground(oColor);
            cells[position].setLabel("O");
        } else if (player == TicTacToe.PLAYER_X) {
            cells[position].setForeground(xColor);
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
        
        //Changing to new color theme
        heading.setForeground(headingColor);

        heading.setFont(new Font("SansSerif", Font.BOLD, 29));
        modeLabel.setForeground(muted);
        modeLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
        status.setForeground(new Color(226, 232, 240));
        status.setFont(new Font("SansSerif", Font.PLAIN, 16));
        header.add(heading);
        header.add(modeLabel);
        header.add(status);
        root.add(header, BorderLayout.NORTH);

        // Creating the game grid and overriding paintChildren() to draw the winning
        // line
        // after all cell buttons have been rendered, ensuring that the line appears on
        // top.
        grid = new JPanel(new GridLayout(3, 3, 10, 10)) {
            private static final long serialVersionUID = 1L;

            @Override
            protected void paintChildren(Graphics g) {
                // Calling the original method first to render all child components (cell
                // buttons).
                super.paintChildren(g);

                // The winning line is drawn afterwards so that it remains visible above the
                // buttons.
                drawWinningLine(g);
            }
        };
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

        // Adding save & load button to displaye player
        controls.add(save);
        controls.add(load);

        root.add(controls, BorderLayout.SOUTH);
        setMinimumSize(new Dimension(380, 500));
        setSize(490, 610);
        setLocationRelativeTo(null);
    }

    /** Set up the control buttons */
    private JButton control(String title) {
        JButton button = new JButton(title);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        
        //setting colors as of new theme for the buttons
        button.setForeground(headingColor);
        button.setBackground(new Color(28, 73, 59));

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
        if (answer != JFileChooser.APPROVE_OPTION)
            return;
        try {
            String path = chooser.getSelectedFile().getPath();
            if (loading)
                game.loadGame(path);
            else
                game.saveGame(path);
        } catch (java.io.IOException ex) {
            System.out.println("File operation failed: " + ex.getMessage());
        }
    }

    /** clear the field */
    public void clear() {
        for (CellButton cell : cells)
            cell.setLabel("");

        // Clearing all cell labels and repainting the grid to remove any previous
        // winning line.
        grid.repaint();
    }

    /** just a small adapter */
    private static final long serialVersionUID = 1L;

    private static class CellButton extends JButton {
        private static final long serialVersionUID = 1L;

        CellButton() {
            super("");
        }

        public void setLabel(String label) {
            setText(label);
        }
    }

    // Method to refresh the game grid whenever the winning positions are updated.
    // This triggers paintChildren() again, allowing the winning line to be
    // displayed.

    public void repaintWinningLine() {
        grid.repaint();
    }

    // Task 2: Additional Feature - Visually highlight the winning combination.

    // This method retrieves the winning cell positions from TicTacToe.java
    // and draws a red line connecting the centres of the first and last winning
    // cells.

    private void drawWinningLine(Graphics g) {
        int[] positions = game.getWinningPositions();

        if (positions == null) {
            return;
        }

        Graphics2D g2d = (Graphics2D) g.create();

        g2d.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Setting the line colour and thickness, including rounded edges as of new color theme.
        g2d.setColor(accent);
        g2d.setStroke(new BasicStroke(7, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Getting the dimensions and coordinates of the first and last winning cells.
        Rectangle first = cells[positions[0]].getBounds();
        Rectangle last = cells[positions[2]].getBounds();

        // Calculating the centre coordinates of the first & last winning cell.
        int x1 = first.x + first.width / 2;
        int y1 = first.y + first.height / 2;
        int x2 = last.x + last.width / 2;
        int y2 = last.y + last.height / 2;

        // Drawing a straight line between the centres of the two cells.
        g2d.drawLine(x1, y1, x2, y2);

        // Releasing the copied graphics context after drawing is completed.
        g2d.dispose();
    }
}
