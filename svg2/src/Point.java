import java.util.Locale;

public class Point {
    private float x;
    private float y;

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Point(Point copiedPoint){
        this.x = copiedPoint.x;
        this.y = copiedPoint.y;
    }

    public Point() {
        this.x = 0;
        this.y = 0;
    }

    public String toSvg() {
        return String.format(Locale.ENGLISH, "<circle r=\"45\" cx=\"%.2f\" cy=\"%.2f\" fill=\"red\" />", this.x, this.y);
    }

    public void translate(float dx, float dy) {
        this.x += dx;
        this.y += dy;
    }

    public Point translated(float dx, float dy){
        return new Point(this.x+dx, this.y+dy);
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }
}
