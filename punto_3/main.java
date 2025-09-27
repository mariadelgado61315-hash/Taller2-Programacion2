package punto_3;

import java.util.Scanner;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class main {
    public static void main(String[] args) {
        Scanner datosEstudiantes = new Scanner(System.in);
        JFrame frame = new JFrame();
        frame.setLocationRelativeTo(null);
        System.out.println("ingrese el nombre del estudiante:");
        String nombre = datosEstudiantes.nextLine();
        System.out.println("ingrese la edad del estudiante:");
        int edad = datosEstudiantes.nextInt();
        System.out.println("ingrese la nota del estudiante:");
        double nota = datosEstudiantes.nextDouble();
        punto_3.Estudiante estudiante = new Estudiante(nombre, edad, nota);

        JOptionPane.showMessageDialog(frame, estudiante.nombre + "\n" + estudiante.edad + "\n" + estudiante.nota, "Datos estudiante", 1);
    }
}
