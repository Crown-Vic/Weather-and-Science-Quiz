import org.json.JSONObject;

public class WeatherMain {

    public static void main(String[] args) throws Exception {

        System.out.println("Welcome, please enter a latitude and longitude to get the weather.");
        try (java.util.Scanner scanner = new java.util.Scanner(System.in)) {
                System.out.print("Enter latitude: ");
                double latitude = scanner.nextDouble();
                System.out.print("Enter longitude: ");
                double longitude = scanner.nextDouble();
                scanner.nextLine();
        
            if (latitude < -90 || latitude > 90) {
                System.out.println("Invalid latitude. Please enter a value between -90 and 90.");
                return;
            }
            if (longitude < -180 || longitude > 180) {
                System.out.println("Invalid longitude. Please enter a value between -180 and 180.");
                return;
            }

            System.out.println("Latitude: " + latitude);
            System.out.println("Longitude: " + longitude);
            WeatherDataGet weatherDataGet = new WeatherDataGet();
            JSONObject weatherData = weatherDataGet.getWeatherData(latitude, longitude);
            System.out.println("Weather data received!");

            JSONObject current = weatherData.getJSONObject("current");
                System.out.println("Time: " + current.getString("time"));
                System.out.println("Current temperature: " + current.getDouble("temperature_2m"));
                System.out.println("Current apparent temperature: " + current.getDouble("apparent_temperature"));
                System.out.println("Current wind speed: " + current.getDouble("wind_speed_10m"));
                System.out.println("Current precipitation: " + current.getDouble("precipitation"));

            JSONObject daily = weatherData.getJSONObject("daily");
                System.out.println("Max temperature: " + daily.getJSONArray("temperature_2m_max"));
                System.out.println("Min temperature: " + daily.getJSONArray("temperature_2m_min"));
                System.out.println("Max wind speed: " + daily.getJSONArray("wind_speed_10m_max"));
                System.out.println("Max precipitation probability: " + daily.getJSONArray("precipitation_probability_max"));
                System.out.println("Sunrise: " + daily.getJSONArray("sunrise"));
                System.out.println("Sunset: " + daily.getJSONArray("sunset"));

            System.out.println("Do you want to take a quiz about this weather and other natural sciences? (y/n)");
            String takeQuiz = scanner.nextLine().trim();

            if (!takeQuiz.equalsIgnoreCase("y")) {
                System.out.println("Okay.");
                return;
            }
                QuizDataGet quizDataGet = new QuizDataGet();
            JSONObject quizData = quizDataGet.getQuizData();
            if (quizData != null) {
                System.out.println("Quiz data received!");
                int userScore = 0;

                System.out.println("Here are the quiz questions:");
                for (int i = 0; i < quizData.getJSONArray("results").length(); i++) {
                    JSONObject question = quizData.getJSONArray("results").getJSONObject(i);
                    System.out.println((i + 1) + ". " + question.getString("question"));
                    System.out.println("   a. " + question.getJSONArray("incorrect_answers").getString(0));
                    System.out.println("   b. " + question.getString("correct_answer"));
                    System.out.println("   c. " + question.getJSONArray("incorrect_answers").getString(1));
                    System.out.println("   d. " + question.getJSONArray("incorrect_answers").getString(2));
                    System.out.println("Enter your answer (a, b, c, or d): ");
                    String userAnswer = scanner.nextLine().trim();
                    if (userAnswer.equalsIgnoreCase("b")) {
                        System.out.println("Correct!");
                        userScore++;
                    } else {
                        System.out.println("Incorrect. The correct answer is: " + question.getString("correct_answer"));
                    }
                }
                System.out.println("Your score: " + userScore + "/" + quizData.getJSONArray("results").length());
            } else {
                System.out.println("Quiz data not received.");
            }

        }
    }
}