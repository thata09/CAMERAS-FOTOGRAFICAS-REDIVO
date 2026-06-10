package enums;

// ENUM COMPLETO
// Cada resolução possui largura e altura próprias.
public enum Resolucao {

    HD(1280, 720),
    FULL_HD(1920, 1080),
    UHD_4K(3840, 2160);

    private final int largura;
    private final int altura;

    Resolucao(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }

    public int getLargura() {
        return largura;
    }

    public int getAltura() {
        return altura;
    }

    // Retorna uma aproximação da quantidade de megapixels
    public double getMegapixels() {
        return (largura * altura) / 1000000.0;
    }
}