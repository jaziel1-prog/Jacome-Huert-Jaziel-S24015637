import java.util.Scanner;
public class SuperMercado{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int num;
	double totalpago, descuento;
	System.out.println("Ingrese el total a pagar:");
	totalpago=s.nextDouble();
	System.out.println("Ingrese un número:");
	num=s.nextInt();

	if (num<74){
	    descuento=totalpago*0.15;
	    System.out.println("El descuento del 15% es de: $" + descuento + " pesos");
	    totalpago=totalpago-descuento;
	    System.out.println("El pago total con el descuento incluido es de: $" + totalpago + " pesos");
	}   else if (num>=74){
	    descuento=totalpago*0.20;
	    System.out.println("El descuento del 20% es de: $" + descuento + " pesos");
 	    totalpago=totalpago-descuento;
	    System.out.println("El pago total con el descuento incluido es de: $" + totalpago + " pesos");
	}
    }
}