package main;

import auxiliar.Ponto;
import figuras.Cilindro;
import figuras.Circulo;
import figuras.Forma;
import figuras.Volume;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // list eh a classe mae do arrayList e do linkedList,
        // entao se quiser usar as 2 sem ficar trocando e pode usar so esse list
        // que tambem deixa o codigo mais generico e nao muda nd
        List<Forma> lista = new LinkedList<>();
        lista.add(new Circulo(2, new Ponto(2,2)));
        lista.add(new Cilindro(3, 3, new Ponto(2,2)));
        lista.add(new Circulo(2, new Ponto(2,2)));
        lista.add(new Cilindro(3, 3, new Ponto(2,2)));

        imprimir(lista);


    }//main


    //metodo imprimir valores
    private static void imprimir(List<Forma> lista){

        for (Forma forma : lista){

            System.out.println(forma); //so quer imprimir os dados do obj, sem saber a forma
            System.out.println("area: " + forma.calcularArea());


            // ta falando se forma esta dentro de volume
            if (forma instanceof Volume){

                System.out.println("volume: " +((Volume) forma).calcularVolume());
            }

            System.out.println();
        }
    }



}//class
