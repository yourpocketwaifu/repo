import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Segment {
    private final Point pointA;
    private final Point pointB;

    public Segment(Point pointA, Point pointB) {
        this.pointA = new Point(pointA);
        this.pointB = new Point(pointB);
    }
    public Point getPointA() {
        return this.pointA;
    }
    public Point getPointB() {
        return this.pointB;
    }

    public float length() {
        return (float)(sqrt(pow((pointB.getX()-pointA.getX()), 2) + pow((pointB.getY()-pointA.getY()), 2)));
    }
    public static Segment longestSegment(Segment[] segments) {
        Segment longest = null;
        for (Segment segment : segments) {
            if (longest == null || longest.length() < segment.length())
                longest = segment;
        }
        return longest;
    }
    //szukanie środa odcinka s i inne gówno
    public Segment perpendicular() {
        float x1=pointA.getX();
        float x2= pointB.getX();
        float y1=pointA.getY();
        float y2= pointB.getY();
        float midX=(x1+x2)/2.0f;
        float midY=(y1+y2)/2.0f;
        float dx=(x2-x1)/2.0f;
        float dy=(y2-y1)/2.0f;
        Point p3=new Point(midX-dy, midY+dx);
        Point p4= new Point(midX+dy, midY-dx);
        return new Segment(p3, p4);
    }
    @Override
    public String toString() {
        return "Segment{" +
                "pointA=" + pointA +
                ", pointB=" + pointB +
                '}';
    }
}
