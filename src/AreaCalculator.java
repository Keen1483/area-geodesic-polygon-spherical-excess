import java.util.List;

public class AreaCalculator {

    private static final double EARTH_RADIUS = 6371000;

    public static double calculateAreaSquareMeters(List<GPSCoordinate> coordinates) {
        if (coordinates == null || coordinates.size() < 3) {
            return 0.0;
        }

        int n = coordinates.size();
        double area = 0.0;

        for (int i = 0; i < n; i++) {
            GPSCoordinate p1 = coordinates.get(i);
            GPSCoordinate p2 = coordinates.get((i + 1) % n);

            double lat1 = Math.toRadians(p1.getLatitude());
            double lon1 = Math.toRadians(p1.getLongitude());
            double lat2 = Math.toRadians(p2.getLatitude());
            double lon2 = Math.toRadians(p2.getLongitude());

            area += (lon2 - lon1) * (2 + Math.sin(lat1) + Math.sin(lat2));
        }

        area = Math.abs(area * EARTH_RADIUS * EARTH_RADIUS / 2.0);

        return area;
    }

    public static double calculateDistance(GPSCoordinate coord1, GPSCoordinate coord2) {
        double lat1 = Math.toRadians(coord1.getLatitude());
        double lon1 = Math.toRadians(coord1.getLongitude());
        double lat2 = Math.toRadians(coord2.getLatitude());
        double lon2 = Math.toRadians(coord2.getLongitude());

        double dLat = lat2 - lat1;
        double dLon = lon2 - lon1;

        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(lat1) * Math.cos(lat2) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);

        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));

        return EARTH_RADIUS * c;
    }

    public static String formatArea(double areaSquareMeters) {
        if (areaSquareMeters < 10000) {
            return String.format("%.2f m²", areaSquareMeters);
        } else {
            double hectares = areaSquareMeters / 10000.0;
            return String.format("%.2f ha (%.2f m²)", hectares, areaSquareMeters);
        }
    }
}
