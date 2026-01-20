/*import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

class Persona {
    String nombre = "Juan";
    String apellidos = "Pérez";
}

public class Main {
    public static void main(String[] args) throws Exception {
        Persona persona = new Persona();
        String json = new Gson().toJson(persona); // Serialización

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost/microservicios/receptor.php"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        client.send(request, HttpResponse.BodyHandlers.ofString());
    }
}*/
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
public class Main {
    public static void main(String[] args) {
        try {
            URL url = new URL("http://localhost/microservicios/receptor.php");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/json");

            String jsonInput = "{\"nombre\":\"Juan\", \"edad\":30}";

            try (OutputStream os = con.getOutputStream()) {
                byte[] input = jsonInput.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int code = con.getResponseCode();
            System.out.println("Código de respuesta: " + code);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}