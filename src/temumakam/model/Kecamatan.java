package temumakam.model;

public class Kecamatan {
    private final int id;
    private final String nama;
    private final double latitude;
    private final double longitude;

    public Kecamatan(int id, String nama, double latitude, double longitude) {
        this.id = id;
        this.nama = nama;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    @Override
    public String toString() {
        return nama;
    }
}