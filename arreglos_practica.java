package arreglos;
import java.util.*;

public class Cadena {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        String[] nombres;
        String[] estados = new String[5];
        double[]

        estados[0] = "Jalisco";

        Scanner sc = new Scanner (System.in);
        System.out.println("Cuantos elementos quieres almacenar?");
        int elemntos = sc.nextLine();

        nombres = new String[elementos];
        for(int i = 0; i < nombres.lenght; i++) {
            System.out.println("Nombre: " + i);
            nombres[i] = sc.nextLine();
        }
        for(String nombre : nombres) {
            System.out.println(nombre);
        }

    }

}
