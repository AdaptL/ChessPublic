public class PlayerInputHandler {
    private InputProvider inputProvider;

    public PlayerInputHandler(InputProvider inputProvider) {
        this.inputProvider = inputProvider;
    }

    public Position getPosition(String prompt) {
        String input;
        int row = -1, col = -1;

        while (true) {
            input = inputProvider.getInput(prompt).trim();
            if (input.length() == 2) {
                char columnChar = Character.toUpperCase(input.charAt(0));
                char rowChar = input.charAt(1);
                if (columnChar >= 'A' && columnChar <= 'H' && rowChar >= '1' && rowChar <= '8') {
                    col = columnChar - 'A';
                    row = 8 - (rowChar - '0');
                    break;
                }
            }
            System.out.println("Invalid input. Example: E2");
        }

        return new Position(row, col);
    }
}
