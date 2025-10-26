import java.util.List;

public abstract class Piece {
    protected PieceColor color;
    protected MovementStrategy movementStrategy;

    public Piece(PieceColor color, MovementStrategy movementStrategy) {
        this.color = color;
        this.movementStrategy = movementStrategy;
    }

    public PieceColor getColor() {
        return color;
    }

    // High-level move generation
    public List<Position> getPossibleMoves(Position currentPosition, Board board) {
        return movementStrategy.getPossibleMoves(currentPosition, board);
    }

    public abstract String getName();
}
