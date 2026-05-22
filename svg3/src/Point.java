import java.util.Locale;

public class Point {
    private float x;
    private float y;

    // To jest konstruktor. Pozwala nam on na wpisanie danych w nawiasach przy inicjowaniu zmiennej.
    public Point(float x, float y) {
        this.x = x;
        this.y = y;
    }

    // To jest konstruktor bezargumentowy. Ustawia point na (0,0).
    public Point() {
        this.x = 0;
        this.y = 0;
    }

//    public Point copyPoint(Point point) {
//        Point copy = new Point();
//        return copy = point;
//    }
    // To jest konstruktor kopiujący.
    public Point(Point copy) {
        this.x = copy.x;
        this.y = copy.y;
    }

    // To są akcesory. Pozwala innym klasom mieć dostęp. (Getter)
    public float getX() {
        return this.x;
    }
    public float getY() {
        return this.y;
    }

    // To są mutatory. Pozwalają one ustawiać pole w innych klasach. (Setter)
    public void setX(float x) {
        this.x = x;
    }
    public void setY(float y) {
        this.y = y;
    }

    // W stringu gdy mamy cudzysłów w środku dajemy to \ przed cudzysłowem
    public String toSvg() {
        return "<circle r=\"45\" cx=\"" + x +  "\" cy=\"" + y + "\" fill=\"pink\" />";
    }
    public String toSvgV2() {
        return String.format(Locale.ENGLISH, "<circle r=\"45\" cx=\"%.2f\" cy=\"%.2f\" fill=\"pink\" />",x,y);
    }
    public void translate(float x, float y) {
        this.x += x;
        this.y += y;
    }
    public Point translated(float x, float y) {
        Point point = new Point(this.x+x, this.y+y);
        return point;
    }
    @Override
    public String toString() {
        return "Punkt x: " + x + ". Punkt y: " + y;
    }

}
