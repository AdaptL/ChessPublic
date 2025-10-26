public class GameController {
    private ChessGame game;

    public GameController(Player whitePlayer, Player blackPlayer) {
        this.game = new ChessGame(whitePlayer, blackPlayer);
    }

    // High-level method to start the game
    public void startGame() {
        System.out.println("Starting Chess Game...");
        game.nextState(); // transition from SetupState to InProgressState
    }

    // High-level method to handle player moves
    public void makeMove(Position from, Position to) {
        game.makeMove(from, to);
        game.switchPlayer(); // switch turns
    }

    // Undo/Redo support
    public void undoMove() {
        game.getCommandInvoker().undo();
    }

    public void redoMove() {
        game.getCommandInvoker().redo();
    }

    // Display current board state (high-level)
    public void displayBoard() {
        System.out.println("Displaying Board:");
        Board board = game.getBoard();
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Cell cell = board.getCell(new Position(row, col));
                if (cell.isEmpty()) {
                    System.out.print("[ ]");
                } else {
                    System.out.print("[" + cell.getPiece().getName().charAt(0) + "]");
                }
            }
            System.out.println();
        }
    }

    public ChessGame getGame() {
        return game;
    }
}
