package Transports;

public class Yacht extends Transport{
    public Yacht(double speed, double distance) {
        super(speed, distance);
    }

    @Override
    public String toString() {
         return "Yacht " + super.toString();
    }
}
