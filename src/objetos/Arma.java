package objetos;

public class Arma extends Objeto{
    int danoBase;

    public Arma(String nombre, int peso, int danoBase){
        super(nombre, peso);
        this.danoBase = danoBase;
    }

    @Override 
    public String descripcion(){
        return ("Ataque base de " + danoBase);
    }
}
