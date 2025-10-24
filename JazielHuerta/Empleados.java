import java.util.Scanner;
	public class Empleados{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	int categoria;
	double horastrabajadas, pagohora=0, salario, descuentosalud,salarionet, subsidio=0;
	System.out.println("===Bienvenido a la categoría de empleados===");
	System.out.println("1. $20.000 por hora");
	System.out.println("2. $15.000 por hora");
	System.out.println("3. $10.000 por hora");
	System.out.println("4. $7.500 por hora");
	System.out.println("Ingrese la categoría del empleado");
	categoria=sc.nextInt();
	System.out.println("Ingresa el número de horas que trabajo durante un mes:");
	horastrabajadas=sc.nextDouble();
	
	switch(categoria){
	case 1:
		pagohora=20000;
		break;
	case 2:
		pagohora=15000;
		break;
	case 3:
		pagohora=10000;
		break;
	case 4:
		pagohora=7500;
		break;
	default:
		System.out.println("Opción no valida. Intente del 1 a 4");
	sc.close();
	return;
	}
	salario=horastrabajadas*pagohora;
	descuentosalud=salario*0.072;
	if(salario<1000000){
		subsidio=salario*0.15;
	}
	salarionet=salario-descuentosalud+subsidio;
	System.out.println("Detalles de pago");
	System.out.println("Categorias:" + categoria);
	System.out.println("Horas trabajadas:" + horastrabajadas + "horas");
	System.out.println("Pago por hora:" + pagohora + "pesos");
	System.out.println("Salario bruto:" + salario + "pesos");
	System.out.println("Descuento de salud:" + descuentosalud + "pesos");
	System.out.println("Subsidio (si aplica):" + subsidio + "pesos");
	System.out.println("Salario neto a pagar:" + salarionet + "pesos");
	}	
}