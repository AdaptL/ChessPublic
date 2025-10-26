import java.util.List;

public class Player {
    private String name;
    private PieceColor color;
    private List<Piece> pieces;

    public Player(String name, PieceColor color, List<Piece> pieces) {
        this.name = name;
        this.color = color;
        this.pieces = pieces;
    }

    public String getName() {
        return name;
    }

    public PieceColor getColor() {
        return color;
    }

    public List<Piece> getPieces() {
        return pieces;
    }
}

