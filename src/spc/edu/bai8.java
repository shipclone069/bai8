/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class bai8 {
     public static void main(String[] args) {
        // Tao doi tuong Scanner de doc du lieu tu nguoi dung
        Scanner scanner = new Scanner(System.in);
        
        // Nhap ban kinh cua hinh tron
        System.out.print("Nhap ban kinh hinh tron: ");
        double banKinh = scanner.nextDouble();
        
        // Tinh chu vi va dien tich
        double chuVi = 2 * Math.PI * banKinh;
        double dienTich = Math.PI * banKinh * banKinh;
        
        // Hien thi ket qua
        System.out.println("Chu vi hinh tron la: " + chuVi);
        System.out.println("Dien tich hinh tron la: " + dienTich);
        
        // Dong Scanner
        scanner.close();
    }
}

