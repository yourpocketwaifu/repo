public class Main {
    public static void main(String[] args) {
        Point point = new Point(3, 6);
//        point.x = 3; bez konstruktora tak byśmy zrobili i nawiasy w Point zostałyby puste
//        point.y = 6;

        System.out.println(point.toString());
        System.out.println(point.toSvg());
        System.out.println(point.toSvgV2());
        point.translate(2, 2);
        System.out.println(point.toString());
        System.out.println(point.translated(3,3));


        Point pointA = new Point(100,10);
        Point pointB = new Point(40,198);
        Point pointC = new Point(190,78);
        Point pointD = new Point(10,78);
        Point pointE = new Point(160,198);
        Segment segment = new Segment(pointA, pointB);
        Segment segment2 = new Segment(pointD, pointA);
        Segment segment3 = new Segment(pointC, pointD);
        System.out.println("Długość odcinka między punktem A i B wynosi: " + segment.length());

        Segment[] segments = {segment, segment2, segment3};
        for (Segment seg : segments)
            System.out.println(seg.length());
        System.out.println("Najdłuższy segment to: " + Segment.longestSegment(segments).length());
//
//        pointD.setX(5);
        System.out.println(pointD.toString());
        System.out.println(segment2);

        Point copiedPoint = new Point(pointA);
        System.out.println(copiedPoint);


//        pointD.setX(10);
        System.out.println(pointD.toString());
        System.out.println(segment2);

        Point[] points = {pointA, pointB, pointC, pointD, pointE};
        Point[] points2 = {pointB, pointB, pointB, pointB, pointB};
        Polygon polygon = new Polygon(points);

        System.out.println(polygon.toSvg());

        Polygon polygon2 = new Polygon(polygon);
        System.out.println(polygon2);
        Polygon polygon3 = new Polygon(points2);

        SvgScene scene = new SvgScene();
        scene.addPolygon(polygon);
        scene.addPolygon(polygon2);
        scene.addPolygon(polygon);
        scene.addPolygon(polygon2);
        scene.addPolygon(polygon3);
        scene.addPolygon(polygon3);
        System.out.println(scene);

        System.out.println(scene.toSvg());


        scene.save("wynik.svg");
    }

}
