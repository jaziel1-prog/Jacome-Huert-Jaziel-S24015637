import java.util.Scanner;
	public class Grados{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double grados, gradosFa, gradosKe;
	System.out.println("Dame los grados que desea convertir");
	grados=sc.nextDouble();
	gradosFa=(grados*9.0/5.0)+32;
	System.out.println("La conversión a grados Fahrenheit es:" + gradosFa);
	gradosKe=(grados+273.15);
	System.out.println("La temperatura absoluta es:" + gradosKe);




	}
}