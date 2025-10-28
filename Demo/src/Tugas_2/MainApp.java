package Tugas_2;

public class MainApp {
    public static void main(String[] args) {
        ParkingSession session = new ParkingSession(8.0, 11.5);
        ParkingSystem park = new ParkingSystem("B 5069 BLP", session);

        park.displayParkingReport();
        park.calculateFee();
    }
}
