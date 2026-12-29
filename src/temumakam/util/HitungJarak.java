package temumakam.util;

public final class HitungJarak {
    private static final double RADIUS_BUMI_KM = 6371.0;

    private HitungJarak() {}

    public static double hitung(double lat1, double lon1,
                                double lat2, double lon2) {
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.pow(Math.sin(dLat / 2), 2)
                 + Math.cos(Math.toRadians(lat1))
                 * Math.cos(Math.toRadians(lat2))
                 * Math.pow(Math.sin(dLon / 2), 2);
        return 2 * RADIUS_BUMI_KM * Math.asin(Math.sqrt(a));
    }
}