package Tugas_2;

/**
 * Kelas ParkingSystem digunakan untuk mengelola data parkir
 * dan menghitung biaya berdasarkan durasi parkir.
 */
public class ParkingSystem {

    private String plateNumber;
    private static final double RATE_PER_HOUR = 3000;
    private ParkingSession session;

    /**
     * Membuat objek ParkingSystem baru.
     *
     * @param plateNumber nomor plat kendaraan
     * @param session data sesi parkir kendaraan
     */
    public ParkingSystem(String plateNumber, ParkingSession session) {
        this.plateNumber = plateNumber;
        this.session = session;
    }

    /** Mengambil nomor plat kendaraan */
    public String getPlateNumber() {
        return plateNumber;
    }

    /** Mengatur nomor plat kendaraan */
    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    /** Mengambil tarif parkir per jam */
    private double getParkingRate() {
        return RATE_PER_HOUR;
    }

    /** Menghitung dan menampilkan total biaya parkir
     * tambah fitur denda
     * */
    public void calculateFee() {
        double total = session.getDuration() * getParkingRate();

        // 🔹 Fitur tambahan sederhana: biaya denda jika lebih dari 5 jam
        if (session.getDuration() > 5) {
            total += 2000;
            System.out.println("Denda Rp2000 karena durasi lebih dari 5 jam.");
        }

        System.out.println("Total biaya parkir: Rp" + total);
    }


    /** Menampilkan laporan data parkir kendaraan */
    public void displayParkingReport() {
        System.out.println("Nomor Plat  : " + plateNumber);
        System.out.println("Waktu Masuk : " + session.getEntryTime());
        System.out.println("Waktu Keluar: " + session.getExitTime());
        System.out.println("Durasi      : " + session.getDuration() + " jam");
    }
}

/**
 * Kelas ParkingSession digunakan untuk menyimpan waktu masuk dan keluar kendaraan.
 */
class ParkingSession {
    private double entryTime;
    private double exitTime;

    /**
     * Membuat objek ParkingSession baru.
     * @param entryTime waktu kendaraan masuk (jam)
     * @param exitTime waktu kendaraan keluar (jam)
     */
    public ParkingSession(double entryTime, double exitTime) {
        this.entryTime = entryTime;
        this.exitTime = exitTime;
    }

    /** Mengambil lama durasi parkir dalam jam */
    public double getDuration() {
        return exitTime - entryTime;
    }

    /** Mengambil waktu masuk kendaraan */
    public double getEntryTime() {
        return entryTime;
    }

    /** Mengambil waktu keluar kendaraan */
    public double getExitTime() {
        return exitTime;
    }
}
/**
 * Kelas utama untuk menjalankan program sistem parkir.
 */
class Main {
}
