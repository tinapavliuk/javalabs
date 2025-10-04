package Transports;

public class Limousine extends Transport{
    public Limousine(double speed, double distance) {
        super(speed, distance);
    }

    @Override
    public String toString() {
         return "Limousine " + super.toString();
    }
}
