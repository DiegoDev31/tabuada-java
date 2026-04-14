import java.util.Scanner;
public class Tabuada {
//Faça um algoritmo que imprima na tela a tabuada de 1 até 10.

public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int num;
System.out.print("Tabuada completa.Escolha um número de 1 a 10. ");
num = sc.nextInt();

for (int i = 1; i <= 10; i++){
System.out.printf("%d x %2d = %2d\n", num, i, num * i);
}
sc.close();

    }
}

