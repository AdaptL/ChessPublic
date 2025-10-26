public class Application {
    private GameController controller;
    private BoardRenderer renderer;
    private PlayerInputHandler inputHandler;

    public Application(Player white, Player black) {
        this.controller = new GameController(white, black);
        this.renderer = new BoardRenderer();
        this.inputHandler = new PlayerInputHandler(new ConsoleInputProvider());
    }

    public void run() {
        controller.startGame();
        boolean gameRunning = true;

        while (gameRunning) {
            renderer.display(controller.getGame().getBoard());
            Player currentPlayer = controller.getGame().getCurrentPlayer();
            System.out.println(currentPlayer.getName() + "'s turn (" + currentPlayer.getColor() + ")");

            Position from = inputHandler.getPosition("Enter the position of the piece to move:");
            Position to = inputHandler.getPosition("Enter the target position:");

            controller.makeMove(from, to);

            if (controller.getGame().getState() instanceof CheckmateState) {
                renderer.display(controller.getGame().getBoard());
                gameRunning = false;
            }
        }

        System.out.println("Game over!");
    }
}
