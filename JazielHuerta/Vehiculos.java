import java.util.Scanner;
	public class Vehiculos{
	public static void main(String args[]){
	Scanner sc=new Scanner(System.in);
	double valorVenta, comision=0, totaldecomi=0;
	int i;
	
	for (i=1; i<=4; i++){
		System.out.println("Ingresa el costo de la venta" + i + ": ");
		valorVenta=sc.nextDouble();
		
	if (valorVenta<=10000000){
		comision=valorVenta*0.02;
	}else if 
	(valorVenta>10000000&&valorVenta<15000000){
		comision=valorVenta*0.04;
	}else if
	(valorVenta>=15000000){
		comision=valorVenta*0.10;
	}else{
		comision=0;
	}	
		System.out.println("La comisión de la enta " + i + "es: $" + comision + "pesos");
		totaldecomi+=comision;
	}
	System.out.println("Total de comisiones del mes: $" + totaldecomi + "pesos");
	}		

}