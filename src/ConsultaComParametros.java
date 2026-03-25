import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ConsultaComParametros {
    public static void main(String[] args) {
        enviarConsulta();
}
    public static void enviarConsulta() {
        String baseUri = "https://apichallenges.eviltester.com/sim/entities";
        String parametros = "?categoria=teste&limite=5";
        String urlFinal = baseUri + parametros;

        try {
            URL url = new URL(urlFinal);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");

            System.out.println("URL Montada: " + urlFinal);

            int status = connection.getResponseCode();
            System.out.println("Status da Resposta: " + status);

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }

            in.close();
            connection.disconnect();

            System.out.println("Corpo da Resposta:");
            System.out.println(response.toString());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}