import java.util.Scanner;

public class ConsoleInputProvider implements InputProvider {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public String getInput(String prompt) {
        System.out.println(prompt);
        return scanner.nextLine();
    }
}
