package marcelo.simuladorentregas.api;

import marcelo.simuladorentregas.config.AppConfig;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class ORSClient {

    private static final String API_KEY = AppConfig.get("api.key");
    private static final String API_URL = AppConfig.get("api.url");

    public static double getDistanceKM(double[] origem, double[] destino) throws IOException {
        URL url = new URL(API_URL + "/v2/directions/driving-car");

        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Authorization", API_KEY);
        conn.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        conn.setRequestProperty("Accept", "application/json");
        conn.setDoOutput(true);

        String jsonInput = String.format("{\"coordinates\": [[%f,%f],[%f,%f]]}",
                origem[1], origem[0], destino[1], destino[0]);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(jsonInput.getBytes(StandardCharsets.UTF_8));
        }

        int status = conn.getResponseCode();
        InputStream inputStream = (status < HttpURLConnection.HTTP_BAD_REQUEST)
                ? conn.getInputStream()
                : conn.getErrorStream();

        String response;
        try (BufferedReader in = new BufferedReader(new InputStreamReader(inputStream))) {
            response = in.lines().collect(Collectors.joining());
        }

        if (status != 200) {
            throw new IOException("Erro da API ORS (" + status + "): " + response);
        }

        String distanceKey = "\"distance\":";
        int start = response.indexOf(distanceKey) + distanceKey.length();
        int end = response.indexOf(",", start);
        double distanciaMetros = Double.parseDouble(response.substring(start, end));
        return distanciaMetros / 1000.0;
    }
}
