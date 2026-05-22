import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;

public class SvgScene {
    private Polygon[] polygons = new Polygon[3];

    public SvgScene(Polygon[] polygons) {
        this.polygons = polygons;
    }

    int counter = 0;
    public void addPolygon(Polygon polygon) {
        if (this.counter < 3) {
            this.polygons[this.counter] = polygon;
            this.counter++;
        } else {
            this.counter = 1;
            this.polygons[0] = polygon;
        }
    }

    public String toSvg(){
        String string = "";
        for (int i = 0; i < 3; i++) {
            string += polygons[i].toSvg() + " ";
        }
        return string;
    }
    // ta sama metoda ale ze StringBuilderem
//    public String toSvg(){
//        StringBuilder string = new StringBuilder();
//        for (int i = 0; i < 3; i++) {
//            string.append(polygons[i].toSvg()).append(" ");
//        }
//        return string.toString();
//    }

    public void save(String path) throws IOException {
        float width = 5;
        float height = 0;
        String svg = "";
        for (int i = 0; i < this.polygons.length; i++) {
//            height += this.polygons[i].boundingBox().height();
////            width = Math.max(width, this.polygons[i].boundingBox().width());
//            width += this.polygons[i].boundingBox().width()+1000;
            width  += Math.max(width,  this.polygons[i].boundingBox().width() + this.polygons[i].boundingBox().x());
            height = Math.max(height, this.polygons[i].boundingBox().height() + this.polygons[i].boundingBox().y());
        }
        svg = String.format(Locale.ENGLISH, "<svg width=\"%f\" height=\"%f\" xmlns=\"http://www.w3.org/2000/svg\">\n%s\n</svg>", width, height, this.toSvg());
        FileWriter writer = new FileWriter(path);
        writer.write(svg);
        writer.close();
    }

    @Override
    public String toString() {
        return "SvgScene{" +
                "polygons=" + Arrays.toString(polygons) +
                "}";
    }
}
