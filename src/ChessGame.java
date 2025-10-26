public class ChessGame {
    private GameState state;
    private Board board;
    private Player whitePlayer;
    private Player blackPlayer;
    private Player currentPlayer;
    private CommandInvoker commandInvoker;

    public ChessGame(Player whitePlayer, Player blackPlayer) {
        this.whitePlayer = whitePlayer;
        this.blackPlayer = blackPlayer;
        this.currentPlayer = whitePlayer;
        this.board = new Board();
        this.commandInvoker = new CommandInvoker();
        this.state = new SetupState();  // initial state
        this.state.enterState(this);
    }

    public void setupBoard() {
        // White pieces
        board.placePiece(PieceFactory.createPiece("rook", PieceColor.WHITE), new Position(0, 0));
        board.placePiece(PieceFactory.createPiece("knight", PieceColor.WHITE), new Position(0, 1));
        board.placePiece(PieceFactory.createPiece("bishop", PieceColor.WHITE), new Position(0, 2));
        board.placePiece(PieceFactory.createPiece("queen", PieceColor.WHITE), new Position(0, 3));
        board.placePiece(PieceFactory.createPiece("king", PieceColor.WHITE), new Position(0, 4));
        board.placePiece(PieceFactory.createPiece("bishop", PieceColor.WHITE), new Position(0, 5));
        board.placePiece(PieceFactory.createPiece("knight", PieceColor.WHITE), new Position(0, 6));
        board.placePiece(PieceFactory.createPiece("rook", PieceColor.WHITE), new Position(0, 7));

        // White pawns
        for (int col = 0; col < 8; col++) {
            board.placePiece(PieceFactory.createPiece("pawn", PieceColor.WHITE), new Position(1, col));
        }

        // Black pieces
        board.placePiece(PieceFactory.createPiece("rook", PieceColor.BLACK), new Position(7, 0));
        board.placePiece(PieceFactory.createPiece("knight", PieceColor.BLACK), new Position(7, 1));
        board.placePiece(PieceFactory.createPiece("bishop", PieceColor.BLACK), new Position(7, 2));
        board.placePiece(PieceFactory.createPiece("queen", PieceColor.BLACK), new Position(7, 3));
        board.placePiece(PieceFactory.createPiece("king", PieceColor.BLACK), new Position(7, 4));
        board.placePiece(PieceFactory.createPiece("bishop", PieceColor.BLACK), new Position(7, 5));
        board.placePiece(PieceFactory.createPiece("knight", PieceColor.BLACK), new Position(7, 6));
        board.placePiece(PieceFactory.createPiece("rook", PieceColor.BLACK), new Position(7, 7));

        // Black pawns
        for (int col = 0; col < 8; col++) {
            board.placePiece(PieceFactory.createPiece("pawn", PieceColor.BLACK), new Position(6, col));
        }
    }


    public void setState(GameState state) {
        this.state = state;
        state.enterState(this);
    }

    public GameState getState() {
        return state;
    }

    public Board getBoard() {
        return board;
    }

    public CommandInvoker getCommandInvoker() {
        return commandInvoker;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void switchPlayer() {
        currentPlayer = (currentPlayer == whitePlayer) ? blackPlayer : whitePlayer;
    }

    // Placeholder: check for checkmate
    public boolean isCheckmate() {
        return false;
    }

    // Delegate moves to current state
    public void makeMove(Position from, Position to) {
        state.makeMove(this, from, to);
    }

    public void nextState() {
        state.nextState(this);
    }
}
