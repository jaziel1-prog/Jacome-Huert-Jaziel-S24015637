import java.util.Scanner;
public class Llamada{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        double min, total;
        System.out.println("COSTO POR MINUTOS");
        System.out.println("3 minutos o menos: $10.00 pesos");
        System.out.println("3 minutos o más: $10.00 pesos + $1.00 peso por minuto adicional");
        System.out.println("Ingrese los minutos totales:");
        min=s.nextDouble();
        
        if (min<=3.0){
            total=10.00;
        } else { 
            total=10.00+(min-3)*1.0;
        }
        System.out.println("El total a pagar es de: $" + total + " pesos");
    }
}