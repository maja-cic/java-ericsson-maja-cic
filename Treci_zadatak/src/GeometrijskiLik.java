public abstract class GeometrijskiLik {

    protected String naziv;

    public GeometrijskiLik(String naziv) {
        this.naziv = naziv;
    }

    public abstract double povrsina();

    public abstract double opseg();

    public String getNaziv() {
        return naziv;
    }

    public int compareTo(GeometrijskiLik drugiLik) {
        return Double.compare(this.povrsina(), drugiLik.povrsina());
    }
}