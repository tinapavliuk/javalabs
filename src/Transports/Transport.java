package Transports;

public class Transport {
    private double speed;
    private double distance;

    public void setSpeed(double speed) {
        this.speed = speed;
    }
    public void setDistance(double distance) {
        this.distance = distance;
    }


    public Transport(double speed, double distance) {
        this.speed = speed;
        this.distance = distance;
    }

    public double Time() {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed must be greater than zero");
        }
        return distance / speed;
    }


    @Override
    public String toString() {
        return "{" +
                "speed=" + speed +
                ", distance=" + distance +
                " time=" + Time() +
                '}';
    }
}
