public class WeatherMonitor {

    private WeatherAlert[] alerts;

    public WeatherMonitor() {

        alerts = new WeatherAlert[] {
            new TemperatureAlert(),
            new HumidityAlert(),
            new WindAlert()
        };
    }

    public void checkWeather(WeatherData data) {

        System.out.println("\n------ WEATHER ALERTS ------");

        for (WeatherAlert alert : alerts) {
            alert.generateAlert(data);
        }
    }
}

