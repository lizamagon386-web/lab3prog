public class CannotMoveException extends RuntimeException{
    public CannotMoveException() {
        super("Вы не можете двигать этот объект");
    }
}
