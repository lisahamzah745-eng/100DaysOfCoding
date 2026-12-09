import java.util.Scanner;

public class Day099{
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);
        System.out.println("== Program Bilangan Prima 1-N ==");
        System.out.print("Masukkan batas (N) : ");
        int n = i.nextInt();
        System.out.print("Hasil : ");
        for(int a = 2; a <= n; a++){
            boolean prima = true;
            for(int b = 2; b < a; b++){
                if(a % b == 0){
                    prima = false;
                    break;
                }
            }
            
            if(prima){
                System.out.print(a + " ");
            }
        }
        i.close();
    }
}
