public class BoardRenderer {

    public void display(Board board) {
        System.out.println("Current Board:");

        // Print column letters with fixed width
        System.out.print("   "); // spacing for row numbers
        for (char col = 'A'; col <= 'H'; col++) {
            System.out.print(String.format("  %c ", col)); // 3 spaces per cell
        }
        System.out.println();

        for (int row = 0; row < 8; row++) {
            System.out.print((8 - row) + " "); // row numbers from 8 to 1

            for (int col = 0; col < 8; col++) {
                Cell cell = board.getCell(new Position(row, col));
                System.out.print("|"); // left border

                String content;

                if (cell.isEmpty()) {
                    content = " _ "; // empty square, 3 chars
                } else {
                    Piece piece = cell.getPiece();
                    char symbol;

                    switch (piece.getName().toLowerCase()) {
                        case "king" -> symbol = 'K';
                        case "queen" -> symbol = 'Q';
                        case "rook" -> symbol = 'R';
                        case "bishop" -> symbol = 'B';
                        case "knight" -> symbol = 'H';
                        case "pawn" -> symbol = 'P';
                        default -> symbol = '?';
                    }

                    // lowercase for black, uppercase for white
                    if (piece.getColor() == PieceColor.BLACK) {
                        symbol = Character.toLowerCase(symbol);
                    }

                    content = " " + symbol + " "; // center the symbol
                }

                System.out.print(content);
            }
            System.out.println("|"); // right border
        }
    }
}
