import java.util.Scanner;
	public class Descuentito{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);	
	double precioOriginal,descuento,precioTotal;
	System.out.println("Ingrese el total de su compra");
	precioOriginal=sc.nextDouble();
	descuento=(precioOriginal*0.5);
	System.out.println("A recibido un descuento de:" + descuento);
	precioTotal=(precioOriginal-descuento);
	System.out.println("El total a pagar es de:" + precioTotal);
	}	
}