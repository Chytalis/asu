import java.util.Stack;

public class piringhajatan {
    public static void main(String[] args) {
        // Membuat stack
        Stack<String> tumpukan = new Stack<>();

        // Push: menambahkan elemen kedalam stack
        tumpukan.push("Piring1");
        tumpukan.push("Piring2");
        tumpukan.push("Piring3");
        tumpukan.push("Piring4");
        tumpukan.push("Piring5");

         System.out.println("==== Hajatan Teh & Mas ==== ");
          System.out.println();
           System.out.println("Perasmanan");

        System.out.println("Piring Hajatan: " + tumpukan);

        // Peek: melihat elemen paling atas tanpa menghapus
        System.out.println("Piring Paling Atas: " + tumpukan.peek());

        // Pop: menghapus elemen paling atas
        System.out.println("Mengeluarkan: " + tumpukan.pop());
        System.out.println("Piring Hajatan: " + tumpukan);

        // isEmpty: Mengecek apakah stack kosong
        System.out.println("Apakah piring kosong? " + tumpukan.isEmpty());
        tumpukan.clear();
        System.out.println("Piring Habis " + tumpukan);
        System.out.println("Apakah piring kosong? " + tumpukan.isEmpty());

    }
}
