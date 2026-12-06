import java.util.Scanner;

public class Day096 {
    static int Luas(int sisi){
        return sisi*sisi;
    }
    
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        System.out.print("Masukkan panjang sisi persegi: ");
        int sisi =i.nextInt();
        System.out.println("Luas persegi: "+Luas(sisi));
        i.close();
    }
}
