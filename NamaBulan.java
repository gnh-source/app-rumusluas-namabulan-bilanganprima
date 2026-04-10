import java.util.Scanner;

public class NamaBulan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("UTS\nGilan Nurrahman Hakiki\n361941012");

        System.out.print("Masukkan angka bulan (1-12): ");
        
        if (input.hasNextInt()) {
            int angkaBulan = input.nextInt();
            String namaBulan;

            switch (angkaBulan) {
                case 1:  namaBulan = "Januari"; break;
                case 2:  namaBulan = "Februari"; break;
                case 3:  namaBulan = "Maret"; break;
                case 4:  namaBulan = "April"; break;
                case 5:  namaBulan = "Mei"; break;
                case 6:  namaBulan = "Juni"; break;
                case 7:  namaBulan = "Juli"; break;
                case 8:  namaBulan = "Agustus"; break;
                case 9:  namaBulan = "September"; break;
                case 10: namaBulan = "Oktober"; break;
                case 11: namaBulan = "November"; break;
                case 12: namaBulan = "Desember"; break;
                default: namaBulan = "Angka bulan tidak valid"; break;
            }

            System.out.println(namaBulan);
        } else {
            System.out.println("Input tidak valid, input harus berupa angka");
        }

        input.close();
    }
}