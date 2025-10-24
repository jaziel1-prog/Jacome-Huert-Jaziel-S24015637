import java.util.Scanner;
	public class PromMaterias{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int mat1,mat2,mat3,suma=0;
	double promgeneral;
	System.out.println("Ingrese la calificación de mat1");
	mat1=sc.nextInt();
	System.out.println("Ingrese la calificación de mat2");
	mat2=sc.nextInt();
	System.out.println("Ingrese la calificación de mat3");
	mat3=sc.nextInt();
	suma=(mat1+mat2+mat3);
	promgeneral=(suma/3);
	System.out.println("Su promedio general es de:" + promgeneral);
	}
}