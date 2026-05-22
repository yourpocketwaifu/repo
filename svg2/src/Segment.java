import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Segment {
    private Point a;
    private Point b;

    public Segment(Point a, Point b) {
        this.a = new Point(a);
        this.b = new Point(b);
    }

    public Point getA() {
        return a;
    }

    public Point getB() {
        return b;
    }

    public float length() {
        return (float)sqrt(pow((this.a.getX()-this.b.getX()), 2)+pow((this.a.getY()-this.b.getY()), 2));
    }

    public static Segment longestSegment(Segment[] segments) {
        Segment longest = segments[0];
        for (Segment segment : segments) {
            if (longest.length() < segment.length()) {
                longest = segment;
            }
        }
        return longest;
    }

    public static Segment perpendicular(Segment segment) {
        float s = segment.length()/2;
        float x = segment.b.getX()-segment.a.getX();
        float y =segment.b.getY()-segment.a.getY();
        Segment perpendicularSegment = new Segment(segment.a, segment.b);
        perpendicularSegment.a.setX(segment.a.getX()+x/2-y/2);
        perpendicularSegment.a.setY(segment.a.getY()+y/2+x/2);
        perpendicularSegment.b.setX(segment.a.getX()+x/2+y/2);
        perpendicularSegment.b.setY(segment.a.getY()+y/2-x/2);
        return perpendicularSegment;
    }

    @Override
    public String toString() {
        return "Segment{" +
                "a=" + a +
                ", b=" + b +
                '}';
    }
}
