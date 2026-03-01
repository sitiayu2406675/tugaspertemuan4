package latihan.pert.pkg4;

import java.util.Scanner;

public class Soal2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Masukan batas awal: ");
        int batasAwal = input.nextInt();
        System.out.println("Masukan batas akhir: ");
        int batasAkhir = input.nextInt();
        
        int jumlahGanjil = 0;
        
        int i = batasAwal;
        while (i <= batasAkhir) {
            if (i % 2 != 0) {
                jumlahGanjil++;
            }
            i++;
        }
        
        System.out.println("Jumlah bilangan ganjil: " + jumlahGanjil);
    }
    
}
