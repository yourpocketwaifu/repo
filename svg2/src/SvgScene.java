import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

public class SvgScene {
//    private Polygon[] polygons = new Polygon[3];
    private Shape[] shapes = new Shape[3];

    public SvgScene(Shape[] shapes) {
        this.shapes = shapes;
    }

    int counter = 0;
    public void addShape(Shape shape) {
        if (this.counter < 3) {
            this.shapes[this.counter] = shape;
            this.counter++;
        } else {
            this.counter = 0;
            this.shapes[0] = shape;
        }
    }

    public String toSvg(){
        float width = 15;
        float height = 15;
        String svg = "";
        StringBuilder string = new StringBuilder();
        for (var polygon : this.shapes) {
            string.append(polygon.toSvg()).append(" ");
            width += Math.max(width, shapes.boundingBox().width() + polygon.boundingBox().x());
            height += Math.max(height, polygon.boundingBox().height() + polygon.boundingBox().y());
        }
        svg = String.format(Locale.ENGLISH, "<svg width=\"%f\" height=\"%f\" xmlns=\"http://www.w3.org/2000/svg\">\n%s\n</svg>", width, height, string);
        return svg;
    }

    public void save(String path) throws IOException {
        FileWriter writer = new FileWriter(path);
        writer.write(toSvg());
        writer.close();
    }

    @Override
    public String toString() {
        return "SvgScene{" +
                "polygons=" + Arrays.toString(shapes) +
                "}";
    }
}
