import java.util.Locale;

public class Ellipse extends Shape{
    private Point s;
    private float rx;
    private float ry;
    private Style style;

    public Ellipse(Point s, float ry, float rx, Style style) {
        this.s = s;
        this.ry = ry;
        this.rx = rx;
        this.style = style;
    }

    @Override
    public String toSvg() {
        return String.format(Locale.ENGLISH, " <ellipse rx=\"%f\" ry=\"%f\" cx=\"%f\" cy=\"%f\"\n" +
                "  style=\"%s\" />", this.rx, this.ry, this.s.getX(), this.s.getY(), this.style.toSvg());
    }
}
