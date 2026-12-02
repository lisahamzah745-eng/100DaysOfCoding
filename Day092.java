import java.util.Scanner;

public class Day092{
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        System.out.print("Masukkan angka desimal : ");
        double angka = i.nextDouble();

        System.out.println("Pembulatan ke atas (Ceil) : " +Math.ceil(angka));
        System.out.println("Pembulatan ke bawah (Floor) : " +Math.floor(angka));
        System.out.println("Pembulatan terdekat (Round) : " +Math.round(angka));
    i.close();
    }
}
