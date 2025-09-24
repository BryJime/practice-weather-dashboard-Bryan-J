package com.example.WeatherDashboard;



import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.client.RestTemplate;

import java.util.Arrays;
import java.util.Scanner;

@SpringBootApplication
public class WeatherDashboardApplication {

	private static final Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		mainMenu();
	}


	public static void mainMenu() {
        label:
        while (true) {
            System.out.println("--------------------------------");
            System.out.println(" Main Menu");
            System.out.println("--------------------------------");
            System.out.println("Select A City:   ");
            System.out.println("1. Kansas City");
            System.out.println("2. Chicago");
            System.out.println("3. Dallas");
            System.out.println("4. Exit");

            String choice = scanner.nextLine();



switch (choice) {
case "1":
// Print Kansas City Data
getDataByCoord(39.0997, -94.5786);
break;
case "2":
// Print Chicago Data
getDataByCoord(41.88, -87.63);
break;
case "3":
// Print Dallas Data
getDataByCoord(32.783060, -96.806500);
break;
case "4":
System.out.println("Goodbye!");
break label;
default:
System.out.println("Invalid choice. Please try again.");
break;
}
        }
    }

	public static void getDataByCoord(double lat, double lon) {


        try {
            RestTemplate restTemplate = new RestTemplate();
            String url = "https://api.openweathermap.org/data/2.5/weather?lat=" + lat + "&lon=" + lon + "&appid=adb89d51d2aa3399b08189c992ebce59";
            WeatherData weatherData = restTemplate.getForObject(url, WeatherData.class);

            System.out.println("Weather Data: " + weatherData.toString());

        } catch(Exception e) {
            System.out.println("Could not get data!");
        }

	}



}
