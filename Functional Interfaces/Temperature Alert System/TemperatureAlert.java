public class TemperatureAlert {
    public static void main(String[] args) {

        double currentTemp = 38.5;   // current temperature
        double threshold = 35.0;     // alert threshold

        // Predicate to check if temperature exceeds threshold
        Predicate<Double> isHighTemp = temp -> temp > threshold;

        // Check condition
        if (isHighTemp.test(currentTemp)) {
            System.out.println("⚠️ Alert! Temperature is too high: " + currentTemp);
        } else {
            System.out.println("✅ Temperature is normal: " + currentTemp);
        }
    }
}