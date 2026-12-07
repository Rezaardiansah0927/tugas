import java.util.LinkedList;

public class Linkedlist {

    // 

    public static void main(String[] args) {
        LinkedList <String> students = new LinkedList<String>(); // Membuat dari arraylist ke linked list
        students.addFirst("Azer"); // kita bisa menambahkan Azer paling depan 
        students.add("Asep");
        students.add("Udin");
        students.add("Dodi");
        students.addLast("Deden"); // kita bisa menambahkan Deden paling belakang 

        System.out.println("Untuk mengambil data depan ");
        System.out.println(students.getFirst()); // untuk mengambil indeks pertama yaitu Azer
        System.out.println("Untuk mengambil data belakang ");
        System.out.println(students.getLast()); // untuk mengambil indeks terakhir yaitu Deden
        System.out.println("Untuk mengambil data indeks 2 ");
        System.out.println(students.get(2)); // untuk mengambil indeks 2 yaitu Udin
        System.out.println("Jumlah data dari linkedlist ");
        System.out.println(students.size()); // Jumlah data dari linkedlist yaitu 5

        System.out.println();
        System.out.println("Menampilkan semua data dari linkedlist ");
        for (String name:students) { //foreach in JAVA
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Menghapus data dari linkedlist ");
        students.remove(3); // menghapus yusuf, dan yudin akan menggantikan indeksnya

        System.out.println();
        System.out.println("Menampilkan semua data dari linkedlist ");
        for (String name:students) { // Foreach in JAVA
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Mengganti data dari linkedlist ");
        students.set(3,"Ahmad"); // mengganti yudin menjadi ahmad

        System.out.println();
        System.out.println("Menampilkan semua data dari linkedlist ");
        for (String name:students) { //foreach in JAVA
            System.out.println(name);
        }

        System.out.println();
        System.out.println("Menghapus semua data dari linkedlist ");
        students.clear(); // membersihkan semua data di linkedlist
        System.out.print(students.size());
    }
}

// kapan menggunakan array list dan linked list
// ArrayList lebih baik digunakan ketika kita membutuhkan akses cepat ke elemen berdasarkan indeks, 
// karena ArrayList menggunakan array di belakang layar, sehingga akses ke elemen tertentu lebih cepat. 
// Namun, jika kita sering menambahkan atau menghapus elemen di tengah daftar, LinkedList lebih efisien karena hanya perlu mengubah referensi pointer, 
// sedangkan ArrayList harus memindahkan elemen-elemen lainnya.