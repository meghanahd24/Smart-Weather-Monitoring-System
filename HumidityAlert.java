public class HumidityAlert extends WeatherAlert {

    @Override
    public void generateAlert(WeatherData data) {

        if (data.getHumidity() > 80) {
            System.out.println("WARNING: High humidity detected!");
        } else {
            System.out.println("Humidity is normal.");
        }
    }
}
