import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Dime el nombre del programa: ");
        String ruta= in.nextLine()+".txt";

        File f=new File(ruta);

        ArrayList<String> listas=new ArrayList<>();

        try (Scanner lectura=new Scanner(f)){
            while (lectura.hasNext()){
                listas.add(lectura.next());
            }

            Collections.sort(listas, new ComparadorPalabras());
            for (int i = 0; i < listas.size(); i++) {
                String palabra = listas.get(i);
                int contador = 0;

                for (int j = 0; j < listas.size(); j++) {
                    if (palabra.equals(listas.get(j))) {
                        contador++;
                    }
                }

                System.out.println(palabra + ": " + contador);
            }

        }
        catch (FileNotFoundException fe){
            System.out.println("Archivo no encontrado");
        }
    }
}