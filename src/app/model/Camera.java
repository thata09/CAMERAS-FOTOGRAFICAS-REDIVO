package model;

import enums.TipoLente;
import enums.Resolucao;

// CLASSE ABSTRATA
// Representa uma câmera genérica.
public abstract class Camera {

    private String marca;
    private String modelo;
    private double megapixels;

    // ENUM
    private TipoLente tipoLente;

    // ENUM
    private Resolucao resolucao;

    public Camera(String marca, String modelo, double megapixels,
                  TipoLente tipoLente, Resolucao resolucao) {

        this.marca = marca;
        this.modelo = modelo;
        this.megapixels = megapixels;
        this.tipoLente = tipoLente;
        this.resolucao = resolucao;
    }

    // Método abstrato que será implementado na subclasse
    public abstract void capturar();

    // Método concreto
    public void ligar() {
        System.out.println("Câmera ligada.");
    }

    // Método concreto
    public void exibirFicha() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Megapixels: " + megapixels);
        System.out.println("Tipo de lente: " + tipoLente);
        System.out.println("Resolução: " + resolucao);
        System.out.printf("MP da resolução: %.2f%n",
                resolucao.getMegapixels());
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getMegapixels() {
        return megapixels;
    }

    public TipoLente getTipoLente() {
        return tipoLente;
    }

    public Resolucao getResolucao() {
        return resolucao;
    }
}