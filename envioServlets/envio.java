import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class envio extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            URL url = new URL("http://localhost/microservicios/receptor.php");
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("POST");
            con.setDoOutput(true);
            con.setRequestProperty("Content-Type", "application/json");

            String jsonInput = "{\"nombre\":\"Juan\", \"apellidos\":\"Jimenez\", \"edad\":30}";

            try (OutputStream os = con.getOutputStream()) {
                byte[] input = jsonInput.getBytes("utf-8");
                os.write(input, 0, input.length);
            }

            int code = con.getResponseCode();

            // Leer respuesta del PHP
            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            String inputLine;
            StringBuilder respuestaPHP = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                respuestaPHP.append(inputLine);
            }
            in.close();

            // Respuesta al navegador
           // response.setContentType("text/plain");
		   response.setContentType("text/html");


            response.getWriter().println("Código de respuesta del PHP: " + code);
            response.getWriter().println("Respuesta del servidor PHP: " + respuestaPHP.toString());

            // Mostrar también en consola
            System.out.println("Respuesta del servidor: " + respuestaPHP.toString());

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}

