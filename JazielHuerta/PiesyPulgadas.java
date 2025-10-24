import java.util.Scanner;
public class PiesyPulgadas{ 
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double metros=0,pies= 3.28084,pulgadas=39.3701;
	System.out.println("Ingresa los metros que deseas convertir");
	metros=sc.nextDouble();
	pies=(metros*3.28084);
	pulgadas=(metros*39.3701);
	System.out.println("Se requiere convertir:" + metros + " metros ");
	System.out.println("La conversión a " + pies + " pies ");
	System.out.println("La conversióon a " + pulgadas + " pulgadas ");
	}
}