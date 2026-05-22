import java.util.Arrays;
import java.util.Locale;

public class Polygon {
    private Point[] points;
    private Style style;
    public Polygon(Point[] points) {
        this(points,new Style("transparent","pink", 1.0));
        //System.arraycopy(points, 0, this.points, 0, points.length);
    }
    public Polygon(Point[] points, Style style) {
        // 1. Tworzymy nową tablicę o tym samym rozmiarze
        this.points = new Point[points.length];
        this.style = style;
        // 2. Przechodzimy przez każdy element i tworzymy NOWY obiekt Point na bazie starego
        for (int i = 0; i < points.length; i++) {
            if (points[i] != null) {
                this.points[i] = new Point(points[i]); // Głęboka kopia obiektu
            }
        }
        //obsluga braku stylu
        if (style == null)
            this.style = new Style("transparent", "black", 1.0);

    }
//    public Polygon(Polygon other) {
//        this.points = other.points; // Bardzo niebezpieczne – oba Polygony używają tej samej tablicy!
//    }

    public Polygon(Polygon other) {
        // 1. Rezerwujemy nową tablicę
        this.points = new Point[other.points.length];

        // 2. Kopiujemy każdy punkt z osobna, tworząc nowe instancje
        for (int i = 0; i < other.points.length; i++) {
            if (other.points[i] != null) {
                this.points[i] = new Point(other.points[i]);
            }
        }
        this.style = other.style;
    }
    public String toSvg(){
        StringBuilder pointsString = new StringBuilder();
        for (Point point : points) {
            pointsString.append(point.getX()).append(",").append(point.getY()).append(" ");
        }
        return String.format(Locale.ENGLISH, "<polygon points=\"%s\" %s />", pointsString.toString(), this.style.toSvg());
    }
    public BoundingBox boundingBox(){
        float xMin = points[0].getX();
        float xMax = points[0].getX();
        float yMin = points[0].getY();
        float yMax = points[0].getY();
        for (int i = 0; i < points.length; i++) {
            xMin = Math.min(xMin, points[i].getX());
            xMax = Math.max(xMax, points[i].getX());
            yMin = Math.min(yMin, points[i].getY());
            yMax = Math.max(yMax, points[i].getY());
        }
        return new BoundingBox(xMin, yMin, xMax - xMin, yMax - yMin);
    }
    @Override
    public String toString() {
        return "Polygon{" +
                "pointers=" + Arrays.toString(points) +
                "}" + "\n";
    }
}
