
public class Knight extends Piece {
    public Knight(PieceColor color) {
        super(color, new KnightMovement());
    }

    @Override
    public String getName() {
        return "Knight";
    }
}
