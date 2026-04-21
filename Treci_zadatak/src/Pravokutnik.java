public class Pravokutnik extends GeometrijskiLik {
    private final double a, b;

    public Pravokutnik(double a, double b) {
        super("Pravokutnik");
        this.a = a;
        this.b = b;
    }

    public double povrsina() {
        return a * b;
    }

    public double opseg() {
        return 2 * (a + b);
    }

    public String toString() {
        return getNaziv() + " (a=" + a + ", b=" + b + ")";
    }
}