public class MoveCommand implements Command {
    private Board board;
    private Position from;
    private Position to;
    private Piece movedPiece;
    private Piece capturedPiece; // Store captured piece for undo

    public MoveCommand(Board board, Position from, Position to) {
        this.board = board;
        this.from = from;
        this.to = to;
    }

    @Override
    public void execute() {
        movedPiece = board.getCell(from).getPiece();
        capturedPiece = board.getCell(to).getPiece();

        // High-level move
        board.getCell(to).setPiece(movedPiece);
        board.getCell(from).setPiece(null);
    }

    @Override
    public void undo() {
        // Revert move
        board.getCell(from).setPiece(movedPiece);
        board.getCell(to).setPiece(capturedPiece);
    }
}
