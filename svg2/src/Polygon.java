import java.util.Arrays;
import java.util.Locale;

public class Polygon extends Shape{
    private Point[] points;
//    private Style style; tego już nie trzeba bo jest klasa nadrzędna shape

    public Polygon(Point[] points, Style style) {
        super(style);
        this.points = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            this.points[i] = new Point(points[i]);
        }
    }
    public Polygon(Point[] points) {
        this.points = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            this.points[i] = new Point(points[i]);
        }
    }
// tu override zeby to sie robilo
    @Override
    public String toSvg() {
        StringBuilder pointsString = new StringBuilder();
        for (int i = 0; i < this.points.length; i++) {
            pointsString.append(this.points[i].getX()).append(",").append(this.points[i].getY()).append(" ");
        }
        return String.format(Locale.ENGLISH, "<polygon points=\"%s\" %s />", pointsString.toString(), this.style.toSvg());
    }

    public BoundingBox boundingBox(){
        float minY = this.points[0].getY();
        float minX = this.points[0].getX();
        float maxY = this.points[0].getY();
        float maxX = this.points[0].getX();

        for (int i = 0; i <this.points.length; i++) {
            minY = Math.min(minY, this.points[i].getY());
            minX = Math.min(minX, this.points[i].getX());
            maxY = Math.max(maxY, this.points[i].getY());
            maxX = Math.max(maxX, this.points[i].getX());
        }
        return new BoundingBox(minX, minY, maxX - minX, maxY - minY);
    }
    public static Polygon toSquare(Segment segment, Style style) {
        Segment perpendicularSegment = Segment.perpendicular(segment);
        Point[] points = {segment.getB(), perpendicularSegment.getB(), segment.getA(), perpendicularSegment.getA()};
        return new Polygon(points, style);
    }
    public static Polygon toSquare(Segment segment) {
        Segment perpendicularSegment = Segment.perpendicular(segment);
        Point[] points = {segment.getB(), perpendicularSegment.getB(), segment.getA(), perpendicularSegment.getA()};
        return new Polygon(points);
    }
    @Override
    public String toString() {
        return "Polygon{" +
                "points=" + Arrays.toString(this.points) +
                "} \n";
    }

}
