import java.util.Scanner;

public class Day090{
    static int hitungTotal(int harga, int jumlah){
        return harga*jumlah;
    }
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        System.out.print("Masukkan harga : ");
        int harga = i.nextInt();
        System.out.print("Masukkan jumlah : ");
        int jumlah = i.nextInt();

        int total = hitungTotal(harga, jumlah);
        System.out.println("Total yang dibayar : " +total);

    i.close();
    }
}
