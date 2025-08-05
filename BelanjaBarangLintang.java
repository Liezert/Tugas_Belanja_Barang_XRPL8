import java.util.Scanner;

public class BelanjaBarangLintang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // Teks Opening
        System.out.println("Selamat datang di Toko Lintang!");
        System.out.println("");
        System.out.println("Disclaimer: Gunakan '_' di setiap kata barang yang memiliki spasi.");
        System.out.println("");
        System.out.println("==========================");
        System.out.println("");
        // Input Barang dan harga 1

        System.out.println("Nama Barang 1: ");
        String barang1 = input.nextLine();
        System.out.println("");
        System.out.println("Harga Barang 1: ");
        double hargaBarang1 = input.nextDouble();
        System.out.println("");

         // Input Barang dan harga 2

        System.out.println("Nama Barang 2: ");
        String barang2 = input.next();
        System.out.println("");
        System.out.println("Harga Barang 2: ");
        double hargaBarang2 = input.nextDouble();
        System.out.println("");

        //Output Barang yang dibeli
        
        System.out.println("==========================");
        System.out.println("Ini adalah struk Anda: ");
        System.out.println("==========================");
        System.out.println("Barang yang dibeli: " + barang1 + " + " + barang2);
        System.out.println("Harga: " + hargaBarang1 + " dan " + hargaBarang2);
    }
}
