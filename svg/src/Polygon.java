import java.util.Arrays;
import java.util.Locale;

public class Polygon {
    private Point[] points;

    public Polygon(Point[] points) {
        this.points = new Point[points.length];
        for (int i = 0; i < points.length; i++) {
            this.points[i] = new Point(points[i]);
        }
    }

    public String toSvg() {
        StringBuilder pointsString = new StringBuilder();
        for (int i = 0; i < this.points.length; i++) {
            pointsString.append(this.points[i].getX()).append(",").append(this.points[i].getY()).append(" ");
        }
        return String.format(Locale.ENGLISH, "<polygon points=\"%s\" style=\"fill:lime;stroke:purple;stroke-width:3\" />", pointsString.toString());
    }
    //bounding box to prostokąt, który otacza nasz wielokąt, tak żeby się zmiescił Math.min(a,b) zwraca najmniejszą z dwóch liczb.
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

    @Override
    public String toString() {
        return "Polygon{" +
                "points=" + Arrays.toString(this.points) +
                "} \n";
    }

}
