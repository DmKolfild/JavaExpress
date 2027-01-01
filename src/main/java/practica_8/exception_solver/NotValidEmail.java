package practica_8.exception_solver;

public class NotValidEmail extends RuntimeException {
    public NotValidEmail(String message) {
        super(message);
    }
}
