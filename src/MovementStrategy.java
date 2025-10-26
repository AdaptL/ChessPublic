import java.util.List;

public interface MovementStrategy {
    // Returns a list of possible positions this piece can move to
    List<Position> getPossibleMoves(Position currentPosition, Board board);
}
