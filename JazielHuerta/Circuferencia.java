import java.util.Scanner;
	public class Circuferencia{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double radio, diametro, longitud=0, area=0, Pi=3.1416;
	System.out.println("Dame el valor del radio");
	radio=sc.nextDouble();
	diametro=(radio+radio);
	System.out.println("El diámetro de la circuferencia es de:" + diametro);
	longitud=(2*Pi*radio);
	area=(Pi*(radio*radio));
	System.out.println("La longitud de la circuferencia es:" + longitud);
	System.out.println("Su área es:" + area);
	}	

}