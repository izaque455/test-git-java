import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite Seu numero: ");
        int numero = scanner.nextInt();

        //test



        if(numero % 2 == 0){
            System.out.println( numero +" é par");
        }
        else {
            System.out.println( numero +"é Impar");
        }
    }
}