package figuras;

import auxiliar.Ponto;

public class Cilindro extends Forma implements Volume {

    // vai usar o implements que eh a mesma coisa do extends mas para o interface
    // usa so pra heranca
    // a prioridade eh sempre do extends e vem antes do implements
    // quando tem interface pode adicionar , e ir colocando varias classes ao lado

    private double raio;
    private double altura;
    private Ponto ponto;


    //metodo construtor
    public Cilindro(double raio, double altura, Ponto ponto) {
        this.raio = raio;
        this.altura = altura;
        this.ponto = ponto;
    }


    //metodo calcular area
    public double calcularArea(){

        double area;

        area = 2 * Math.PI * raio *(raio + altura);

        return area;
    }


    //metodo calcular volume
    public double calcularVolume(){

        double volume;

        volume = Math.PI * (raio * raio) * altura;

        return volume;
    }


    @Override
    public String toString() {
        return "Cilindro{" +
                "raio=" + raio +
                ", altura=" + altura +
                ", ponto=" + ponto +
                '}';
    }
}
