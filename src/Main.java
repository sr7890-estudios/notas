import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Nombre del alumno: ");
        String Nombre = scan.nextLine();
        System.out.print("Nota del alumno: ");
        double Nota = scan.nextDouble();

        Alumno holi = new Alumno(Nombre,Nota);

        holi.MostrarEstado();
    }
}