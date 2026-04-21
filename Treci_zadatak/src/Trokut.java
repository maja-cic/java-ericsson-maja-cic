
public class Trokut extends GeometrijskiLik {
    private final double a, b, c;

    public Trokut(double a, double b, double c) {
        super("Trokut");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double povrsina() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double opseg() {
        return a + b + c;
    }

    public String toString() {
        return naziv + " (a=" + a + ", b=" + b + ", c=" + c + ")";
    }
}
