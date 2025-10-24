import java.util.Scanner;
	public class UNI{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double puntaje;
	System.out.println("==Nota Numérica Valoración En Letras===");
	System.out.println("0.0 - 1.0 Pésimo");
	System.out.println("1.1 - 2.0 Mal");	
	System.out.println("2.1 - 2.9 Regular");
	System.out.println("3.0 - 4.0 Bien");
	System.out.println("4.1 - 5.0 Excelente");
	System.out.println("Ingrese el valor obtenido (0.0-5.0");
	puntaje=sc.nextDouble();

	if (puntaje>0.0&&puntaje<=1.0){
		System.out.println("P");
		System.out.println("Tienes una calificación pésima");
	}else if 
	(puntaje>1.1&&puntaje<=2.0){
		System.out.println("M");
		System.out.println("Tienes una calificación mala");
	}else if
	(puntaje>2.1&&puntaje<3.0){
		System.out.println("R");
		System.out.println("Tienes una calificación regular");
	}else if 
	(puntaje>3.1&&puntaje<=4.0){
		System.out.println("B");
		System.out.println("Tienes una calificación buena");
	}else if
	(puntaje>4.1&&puntaje<=5.0){
		System.out.println("E");
		System.out.println("Tienes una calificación excelente");
		}
	}	
}


