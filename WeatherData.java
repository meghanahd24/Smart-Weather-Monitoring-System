public class WeatherData {

    private String city;
    private double temperature;
    private int humidity;
    private double windSpeed;

    // Constructor
    public WeatherData(String city, double temperature,
                       int humidity, double windSpeed) {

        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }

    // Getter methods
    public String getCity() {
        return city;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }

    // Display weather information
    public void displayWeather() {

        System.out.println("\n------ WEATHER REPORT ------");
        System.out.println("City: " + city);
        System.out.println("Temperature: " + temperature + " °C");
        System.out.println("Humidity: " + humidity + "%");
        System.out.println("Wind Speed: " + windSpeed + " km/h");
    }
}


    

