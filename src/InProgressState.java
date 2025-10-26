public class InProgressState implements GameState {

    @Override
    public void enterState(ChessGame game) {
        System.out.println("Game in progress...");
    }

    @Override
    public void makeMove(ChessGame game, Position from, Position to) {
        // High-level move execution via Command pattern
        MoveCommand moveCommand = new MoveCommand(game.getBoard(), from, to);
        game.getCommandInvoker().executeCommand(moveCommand);

        // Placeholder: check for check/checkmate and potentially transition
        if (game.isCheckmate()) {
            nextState(game);
        }
    }

    @Override
    public void nextState(ChessGame game) {
        game.setState(new CheckmateState());
    }

    @Override
    public String getStateName() {
        return "InProgressState";
    }
}
