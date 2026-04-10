public class BilanganPrima {
    public static void main(String[] args) {

        System.out.println("UTS\nGilan Nurrahman Hakiki\n361941012");

        System.out.println("Bilangan Prima antara 1 Sampai 100:");

        //untuk loop
        for (int i = 2; i <= 100; i++) {
            boolean isPrima = true;

            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    isPrima = false;
                    break;
                }
            }

            if (isPrima) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}