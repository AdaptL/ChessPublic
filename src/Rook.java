public class Rook extends Piece {
    public Rook(PieceColor color) {
        super(color, new RookMovement());
    }

    @Override
    public String getName() {
        return "Rook";
    }
}