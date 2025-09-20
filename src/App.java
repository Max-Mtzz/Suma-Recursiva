//Código elaborado por Max Martínez
import java.util.Scanner;

public class App {
    //Creamos la función recursiva suma
    public static int suma(int n){
        //Devolvemos 0 si ingresa 0
        if(n == 0) return 0;
        //Realizamos la recursión
        return n + suma(n-1);
    }

    public static void main(String[] args) throws Exception {
        Scanner leer = new Scanner(System.in);

        int numero;
        //Pedimos el número
        System.out.println("Ingresa un número para su suma recursiva: ");
        numero = leer.nextInt();

        //Mostramos el valor de i que se va sumando en base al numero dado
        for(int i=0;i<=numero;i++){
            System.out.print(suma(i)+" ");
        }
    }
}
