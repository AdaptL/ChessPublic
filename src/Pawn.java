public class Pawn extends Piece {
    public Pawn(PieceColor color) {
        super(color, new PawnMovement());
    }

    @Override
    public String getName() {
        return "Pawn";
    }
}