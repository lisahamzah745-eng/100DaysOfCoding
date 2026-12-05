import java.util.Scanner;

public class Day095{
    static int penjumlahan(int a,int b){
        return a + b;
    }
    static int pengurangan(int a,int b){
        return a - b;
    }
    static int perkalian(int a,int b){
        return a * b;
    }
    static double pembagian(double a,double b){
        return a / b;
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("== Program Menghitung ==");
        System.out.print("angka ke-1: ");
        int a = input.nextInt();
        System.out.print("angka ke-2: ");
        int b = input.nextInt();

        System.out.println("\nHasil Penjumlahan : " + penjumlahan(a,b));
        System.out.println("Hasil Pengurangan : " + pengurangan(a,b));
        System.out.println("Hasil Perkalian\t  : " + perkalian(a,b));
        System.out.printf("Hasil Pembagian\t  : %.2f", pembagian(a,b));
        input.close();
    }
}
