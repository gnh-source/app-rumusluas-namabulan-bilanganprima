import java.util.Scanner;

public class HitungLuas {

    public double hitungLuas(int sisi) {
        return sisi * sisi;
    }

    public double hitungLuas(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }

    public double hitungLuas(double jariJari) {
        return Math.PI * jariJari * jariJari;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        HitungLuas rumus = new HitungLuas();

        System.out.println("UTS\nGilan Nurrahman Hakiki\n361941012");
    
        System.out.println("=== Program Hitung Luas Geometri ===");
        System.out.println("1. Persegi\n2. Segitiga\n3. Lingkaran");
        System.out.print("Pilih bentuk (1-3): ");
        int pilihan = input.nextInt();

        switch (pilihan) {
            case 1:
                System.out.print("Masukkan sisi persegi: ");
                int s = input.nextInt();
                System.out.println("Luas Persegi: " + rumus.hitungLuas(s));
                break;
            case 2:
                System.out.print("Masukkan alas: ");
                double a = input.nextDouble();
                System.out.print("Masukkan tinggi: ");
                double t = input.nextDouble();
                System.out.println("Luas Segitiga: " + rumus.hitungLuas(a, t));
                break;
            case 3:
                System.out.print("Masukkan jari-jari: ");
                double r = input.nextDouble();
                System.out.printf("Luas Lingkaran: %.2f\n", rumus.hitungLuas(r));
                break;
            default:
                System.out.println("Pilihan tidak valid.");
        }
        
        input.close();
    }
}