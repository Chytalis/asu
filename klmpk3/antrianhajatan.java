import java.util.Queue;
import java.util.LinkedList;

public class antrianhajatan {
    public static void main(String[] args) {
        // Membuat queue
        Queue<String> antrian = new LinkedList<>();

        // add: Menambahkan elemen ke dalam queue 
        antrian.add("Bibit");
        antrian.add("Siti");
        antrian.add("Valen");
        antrian.add("Mamat");

        System.out.println("==== Hajatan Teh & Mas ==== ");
          System.out.println();
           System.out.println("Antrian Tamu Hajatan");

        System.out.println("Antrian saat ini: " + antrian);

        // peek: Melihat elemen terdepan tanpa menghapus 
        System.out.println("Antrian Pertama: " + antrian.peek());
        

        // Menghapus elemen terdepan 
        System.out.println("Tamu yang sudah masuk: " + antrian.poll());
        System.out.println("Isi antrian sekarang: " + antrian);

        System.out.println("Antrian Pertama: " + antrian.peek());
        System.out.println("Tamu yang sudah masuk: " + antrian.poll());

        //isEmpty: Mengecek apakah queue kosong 
        System.out.println("Apakah tamu sudah masuk semua? " + antrian.isEmpty());


        //clear:  Mengosongkan seluruh isi antrean 
        antrian.clear();
        System.out.println("Semua tamu masuk : " + antrian);

        System.out.println("Apakah tamu sudah masuk semua? " + antrian.isEmpty());

    }
}
