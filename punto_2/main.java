package punto_2;

import java.util.Scanner;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        punto_2.Calculadora calculadora = new Calculadora();
        Scanner leer = new Scanner(System.in);
        Scanner punto = new Scanner(System.in);
        JFrame frame = new JFrame();
        frame.setLocationRelativeTo(null);
        System.out.println("ingrese el numero 1:");
        double numero_1 = leer.nextDouble();
        System.out.println("ingrese el numero 2:");
        double numero_2 = leer.nextDouble();
        System.out.println("Que operacion desea realizar:");  
        System.out.println("  1. Suma.");
        System.out.println("  2. Resta."); 
        System.out.println("  3. Multiplicación."); 
        System.out.println("  4. División.");

        int opcion = punto.nextInt(); 
        switch (opcion) {
            case 1:
                JOptionPane.showMessageDialog( frame,calculadora.suma(numero_1, numero_2)); 
                break;
            
            case 2:
                JOptionPane.showMessageDialog(frame, calculadora.resta(numero_1, numero_2));
                break;

            case 3:
                JOptionPane.showMessageDialog(frame,calculadora.multiplicacion(numero_1, numero_2));    
                break;
            
            case 4:
                JOptionPane.showMessageDialog(frame,calculadora.division(numero_1, numero_2));
                break;

        }   
    
        leer.close();
        punto.close();
    }
    
}
