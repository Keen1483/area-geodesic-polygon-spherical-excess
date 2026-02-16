import java.util.List;

public class Main {
    public static void main(String[] args) {

        List<GPSCoordinate> polygon = List.of(
                new GPSCoordinate(3.899792, 11.523022),
                new GPSCoordinate(3.913930, 11.524018),
                new GPSCoordinate(3.912703, 11.535203),
                new GPSCoordinate(3.904144, 11.532831)
        );

        final double area = AreaCalculator.calculateAreaSquareMeters(polygon);
        System.out.println(AreaCalculator.formatArea(area));
    }
}
