import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.io.FileWriter;
import java.io.IOException;

public class SvgScene {
    private Polygon[] polygones = new Polygon[3];
    private int counter = 0;

    @Override
    public String toString() {
        return "SvgScene{" +
                "polygones=" + Arrays.toString(polygones) +
                "}" + "\n";
    }

    public void addPolygon(Polygon polygon){
        if (counter < 3) {
            this.polygones[counter] = polygon;
            this.counter++;
        } else {
            this.counter = 0;
        }
    }
// ... reszta Twojej klasy ...

    public void save(String path) {
        float maxWidth = 0;
        float maxHeight = 0;

        // 1. Obliczanie rozmiaru obrazu (płótna)
        for (int i = 0; i < counter; i++) {
            BoundingBox bb = polygones[i].boundingBox();
            if (bb != null) {
                // Sprawdzamy zasięg: położenie + szerokość/wysokość
                float rightEdge = bb.x() + bb.width();
                float bottomEdge = bb.y() + bb.height();

                if (rightEdge > maxWidth) maxWidth = rightEdge;
                if (bottomEdge > maxHeight) maxHeight = bottomEdge;
            }
        }

        // 2. Zapis do pliku z użyciem try-with-resources
        try (FileWriter writer = new FileWriter(path)) {
            // Nagłówek SVG z obliczonym rozmiarem
            writer.write(String.format(java.util.Locale.ENGLISH,
                    "<svg width=\"%.2f\" height=\"%.2f\" xmlns=\"http://www.w3.org/2000/svg\">\n",
                    maxWidth, maxHeight));

            // Treść - wielokąty
            for (int i = 0; i < counter; i++) {
                writer.write("\t" + polygones[i].toSvg() + "\n");
            }

            // Zamknięcie znacznika
            writer.write("</svg>");

        } catch (IOException e) {
            System.err.println("Wystąpił błąd podczas zapisu do pliku: " + e.getMessage());
        }
    }

    public String toSvg(){
        StringBuilder string = new StringBuilder();
        for (int i = 0; i < this.polygones.length; i++) {
            string.append(polygones[i].toSvg()).append("\n");
        }
        return string.toString();
    }
}
