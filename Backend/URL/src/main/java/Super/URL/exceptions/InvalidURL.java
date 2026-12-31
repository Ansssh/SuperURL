package Super.URL.exceptions;

public class InvalidURL extends RuntimeException{
    public InvalidURL(){
        super("We are sorry, but this link is invalid!");
    }
}
