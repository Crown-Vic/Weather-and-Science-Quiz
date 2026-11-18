import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONObject;

public class QuizDataGet {

    public JSONObject getQuizData() throws Exception {

        String urlString = "https://opentdb.com/api.php?amount=5&category=17&type=multiple";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder(URI.create(urlString)).build();
        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 200) {

            return new JSONObject(response.body());

        } else {

            return null;

        }

    }
}