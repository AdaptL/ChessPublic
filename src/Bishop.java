public class Bishop extends Piece {
    public Bishop(PieceColor color) {
        super(color, new BishopMovement());
    }

    @Override
    public String getName() {
        return "Bishop";
    }
}
