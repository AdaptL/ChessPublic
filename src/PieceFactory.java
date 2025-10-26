public class PieceFactory {

    public static Piece createPiece(String type, PieceColor color) {
        return switch (type.toLowerCase()) {
            case "pawn" -> new Pawn(color);
            case "knight" -> new Knight(color);
            case "bishop" -> new Bishop(color);
            case "rook" -> new Rook(color);
            case "queen" -> new Queen(color);
            case "king" -> new King(color);
            default -> throw new IllegalArgumentException("Invalid piece type: " + type);
        };
    }
}
