import java.util.Scanner;

public class Day097{
    static int pangkat(int a, int b){
        if(b == 0){
            return 1;
        } else {
            return a * pangkat(a, b - 1);
        }
    }
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);

        System.out.println("== Program Pangkat Rekursif ==");
        System.out.print("Masukkan angka : ");
        int a= i.nextInt();
        System.out.print("Masukkan pangkat : ");
        int b = i.nextInt();
        System.out.println("\nHasil "+a+" pangkat "+b+" adalah "+pangkat(a,b));
        i.close();
    }
}
