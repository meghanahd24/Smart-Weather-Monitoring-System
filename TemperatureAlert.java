public class TemperatureAlert extends WeatherAlert {

    @Override
    public void generateAlert(WeatherData data) {

        if (data.getTemperature() > 35) {
            System.out.println("WARNING: High temperature detected!");
        } else {
            System.out.println("Temperature is normal.");
        }
    }
}
