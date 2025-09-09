package Ex06;

public class Regulator {
    private final Thermometer thermometer;
    private final Heater heater;

    public Regulator(Thermometer thermometer, Heater heater) {
        this.thermometer = thermometer;
        this.heater = heater;
    }

    public void regulate(double minTemp, double maxTemp) {
        double currentTemp = thermometer.read();
        System.out.println("Current temperature: " + currentTemp);

        if (currentTemp < minTemp) {
            heater.engage();
        } else if (currentTemp > maxTemp) {
            heater.disengage();
        } else {
            System.out.println("Temperature is within range.");
        }
    }
}
