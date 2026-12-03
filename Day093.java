import java.util.Scanner;

public class Day093{
    static void sapa(){
        System.out.println("Selamat datang di program layanan mahasiswa !!");
    }
    static void tampilan(String nama, String nim, String jurusan){
        System.out.println("\nHai "+nama+" !");
        System.out.println("Kamu memeliki nim "+nim+", dan merupakan mahasiswa jurusan "+jurusan);
    }
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        sapa();
        System.out.print("\nMasukkan nama : ");
        String nama = i.nextLine();
        System.out.print("Masukkan NIM : ");
        String nim = i.nextLine();
        System.out.print("Masukkan jurusan : ");
        String jurusan = i.nextLine();
        tampilan(nama, nim, jurusan);
    i.close();
    }
}
