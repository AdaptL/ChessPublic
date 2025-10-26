public interface GameState {
    void enterState(ChessGame game);  // Called when entering this state
    void makeMove(ChessGame game, Position from, Position to); // Handle player move
    void nextState(ChessGame game);   // Transition to the next state
    String getStateName();             // Optional: for debugging/UI
}
