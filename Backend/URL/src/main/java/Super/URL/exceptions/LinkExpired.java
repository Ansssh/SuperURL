package Super.URL.exceptions;

public class LinkExpired extends RuntimeException{
    public LinkExpired(){
        super("Sorry, Link Expired");
    }
}
