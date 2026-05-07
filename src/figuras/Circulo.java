package figuras;

import auxiliar.Ponto;

public class Circulo extends Forma {

    private double raio;
    private Ponto ponto;


    //metodo contrutor
    public Circulo(double raio, Ponto ponto) {
        this.raio = raio;
        this.ponto = ponto;
    }


    //metodo calcular area
    public double calcularArea(){

        double area;

        area = Math.PI * Math.pow(raio, 2);

        return area;
    }


    //metodo to string
    @Override
    public String toString() {
        String aux = "";
        aux += "raio: " +raio+ "\n";
        aux += ponto.toString();

        return aux;
    }


    //metodo get
    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }


    //metodo set
    public Ponto getPonto() {
        return ponto;
    }

    public void setPonto(Ponto ponto) {
        this.ponto = ponto;
    }
}
