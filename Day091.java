import java.util.Scanner;

public class Day091{
    static String cekBilangan(int angka){
        if(angka > 0){
            return "POSITIF";
        }else if(angka < 0){
            return "NEGATIF";
        }else{
            return "NOL";
        }
    }
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        System.out.print("Masukkan angka : ");
        int angka = i.nextInt();

        String hasil = cekBilangan(angka);
        System.out.println("Angka tersebut : " + hasil);
    i.close();
    }
}
