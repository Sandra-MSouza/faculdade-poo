public class TrianguloForma extends FormaGeometrica {
    double base, altura;

    public TrianguloForma(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() { return (base * altura) / 2; }

    @Override
    public double calcularPerimetro() { return base * 3; }
}
