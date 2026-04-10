import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.println("Dime el nombre del primer archivo: ");
        String ruta1= in.nextLine()+".txt";

        System.out.println("Dime el nombre del segundo archivo: ");
        String ruta2= in.nextLine()+".txt";

        System.out.println("Dime el contenido del archivo 1: ");
        String contenido1=in.nextLine();

        System.out.println("Dime el contenido del archivo 2: ");
        String contenido2= in.nextLine();

        File f=new File(ruta1);
        File f2=new File(ruta2);

        try (PrintWriter escrbir1=new PrintWriter(f);PrintWriter escrbir2=new PrintWriter(f2)){
            escrbir1.println(contenido1);
            escrbir2.println(contenido2);

            System.out.println("Texto introducido correctamente en los archivos 1 y 2");
        }
        catch (FileNotFoundException fe){
            System.out.println("Archivo no encontrado");
        }

        if (ruta1.length()!=ruta2.length()){
            System.out.println("Los archivos son diferentes");
        }
        else {
            try(Scanner lectura1=new Scanner(f);Scanner lectura2=new Scanner(f2)){
                while (lectura1.hasNextLine() && lectura2.hasNextLine()){
                    String linea1=lectura1.nextLine();
                    String linea2=lectura2.nextLine();

                    if (!linea1.equals(linea2)){
                        System.out.println("Los archivos no coinciden");
                    }
                    else {
                        System.out.println("Los archivos son iguales");
                    }
                }
            }
            catch (FileNotFoundException fe){
                System.out.println("Archivo no encontrado");
            }
        }
    }
}
