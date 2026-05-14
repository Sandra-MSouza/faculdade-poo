public class CirculoForma extends FormaGeometrica {
    double raio;

    public CirculoForma(double raio) { this.raio = raio; }

    @Override
    public double calcularArea() { return Math.PI * raio * raio; }

    @Override
    public double calcularPerimetro() { return 2 * Math.PI * raio; }
}
