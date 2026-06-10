package model;

import enums.TipoLente;
import enums.Resolucao;

// HERANÇA
// CameraDigital herda de Camera.
public class CameraDigital extends Camera {

    private int cartaoMemoriaGb;
    private boolean possuiWifi;

    public CameraDigital(String marca,
                         String modelo,
                         double megapixels,
                         TipoLente tipoLente,
                         Resolucao resolucao,
                         int cartaoMemoriaGb,
                         boolean possuiWifi) {

        super(marca, modelo, megapixels, tipoLente, resolucao);

        this.cartaoMemoriaGb = cartaoMemoriaGb;
        this.possuiWifi = possuiWifi;
    }

    // OVERRIDE
    // Implementa o método abstrato da superclasse.
    @Override
    public void capturar() {
        System.out.println("Capturando uma fotografia digital.");
    }

    // OVERLOAD
    // Mesmo nome, parâmetros diferentes.
    public void capturar(int qtdFotos) {
        System.out.println("Capturando " + qtdFotos + " fotos.");
    }

    // OVERRIDE
    // Sobrescreve método concreto da superclasse.
    @Override
    public void exibirFicha() {

        super.exibirFicha();

        System.out.println("Cartão de memória: "
                + cartaoMemoriaGb + " GB");

        System.out.println("Wi-Fi: "
                + (possuiWifi ? "Sim" : "Não"));
    }

    public int getCartaoMemoriaGb() {
        return cartaoMemoriaGb;
    }

    public boolean isPossuiWifi() {
        return possuiWifi;
    }
}