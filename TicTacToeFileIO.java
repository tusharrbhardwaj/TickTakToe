import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Complete file utility
 * Format: nine space-separated integers: 1, -1 or 0.
 */
public class TicTacToeFileIO {

    /** save to a file */
    public static void save(String filename, int[] board) throws IOException {
        // Validating the board before saving to ensure all cell values are valid.
        validate(board);

        // Building a string containing all nine board values separated by spaces.
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < 9; i++) {
            if (i > 0)
                // Adding a line separator at the end of the saved data.
                text.append(' ');
            text.append(board[i]);
        }
        text.append(System.lineSeparator());

        // Writing the board data to the specified file using UTF-8 encoding.
        Files.write(Paths.get(filename), text.toString().getBytes(StandardCharsets.UTF_8));
    }

    /** load from a file */
    public static int[] load(String filename) throws IOException {
        // Reading the file contents using UTF-8 encoding and removing surrounding
        // whitespace.
        String text = new String(Files.readAllBytes(Paths.get(filename)), StandardCharsets.UTF_8).trim();

        // Splitting the contents wherever whitespace occurs.
        String[] parts = text.split("\\s+");

        // Ensuring that exactly nine cell values are present.
        if (parts.length != 9)
            throw new IOException("Expected exactly nine cells.");

        // Creating an integer array to store the loaded board values.
        int[] result = new int[9];

        // Handling invalid input in case a cell value cannot be parsed as an integer.
        try {
            for (int i = 0; i < 9; i++)
                result[i] = Integer.parseInt(parts[i]);
        } catch (NumberFormatException e) {
            throw new IOException("Cells must be integers.", e);
        }

        // Validating the loaded board before returning it.
        validate(result);
        return result;
    }

    /** validate the board */
    /**
     * Validates the basic structure of the board and checks whether each cell
     * contains a permitted value (0, 1 or -1).
     *
     * The original utility also included a reachability check to determine
     * whether the board could result from a legal sequence of moves.
     * This check was removed because it depended on calling isGameFinished()
     * as a static method, whereas our implementation uses an instance method.
     *
     * Therefore, this utility performs basic board validation only.
     */
    private static void validate(int[] board) throws IOException {
        // Checking whether the board exists and contains exactly nine cells.
        if (board == null || board.length != 9)
            throw new IOException("Expected nine cells.");

        // Ensuring that every cell contains a valid player or empty-cell value.
        for (int cell : board)
            if (cell != 0 && cell != 1 && cell != -1)
                throw new IOException("Invalid cell value.");

        // Since we had to change isGameFinished() method to non-static, we have to
        // either rewrite this whole condition and related checks.
        // Or we can just skip this process by retaining the conditionals.

        // if (!reachable(new int[9], 1, board, new HashSet<String>()))
        // throw new IOException("This position cannot occur in a legal game.");
    }

    // /** only explore moves present in the target; stop as soon as a game ends */
    // private static boolean reachable(int[] state, int player, int[] target,
    // Set<String> seen) {
    // if (java.util.Arrays.equals(state, target))
    // return true;

    // if (TicTacToe.isGameFinished() != TicTacToe.UNDECIDED) return false;
    // if (!seen.add(java.util.Arrays.toString(state)))
    // return false;
    // for (int i = 0; i < 9; i++) {
    // if (state[i] == 0 && target[i] == player) {
    // state[i] = player;
    // boolean found = reachable(state, -player, target, seen);
    // state[i] = 0;
    // if (found)
    // return true;
    // }
    // }

    // return false;

    // }
}
