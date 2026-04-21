public class Krug extends GeometrijskiLik {
    private final double r;

    public Krug(double r) {
        super("Krug");
        this.r = r;
    }

    public double povrsina() {
        return r * r * Math.PI ;
    }

    public double opseg() {
        return 2 * r *  Math.PI;
    }

    public String toString() {
        return getNaziv() + " (r=" + r + ")";
    }
}