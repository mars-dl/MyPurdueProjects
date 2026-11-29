package GUIClasses;

public class ConnectFourGUI {
    //A modified version of ConnectFour to work in a GUI environment

    private String[][] board = new String[6][7];
    private int player = 1;
    //the index of the last dropped peice
    private int x;
    private int y;
    //the current winner, no winner is 0
    private int winner = 0;

    public ConnectFourGUI() {
        initialize();
    }

    /**
     * Gets the y index of the last dropped peice, used for updating GUI visuals
     * @return y
     */
    public int getY() {
        return y;
    }

    public String getPlayer() {
        return "" + player;
    }

    /**
     * Gets a specified row of the board, used for updating GUI visuals
     * @param row
     * @return specified row
     */
    public String getRow(int row) {
        String toReturn = "";
        for (int j = 0; j < board[row].length; j++) {
            toReturn += " [ " + board[y][j] + " ] ";
        }
        return toReturn.trim();
    }

    /**
     * Represents dropping and checking a single peice
     * @param col
     * @return 0 if game proceeds, winner if game ends in a win
     */
    public int play(int col) {
        if (winner == 0 && !checkFull()) {
            dropPeice(col);
            checkRow();
            checkCol();
            checkPositiveDiagonal();
            checkNegativeDiagonal();
            nextTurn();
        }
        if (winner == 0) {
            return 0;
        } else {
            return winner;
        }
    }

    /**
     * Drops a peice onto the board, also keeps track of the index of the last added peice
     */
    private void dropPeice(int col) {
        String peice = "";
        if (player == 1) {
            IO.print("Player 1 (X) - ");
            peice = "X";
        } else if (player == 2) {
            IO.print("Player 2 (O) - ");
            peice = "O";
        }
        x = col;
        for (int row = 1; row < 6; row++) {
            if (!(board[row][col]).equals(".")) {
                board[row - 1][col] = peice;
                y = row - 1;
                break;
            } else if (row == 5) {
                board[row][col] = peice;
                y = row;
            }
        }
    }

    /**
     * Checks the entire row (y) of the added peice to see if there are four of that peice in a row
     * If above is true, winner is set to the current player
     */
    private void checkRow() {
        String line = "";
        String peice = board[y][x];
        int inRow = 0;
        for (String i : board[y]) {
            line += i;
        }

        for (int j = line.indexOf(peice); j < line.length(); j++) {
            if (line.substring(j, j + 1).equals(peice)) {
                inRow++;
            } else {
                inRow = 0;
            }
            if (inRow == 4) {
                winner = player;
                break;
            }
        }
    }

    /**
     * Checks the entire column (x) of the added peice to see if there are four of that peice in a row
     * If above is true, winner is set to the current player
     */
    private void checkCol() {
        String line = "";
        String peice = board[y][x];
        int inRow = 0;
        for (int i = 0; i < board.length; i++) {
            line += board[i][x];
        }

        for (int j = line.indexOf(peice); j < line.length(); j++) {
            if (line.substring(j, j + 1).equals(peice)) {
                inRow++;
            } else {
                inRow = 0;
            }
            if (inRow == 4) {
                winner = player;
                break;
            }
        }
    }

    /**
     * Checks the positive diagional (bottom left to top right) of the added peice
     * If above is true, winner is set to the current player
     */
    private void checkPositiveDiagonal() {
        String line = "";
        String left = "";
        String peice = board[y][x];
        int inRow = 0;

        int i = y + 1;
        int k = x - 1;
        while (i < board.length && k >= 0) {
            left += board[i++][k--];
        }
        for (int l = left.length(); l > 0; l--) {
            line += left.substring(l - 1, l);
        }
        line += peice;
        i = y - 1;
        k = x + 1;
        while (i >= 0 && k <= board[0].length - 1) {
            line += board[i--][k++];
        }

        for (int j = line.indexOf(peice); j < line.length(); j++) {
            if (line.substring(j, j + 1).equals(peice)) {
                inRow++;
            } else {
                inRow = 0;
            }
            if (inRow == 4) {
                winner = player;
                break;
            }
        }
    }

    /**
     * Checks the negative diagional (top left to bottom right) of the added peice
     * If above is true, winner is set to the current player
     */
    private void checkNegativeDiagonal() {
        String line = "";
        String left = "";
        String peice = board[y][x];
        //line += peice;
        int inRow = 0;

        int i = y - 1;
        int k = x - 1;
        while (i > 0 && k >= 0) {
            left += board[i--][k--];
        }
        for (int l = left.length(); l > 0; l--) {
            line += left.substring(l - 1, l);
        }
        line += peice;
        i = y + 1;
        k = x + 1;
        while (i < board.length && k < board[0].length) {
            line += board[i++][k++];
        }

        for (int j = line.indexOf(peice); j < line.length(); j++) {
            if (line.substring(j, j + 1).equals(peice)) {
                inRow++;
            } else {
                inRow = 0;
            }
            if (inRow == 4) {
                winner = player;
                break;
            }
        }
    }

    /**
     * Swaps turn
     */
    private void nextTurn() {
        if (player == 1) {
            player = 2;
        } else {
            player = 1;
        }
    }

    /**
     * Checks if every space on the board is full by checking the first row
     * will return false if not full
     *
     * @return firstLineFull if the first row has no "." in it
     */
    private boolean checkFull() {
        boolean firstLineFull = true;
        for (String i : board[0]) {
            if (i.equals(".")) {
                firstLineFull = false;
            }
        }
        return firstLineFull;
    }

    /**
     * Fills the board, should only be run once
     */
    private void initialize() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ".";
            }
        }
    }
}
