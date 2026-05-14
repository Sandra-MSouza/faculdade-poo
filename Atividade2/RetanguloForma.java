public class RetanguloForma extends FormaGeometrica {
    double largura, altura;

    public RetanguloForma(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() { return largura * altura; }

    @Override
    public double calcularPerimetro() { return 2 * (largura + altura); }
}
