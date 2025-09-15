import java.util.Scanner;

public class TebakAngka {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int angkaRahasia = 7;
        int tebakan;

        System.out.println("=== Permainan Tebak Angka ===");
        System.out.println("Tebak angka antara 1 sampai 10!");

        do {
            System.out.print("Masukkan tebakan Anda: ");
            tebakan = input.nextInt();

            if (tebakan < angkaRahasia) {
                System.out.println("Terlalu kecil, silahkan coba lagi!");
            } else if (tebakan > angkaRahasia) {
                System.out.println("Terlalu besar, silahkan coba lagi!");
            } else {
                System.out.println("Selamat! Anda menebak dengan benar.");
            }
        } while (tebakan != angkaRahasia);

        input.close();
    }
}
