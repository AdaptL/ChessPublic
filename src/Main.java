import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Player white = new Player("Alice", PieceColor.WHITE, new ArrayList<>());
        Player black = new Player("Bob", PieceColor.BLACK, new ArrayList<>());

        Application app = new Application(white, black);
        app.run();
    }
}
