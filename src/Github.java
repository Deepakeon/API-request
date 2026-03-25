import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class Github {

    public void fetchActivity(String username){
        try{
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder().GET().uri(new URI("https://api.github.com/users/" + username + "/events")).header("Accept", "application/vnd.github+json").build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println(response.body());
        }catch(IOException | InterruptedException | URISyntaxException e){
            System.out.println(e.getMessage());
        }
    }
}
