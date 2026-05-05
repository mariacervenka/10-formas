package auxiliar;

public class Ponto {

    private int coordX;
    private int coordY;


    //metodo construtor
    public Ponto(int coordX, int coordY) {
        this.coordX = coordX;
        this.coordY = coordY;
    }


    //metodo to string
    @Override
    public String toString() {
        return "(" + coordX + " , " +coordY + ")";
    }



    //metodos get
    public int getCoordX() {
        return coordX;
    }

    public void setCoordX(int coordX) {
        this.coordX = coordX;
    }


    //metodos set
    public int getCoordY() {
        return coordY;
    }

    public void setCoordY(int coordY) {
        this.coordY = coordY;
    }

}
