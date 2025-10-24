import java.util.Scanner;
	public class CalEdad{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int edad=0, añonacimiento;
	System.out.println("Ingrese el año de nacimiento");
	añonacimiento=sc.nextInt();
	edad=(2025-añonacimiento);
	System.out.println("Su edad es:" + edad + " años ");
	}
}