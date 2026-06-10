package app;

import enums.Resolucao;
import enums.TipoLente;
import model.CameraDigital;

public class Main {

    public static void main(String[] args) {

        CameraDigital camera1 = new CameraDigital(
                "Canon",
                "EOS R50",
                24.2,
                TipoLente.SIMPLES,
                Resolucao.FULL_HD,
                64,
                true);

        CameraDigital camera2 = new CameraDigital(
                "Sony",
                "Alpha A6400",
                26.0,
                TipoLente.TELEOBJETIVA,
                Resolucao.UHD_4K,
                128,
                true);

        System.out.println("========== CAMERA 1 ==========");
        camera1.ligar();
        camera1.capturar();
        camera1.capturar(5);
        camera1.exibirFicha();

        System.out.println();

        System.out.println("========== CAMERA 2 ==========");
        camera2.ligar();
        camera2.capturar();
        camera2.capturar(10);
        camera2.exibirFicha();

        System.out.println();

        System.out.println("========== COMPARAÇÃO ==========");

        if (camera1.getMegapixels() > camera2.getMegapixels()) {
            System.out.println(camera1.getModelo()
                    + " possui mais megapixels.");
        } else if (camera2.getMegapixels() > camera1.getMegapixels()) {
            System.out.println(camera2.getModelo()
                    + " possui mais megapixels.");
        } else {
            System.out.println("As duas possuem a mesma quantidade de megapixels.");
        }
    }
}