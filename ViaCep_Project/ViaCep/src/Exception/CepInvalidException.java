package Exception;

public class CepInvalidException extends RuntimeException {

    private String message;

    public CepInvalidException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return message;
    }
}
