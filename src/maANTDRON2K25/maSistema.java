package maANTDRON2K25;

import maANTDRON2K25.maPkAntCiberDron.maAntCiberDron;
import maANTDRON2K25.maPkAntCiberDron.maBBA;
import maANTDRON2K25.maPkHormiga.Hzangano;

public class maSistema {
    
    public static void iniciar() throws InterruptedException {
        System.out.println("Sistema iniciado.");
        System.out.println("INFORMACION:");
        System.out.println("Nombre: Ariel Montufar");
        System.out.println("Cedula: 1729372274");
        System.out.println("COORDENADAS UCRANIANAS:");
    // Run the progress animation (extracted into a reusable method)
    playAnimation();



        try {
            PrintCsv.main(new String[0]);
        } catch (Exception e) {
            System.err.println("Error al imprimir CSV desde Sistema: " + e.getMessage());
        }

    }
    
    // Extrae la animación de progreso a un método reutilizable
    public static void playAnimation() throws InterruptedException {
        char [] barras = {'o', 'O', 'o'};
        int contador = 0;
        for(int i = 0; i<=100; i++){
            System.out.print("\r " + barras[contador]+i+"%");
            Thread.sleep(60);
            contador = (contador + 1) % barras.length;
        }
        System.out.println(" ");
        
        maAntCiberDron dron = new maAntCiberDron(); 
        maBBA bba = new maBBA();
        bba.estallar(dron.buscar("abce"));
        if(bba.estallar(dron.buscar("abce"))){
            System.out.println("Misión cumplida.");
        } else {
            System.out.println("Misión fallida.");
        }

        Hzangano hzangano = new Hzangano(true);
        hzangano.comer(true);
        

    }
public static void main(String[] args) throws InterruptedException {
        iniciar();
    }

}
