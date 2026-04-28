public class Tugas_5_2 {
 public static void main(String[] args) {
        
        // Membuat array
        int[] angka = new int[6];
        angka[1]=2;
        angka[2]=4;
        angka[3]=6;
        angka[4]=8;
        angka[5]=10;
        
        // Menampilkan array dari belakang
        for (int i = angka.length - 1; i >= 1; i--) {
            System.out.println("Urutan ke-" + (i) + " : " + angka[i]);
        }
    }   
}
