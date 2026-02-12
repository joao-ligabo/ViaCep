package Exception;

public class CepNotFoundException extends RuntimeException {

    private String message;

    public CepNotFoundException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
