import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==================================");
        System.out.println(" SMART WEATHER MONITORING SYSTEM");
        System.out.println("==================================");

        System.out.print("Enter city name: ");
        String city = scanner.nextLine().trim();

        if (city.isEmpty()) {
            System.out.println("Please enter a valid city name.");
            scanner.close();
            return;
        }

        WeatherService service = new WeatherService();
        WeatherMonitor monitor = new WeatherMonitor();

        try {
            System.out.println("\nFetching live weather data...");

            WeatherData data = service.getWeather(city);

            data.displayWeather();

            monitor.checkWeather(data);

            System.out.println("\nWeather monitoring completed.");

        } catch (Exception e) {
            System.out.println("\nUnable to fetch weather data.");
            System.out.println("Reason: " + e.getMessage());
            System.out.println("Please check your internet connection and city name.");
        }

        scanner.close();
    }
}
