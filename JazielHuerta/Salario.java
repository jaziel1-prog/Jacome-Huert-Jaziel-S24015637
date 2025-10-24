import java.util.Scanner;
	public class Salario{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double salario, salarioNue, aumento;
	System.out.println("Ingrese su salario");
	salario=sc.nextDouble();
	aumento=(salario*0.25);
	System.out.println("Su salario tiene un aumento de:" + aumento + "pesos");
	salarioNue=(salario+aumento);
	System.out.println("Su nuevo salario es de:" + salarioNue + "pesos");
	}	
}