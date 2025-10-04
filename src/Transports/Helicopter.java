package Transports;

public class Helicopter extends Transport{
    public Helicopter(double speed, double distance) {
        super(speed, distance);
    }

    @Override
    public String toString() {
         return "Helicopter " + super.toString();
    }
}
