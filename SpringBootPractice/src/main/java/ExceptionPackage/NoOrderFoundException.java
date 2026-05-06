package ExceptionPackage;

public class NoOrderFoundException extends RuntimeException{
    public NoOrderFoundException(String message){
        super(message);
    }
    
}
