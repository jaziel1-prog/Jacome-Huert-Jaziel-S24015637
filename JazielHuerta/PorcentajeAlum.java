import java.util.Scanner;
	public class PorcentajeAlum{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int totalHombres, totalMujeres;
	double Phombres, Pmujeres, totalalumnos;
	System.out.println("¿Cuántas mujeres están en el grupo?");
	totalMujeres=sc.nextInt();
	System.out.println("¿Cuántos hombres están en el grupo?");
	totalHombres=sc.nextInt();	

	totalalumnos=totalMujeres+totalHombres;
	System.out.println("En el grupo hay un total de:" + totalalumnos + "alumnos");
	Pmujeres=(totalMujeres*100/totalalumnos);
	System.out.println("El porcentaje de mujeres es de:" + Pmujeres + " %");
	Phombres=(totalHombres*100/totalalumnos);
	System.out.println("El porcentaje de hombres es de:" + Phombres + " % ");
	}	
}