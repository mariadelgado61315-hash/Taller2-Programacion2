package punto_1;

public class Bascula {
    public double calcularIMC (double peso, double estatura) {
        return peso / Math.pow(estatura,2);
    }
    
}
