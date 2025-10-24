import java.util.Scanner;
public class NumPrimo{
    public static void main(String args[]){
        Scanner s=new Scanner(System.in);
        int num;
        System.out.println("Ingrese un número:");
        num=s.nextInt();
        System.out.println("El número ingresado es: " + num);
        if (num <= 1) {
            System.out.println(num + "no es número primo (los numeros menores o iguales a 1 no son primos)");
        } else {
            boolean primo;
            switch (num) {
                case 2:
                case 3:
                case 5:
                case 7:
                case 11:
                case 13:
                case 17:
                case 19:
                    primo=true;
                    break;
                default:
                    if (num%2==0) {
                        primo=false;
                    } else if (num%3==0) {
                        primo=false;
                    } else if (num%5==0) {
                        primo=false;
                    } else if (num%7==0) {
                        primo=false;
                    } else if (num%11==0) {
                        primo=false;
                    } else {
                        primo=true;
                    }
                    break;
            }

            if (num>1) {
                if (primo) {
                    System.out.println("Es un número primo");
                } else {
                    System.out.println("No es un número primo");
                }
            }
        }    
    }
}