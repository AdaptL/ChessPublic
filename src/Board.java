public class Board {
    private Cell[][] cells;

    public Board() {
        cells = new Cell[8][8];
        initializeBoard();
    }

    private void initializeBoard() {
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                cells[row][col] = new Cell(new Position(row, col));
            }
        }
    }

    public Cell getCell(Position position) {
        return cells[position.getRow()][position.getColumn()];
    }

    // Optional: high-level helper to place a piece
    public void placePiece(Piece piece, Position position) {
        getCell(position).setPiece(piece);
    }
}
