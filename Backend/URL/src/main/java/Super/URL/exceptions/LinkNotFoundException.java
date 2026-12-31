package Super.URL.exceptions;

public class LinkNotFoundException extends RuntimeException {
    public LinkNotFoundException(){
        super("Short link not found x_x");
    }
}
