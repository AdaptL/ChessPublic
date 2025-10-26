public class SetupState implements GameState {

    @Override
    public void enterState(ChessGame game) {
        System.out.println("Entering Setup State: placing pieces...");
        // High-level: place pieces for both players
        game.setupBoard();
    }

    @Override
    public void makeMove(ChessGame game, Position from, Position to) {
        System.out.println("Cannot make moves during setup!");
    }

    @Override
    public void nextState(ChessGame game) {
        game.setState(new InProgressState());
    }

    @Override
    public String getStateName() {
        return "SetupState";
    }
}
