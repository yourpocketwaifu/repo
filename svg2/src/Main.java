import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {
        Style style = new Style("pink", "black", 3.0);
        System.out.println(style.toSvg());

        Point pointA = new Point(5, 5);
        Point pointB = new Point(500, 500);
        Point pointC = new Point(10, 10);
        Point pointD = new Point(90, 9);
        Point pointE = new Point(4, 9);
        Point pointF = new Point(2, 2);

        System.out.println(pointA);
        System.out.println(pointA.toSvg());

        Segment segment1 = new Segment(pointA, pointB);
        Segment segment2 = new Segment(pointC, pointD);
        Segment segment3 = new Segment(pointE, pointF);
        Segment segment4 = new Segment(pointA, pointF);
        Segment segment5 = new Segment(pointC, pointB);

        Segment[] segments = {segment1, segment2, segment3, segment4, segment5};
        for (Segment segment : segments) {
            System.out.println(segment + " length: " + segment.length());
        }
        System.out.println('\n');
        System.out.println("Longest segment: " + Segment.longestSegment(segments) + " length: " + Segment.longestSegment(segments).length());

        System.out.println('\n');
        pointA.setX(67);
        pointA.setY(69);
        System.out.println(segment1);

        Point[] points = {pointA, pointB, pointC, pointD};
        Polygon polygon = new Polygon(points, style);
        System.out.println(polygon);
        System.out.println(polygon.toSvg());

        Point[] points1 = {pointE, pointF, pointA, pointD};
        Point[] points2 = {pointF, pointF, pointF, pointF};
        Point[] points3 = {pointA, pointB, pointC, pointD};

        Point[] heart1 = {
                new Point(50, 30),
                new Point(60, 20),
                new Point(70, 20),
                new Point(80, 30),
                new Point(80, 45),
                new Point(50, 70),
                new Point(20, 45),
                new Point(20, 30),
                new Point(30, 20),
                new Point(40, 20)
        };

        Point[] heart2 = {
                new Point(50+200, 30),
                new Point(60+200, 20),
                new Point(70+200, 20),
                new Point(80+200, 30),
                new Point(80+200, 45),
                new Point(50+200, 70),
                new Point(20+200, 45),
                new Point(20+200, 30),
                new Point(30+200, 20),
                new Point(40+200, 20)
        };

        Point[] heart3 = {
                new Point(50+100, 30),
                new Point(60+100, 20),
                new Point(70+100, 20),
                new Point(80+100, 30),
                new Point(80+100, 45),
                new Point(50+100, 70),
                new Point(20+100, 45),
                new Point(20+100, 30),
                new Point(30+100, 20),
                new Point(40+100, 20)
        };
        Polygon polygon1 = new Polygon(heart1);
        Polygon polygon2 = new Polygon(heart2, style);
        Polygon polygon3 = new Polygon(heart3, style);

        Polygon square = Polygon.toSquare(segment1);

        Polygon[] polygons = {square};

        SvgScene scene = new SvgScene(polygons);

        System.out.println(scene.toSvg());

        scene.save("dupa.svg");
        System.out.println(segment1);
        System.out.println(Segment.perpendicular(segment1));

        Ellipse ellipse = new Ellipse(pointB, 6, 7, style);
        System.out.println(ellipse.toSvg());
    }

}
