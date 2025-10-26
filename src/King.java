public class King extends Piece {
    public King(PieceColor color) {
        super(color, new KingMovement());
    }

    @Override
    public String getName() {
        return "King";
    }
}