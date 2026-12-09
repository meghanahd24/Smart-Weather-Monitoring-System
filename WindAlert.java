public class WindAlert extends WeatherAlert {

    @Override
    public void generateAlert(WeatherData data) {

        if (data.getWindSpeed() > 40) {
            System.out.println("WARNING: High wind speed detected!");
        } else {
            System.out.println("Wind speed is normal.");
        }
    }
}

