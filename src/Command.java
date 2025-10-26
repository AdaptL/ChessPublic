public interface Command {
    void execute();  // Perform the action
    void undo();     // Undo the action
}
