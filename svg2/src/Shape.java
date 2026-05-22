public abstract class Shape {
    protected Style style;

    public Shape(Style style) {
        this.style = style;
    }
    public Shape(){
        this.style = new Style("grey", "pink", 3.0);
    }

    //metoda abstrakcyjna wymusza na każdej podklasie, żeby obowiązkowo zaimplementowała tę metodę
    public abstract String toSvg();
}
