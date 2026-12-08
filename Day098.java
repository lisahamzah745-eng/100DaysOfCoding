import java.util.Scanner;

public class Day098{
    static int fibonacci(int a){
        if (a<=1) {
            return a;
        }
        return fibonacci(a-1) +fibonacci(a-2);
    }
    public static void main(String[] args){
        Scanner i = new Scanner(System.in);

        System.out.println("== Program Deret Fibonacci 1-N ==");
        System.out.print("Masukkan batas (N) : ");
        int n= i.nextInt();
        System.out.print("Hasil : ");
        for(int a= 1; a<=n; a++){
            System.out.print(fibonacci(a)+" ");
        }
        i.close();
    }
}
