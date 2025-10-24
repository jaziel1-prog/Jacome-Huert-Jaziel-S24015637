import java.util.Scanner;
	public class Capital{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double capital, mensu,totalCapital;
	System.out.println("¿Cuánto capital quiere invertir?");
	capital=sc.nextDouble();
	mensu=(capital*0.02);
	System.out.println("Obtuvo una ganancia de:" + mensu);
	totalCapital=(capital+mensu);
	System.out.println(" El total de su capital será de: " + totalCapital + " pesos por su inversión durante el mes ");



	}	
}