public class Queen extends Piece {
    public Queen(PieceColor color) {
        super(color, new QueenMovement());
    }

    @Override
    public String getName() {
        return "Queen";
    }
}