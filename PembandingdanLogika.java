/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operator;

/**
 *
 * @author Raika Maulana Dwi P
 */
public class PembandingdanLogika {
    public static void main(String[] args) {
        int age = 36;
        boolean hasilBanding1 = age < 25;
        boolean hasilBanding2 = age != 26;
        
        double x = 1.0 / 3.0;  // hasil: 0.333333333...
        double y = 0.333333333333333; 
        final double EPSILON = 1E-14;
        
        // Untuk membandingkan bilangan pecahan
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        if (Math.abs(x - y) <= EPSILON) {
            System.out.println("x dan y dianggap SAMA (perbedaan sangat kecil)");
        } else {
            System.out.println("x dan y BERBEDA");
        }
        // Membandingkan String
        String mhs1 = "Raika", mhs2 = "raika";
        String hasil = (mhs1.equals(mhs2)) ? "sama" : "tidak sama";
        // jangan pakai (mhs1 == mhs2)? walau berjalan, tapi ada warning
        System.out.println(mhs1 +" dengan "+ mhs2 +" apakah sama? "+ hasil + ". Krn case sensitive");
        hasil = (mhs1.equalsIgnoreCase(mhs2)) ? "sama" : "tidak sama";
        System.out.println(mhs1 +" dengan "+ mhs2 +" apakah sama? "+ hasil + ". Krn case insensitive");
        
        // Logika
        boolean status = false;
        System.out.println("== Operator Logika ==");

        // AND (&&)
        System.out.println("(5 < 10) && (10 < 15) : " + ((5 < 10) && (10 < 15))); // true && true = true
        System.out.println("(5 > 10) && (10 < 15) : " + ((5 > 10) && (10 < 15))); // false && true = false

        // OR (||)
        System.out.println("(5 > 10) || (10 < 15) : " + ((5 > 10) || (10 < 15))); // false || true = true
        System.out.println("(5 > b) || (b > 15) : " + ((5 > 10) || (10 > 15))); // false || false = false

        // NOT (!)
        System.out.println("!(5 == 5) : " + (!(5 == 5))); // true jadi false
        System.out.println("!(status) : " + (!status));   // false jadi true

        // Kombinasi
        System.out.println("(5 < 10) && !(15 < 10) : " + ((5 < 10) && !(15 < 10))); // true && !(false) = true
    }
}
