import java.util.Scanner;

public class Day089{
    static boolean cekGenap(int angka){
        return angka % 2 == 0;
    }
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        System.out.print("Masukkan angka : ");
        int angka = i.nextInt();

        boolean genap = cekGenap(angka);
        System.out.println("\n"+angka+ " angka genap : " +genap);
    i.close();
    }
}
