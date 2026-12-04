import java.util.Scanner;

public class Day094{
    static void cetak(int angka){
        if(angka % 2 == 0){
            System.out.println("\n"+angka + " adalah angka GENAP");
        } else {
            System.out.println("\n"+angka + " adalah angka GANJIL");
        }
    }
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan angka : ");
        int angka = input.nextInt();

        cetak(angka);
        input.close();
    }
}
