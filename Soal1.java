package latihan.pert.pkg4;

import java.util.Scanner;

public class Soal1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukan nilai n (n>= 1): ");
        int n = input.nextInt();
        
        if (n >= 1) {
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }
        } else {
            System.out.println("Nilai n harus >= 1");
        }
    }
}
