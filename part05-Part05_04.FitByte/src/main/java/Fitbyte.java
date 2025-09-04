public class Fitbyte {
    private int age;
    private int restingHeartRate;

    public Fitbyte(int age, int restingHeartRate) {
        this.age = age;
        this.restingHeartRate = restingHeartRate;
    }

    public double maximumHearthRate() {
        return (206.3 - (0.711 * this.age));
    }

    public double targetHeartRate(double percentageOfMaximum) {
        return (maximumHearthRate() - this.restingHeartRate) * (percentageOfMaximum) + this.restingHeartRate;
    }
}
