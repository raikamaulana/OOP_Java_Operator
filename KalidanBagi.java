/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operator;

/**
 *
 * @author Raika Maulana Dwi P
 */
public class KalidanBagi {
    public static void main(String[] args) {
        int x = 32, n = 4;
        int hasil = x >> n; // 32 >> 4 = 2 (32 / 2^4) 
        System.out.println("Hasil 32 >> 4 = " + hasil);
        
        hasil = x << n; // 32 << 4 = 512 (32 / 2^4)
        System.out.println("Hasil 32 << 4 = " + hasil);
    }
}
