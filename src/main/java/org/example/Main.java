package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static String[] bienSo;
    static int n = 0;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n************** QUẢN LÝ BIỂN SỐ XE **************");
            System.out.println("1. Thêm các biển số xe");
            System.out.println("2. Hiển thị danh sách biển số xe");
            System.out.println("3. Tìm kiếm biển số xe");
            System.out.println("4. Tìm biển số xe theo mã tỉnh");
            System.out.println("5. Sắp xếp biển số xe tăng dần");
            System.out.println("6. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    themBienSo();
                    break;
                case 2:
                    hienThi();
                    break;
                case 3:
                    timBienSo();
                    break;
                case 4:
                    timTheoMaTinh();
                    break;
                case 5:
                    sapXep();
                    break;
                case 6:
                    System.out.println("Thoát chương trình.");
                    break;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 6);
    }

    // Thêm biển số
    static void themBienSo() {

        System.out.print("Nhập số lượng biển số: ");
        n = sc.nextInt();
        sc.nextLine();

        bienSo = new String[n];

        String regex = "^[0-9]{2}[A-Z]-[0-9]{3}\\.[0-9]{2}$";

        for (int i = 0; i < n; i++) {

            while (true) {
                System.out.print("Biển số " + (i + 1) + ": ");
                String bs = sc.nextLine().toUpperCase();

                if (bs.matches(regex)) {
                    bienSo[i] = bs;
                    break;
                } else {
                    System.out.println("Sai định dạng! Ví dụ: 30F-123.45");
                }
            }
        }
    }

    // Hiển thị
    static void hienThi() {

        if (bienSo == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.println("Danh sách biển số:");

        for (String s : bienSo) {
            System.out.println(s);
        }
    }

    // Tìm biển số
    static void timBienSo() {

        if (bienSo == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.print("Nhập biển số cần tìm: ");
        String tim = sc.nextLine().toUpperCase();

        boolean found = false;

        for (String s : bienSo) {
            if (s.equals(tim)) {
                System.out.println("Đã tìm thấy: " + s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy.");
        }
    }

    // Tìm theo mã tỉnh
    static void timTheoMaTinh() {

        if (bienSo == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        System.out.print("Nhập mã tỉnh: ");
        String ma = sc.nextLine();

        boolean found = false;

        System.out.println("Các biển số thuộc mã tỉnh " + ma + ":");

        for (String s : bienSo) {

            if (s.startsWith(ma)) {
                System.out.println(s);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Không có biển số nào.");
        }
    }

    // Sắp xếp
    static void sapXep() {

        if (bienSo == null) {
            System.out.println("Chưa có dữ liệu!");
            return;
        }

        Arrays.sort(bienSo);

        System.out.println("Danh sách sau khi sắp xếp:");

        for (String s : bienSo) {
            System.out.println(s);
        }
    }

}
