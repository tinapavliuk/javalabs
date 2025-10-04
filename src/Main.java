import Transports.Transport;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Transport[] array = {
                new Transports.Limousine(60, 180),
                new Transports.Yacht(30, 90),
                new Transports.Helicopter(120, 240)
        };
        for (Transport transport : array) {
            System.out.println(transport);
        }
    }
}