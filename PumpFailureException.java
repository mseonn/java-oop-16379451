package story;
public final class PumpFailureException extends Exception {
    private static final long serialVersionUID = 1L;
    public PumpFailureException(String detail) { super(detail); }
    @Override public String getMessage() { return "Насос не работает: " + super.getMessage(); }
}
