public class CheckmateState implements GameState {

    @Override
    public void enterState(ChessGame game) {
        System.out.println("Checkmate! Game over.");
        // High-level: announce winner
        System.out.println("Winner: " + game.getCurrentPlayer().getName());
    }

    @Override
    public void makeMove(ChessGame game, Position from, Position to) {
        System.out.println("Game is over. No moves allowed.");
    }

    @Override
    public void nextState(ChessGame game) {
        System.out.println("No further states. Game ended.");
    }

    @Override
    public String getStateName() {
        return "CheckmateState";
    }
}
