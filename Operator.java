/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operator;

/**
 *
 * @author Raika Maulana Dwi P
 */
public class Operator {
    public static void main(String[] args) {
        // Aritmatika
        System.out.println("5 + 2 = " + (5 + 2));
        System.out.println("7 - 3 = " + (7 - 3));
        System.out.println("5 x 3 = " + (5 * 3));
        System.out.println("10 / 5 = " + (10 / 5));
        System.out.println("Sisa bagi 10 % 4 = " + (10 % 4));
        System.out.println("Akar 16 = " + (int) Math.sqrt(16)); // Type-casting
        System.out.println("2 pangkat 4 = " + (int) Math.pow(2, 4));
        System.out.println("Pembulatan terdekat desimal 21.553 = " + Math.round(21.553));
        System.out.println("Angka terkecil antara 20 dan 10 = " + Math.min(20, 10));
        System.out.println("Angka terbesar antara 20 dan 10 = " + Math.max(20, 10));
        
        // Penugasan
        int m = 0;  
        System.out.println("Nilai awal x = " + m);
        m += 4;  // 0 + 4
        System.out.println("Setelah x += 4, x = " + m);
        m -= 2;  // 4 - 2
        System.out.println("Setelah x -= 2, x = " + m);
        m *= 6;  // 2 * 6 = 12
        System.out.println("Setelah x *= 6, x = " + m);
        m /= 3;  // 12 / 3 = 4
        System.out.println("Setelah x /= 3, x = " + m);
        m %= 2;  // 4 % 2 = 0
        System.out.println("Setelah x %= 2, x = " + m);
        
        // Penggabungan
        String nama = "Raika Maulana Dwi Putra";
        System.out.println("Mahasiswa : " + nama); // menggabungkan variabel
        
        // Increment
        System.out.println("\nIncrement");
        int a, b, c;
        a = 42;
        System.out.println("Nilai a awal = "+ a +", b = a++");
        b = a++;
        System.out.println("nilai a = "+ a +", nilai b = "+ b);
        c = ++a;
        System.out.println("c = ++a\nnilai a = "+ a +", nilai c = "+ c);
        
        int w, x, y, z;
        x = 5; w = 5;
        System.out.println("\nx = 5, w = 5");
        y = 8 - x++;
        z = 8 - ++w;
        System.out.println("y = 8 - x++ = " + y);
        System.out.println("z = 8 - ++w = " + z);
        
        // Decrement
        System.out.println("\nDecrement");
        int i, j, k;
        i = 42;
        System.out.println("Nilai i awal = "+ i +", j = i--");
        j = i--;
        System.out.println("nilai i = "+ i +", nilai j = "+ j);
        k = --i;
        System.out.println("k = --i\nnilai i = "+ i +", nilai k = "+ k);
        
        w = 0; x = 0; y = 0; z = 0;
        x = 5; w = 5;
        System.out.println("\nx = 5, w = 5");
        y = 8 - x--;
        z = 8 - --w;
        System.out.println("y = 8 - x++ = " + y);
        System.out.println("z = 8 - ++w = " + z);
    }
}
