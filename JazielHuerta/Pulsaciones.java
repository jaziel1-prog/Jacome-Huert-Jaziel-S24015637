import java.util.Scanner;
	public class Pulsaciones{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int edad;
	double pulsaciones;
	System.out.println("Ingrese su edad");
	edad=sc.nextInt();
	pulsaciones=(220-edad)/10;
	System.out.println(" Su pulsación es de: " + pulsaciones + " por cada 10 segundos de ejercicio ");
	}
}