import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class WeatherService {

    private HttpClient client;

    public WeatherService() {
        client = HttpClient.newHttpClient();
    }

    public WeatherData getWeather(String city)
            throws Exception {

        // Find city coordinates
        String geoURL =
            "https://geocoding-api.open-meteo.com/v1/search?name="
            + java.net.URLEncoder.encode(
                city, java.nio.charset.StandardCharsets.UTF_8)
            + "&count=1&language=en&format=json";

        HttpRequest geoRequest = HttpRequest.newBuilder()
                .uri(URI.create(geoURL))
                .GET()
                .build();

        HttpResponse<String> geoResponse =
                client.send(geoRequest,
                HttpResponse.BodyHandlers.ofString());

        String geo = geoResponse.body();

        double latitude = extract(geo, "latitude");
        double longitude = extract(geo, "longitude");

        if (Double.isNaN(latitude) ||
            Double.isNaN(longitude)) {
            throw new Exception("City not found!");
        }

        // Fetch live weather
        String weatherURL =
            "https://api.open-meteo.com/v1/forecast"
            + "?latitude=" + latitude
            + "&longitude=" + longitude
            + "&current=temperature_2m,relative_humidity_2m,wind_speed_10m";

        HttpRequest weatherRequest = HttpRequest.newBuilder()
                .uri(URI.create(weatherURL))
                .GET()
                .build();

        HttpResponse<String> weatherResponse =
                client.send(weatherRequest,
                HttpResponse.BodyHandlers.ofString());

        String weather = weatherResponse.body();

        double temperature = extract(weather, "temperature_2m");
        double humidity = extract(weather, "relative_humidity_2m");
        double windSpeed = extract(weather, "wind_speed_10m");

        if (Double.isNaN(temperature) ||
            Double.isNaN(humidity) ||
            Double.isNaN(windSpeed)) {
            throw new Exception("Weather data unavailable!");
        }

        return new WeatherData(city, temperature,
                (int) humidity, windSpeed);
    }

    private double extract(String json, String key) {

        Pattern pattern = Pattern.compile(
            "\"" + key + "\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)"
        );

        Matcher matcher = pattern.matcher(json);

        if (matcher.find()) {
            return Double.parseDouble(matcher.group(1));
        }

        return Double.NaN;
    }
}


