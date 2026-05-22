import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class Segment {
    private Point a;
    private Point b;

    public Segment(Point a, Point b) {
        this.a = new Point(a);
        this.b = new Point(b);
    }

    public float length() {
        return (float)sqrt(pow((a.getX()-b.getX()), 2)+pow((a.getY()-b.getY()), 2));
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

    @Override
    public String toString() {
        return "Segment{" +
                "a=" + a +
                ", b=" + b +
                '}';
    }
}
