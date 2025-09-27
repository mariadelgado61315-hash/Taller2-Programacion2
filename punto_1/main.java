package punto_1;

public class main {
    public static void main(String[] args) {
        punto_1.Rectangulo rectangulo = new Rectangulo(2,3);
        System.out.println(rectangulo.calcularArea()); 
        System.out.println(rectangulo.calcularPerimetro());
        punto_1.Bascula bascula = new Bascula();
        System.out.println(bascula.calcularIMC(65, 1.75));
    }

    
}
