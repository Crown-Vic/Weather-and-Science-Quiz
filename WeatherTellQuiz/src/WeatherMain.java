import org.json.JSONObject;

public class WeatherMain {

    public static void main(String[] args) throws Exception {

        System.out.println("Welcome, please enter a latitude and longitude to get the weather.");
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter latitude: ");
        double latitude = scanner.nextDouble();
        System.out.print("Enter longitude: ");
        double longitude = scanner.nextDouble();
        scanner.close();
        //From here it'd make a call to WeatherDataGet with the inputted latitude and longitude.
        //After the weather data is recieved, it'd print all the parameters out alongside lat and long.
        //Following that, it would ask if you want to take a quiz and that is where QuizDataGet is called
        //Also a separate method for randomizing the weather-specific questions and the answers would be made.
        //Currently it will just return your current lat, long, and the weather data printed out with the preset... for now
        System.out.println("Latitude: " + latitude);
        System.out.println("Longitude: " + longitude);
        WeatherDataGet weatherDataGet = new WeatherDataGet();
        JSONObject weatherData = weatherDataGet.getWeatherData();
        if (weatherData != null) {
            System.out.println("Weather data received!");
            System.out.println(weatherData.toString(4));
        } else {
            System.out.println("Weather data not received.");
        }
        //Also here it will print out the quiz data. This will later be turned into the full quiz with 10 questions mentioned before.
        System.out.println("Here is quiz data as well.");
        QuizDataGet quizDataGet = new QuizDataGet();
        JSONObject quizData = quizDataGet.getQuizData();
        if (quizData != null) {
            System.out.println("Quiz data received!");
            System.out.println(quizData.toString(4));
        } else {
            System.out.println("Quiz data not received.");
        }

    }
}