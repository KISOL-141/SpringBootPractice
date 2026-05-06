package ExceptionPackage;

public class NoEligibleCustomerException extends RuntimeException {
    public NoEligibleCustomerException(String message){
        super(message);
    }
    
}
