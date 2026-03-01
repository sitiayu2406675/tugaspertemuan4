package latihan.pert.pkg4;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukan nilai n: ");
        int n = input.nextInt();
        
        if (n < 0) {
            System.out.println("Nilai n harus >= 0");
        } else {
            System.out.print(n + "!=");
        }
        
        int faktorial = 1;
        for (int i = n; i >= 1; i--) {
            faktorial *= i;
            System.out.print(i);
            if (i > 1) {
                System.out.print("*");
            }
        }
        
        if (n == 0) {
            faktorial = 1;
        }
        
        System.out.println("=" + faktorial);
    }
    
}
