package Baitap.Baitap2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int tiepTuc = 1;
        do {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Ban muon nhap thong tin cho ai ? 1 - Sinh vien, 2 - Giao vien: ");
            int luaChon = Integer.parseInt(scanner.nextLine());

            if (luaChon == 1) {
                SinhVien sinhVien = new SinhVien();
                sinhVien.nhap();
                sinhVien.danhGiaRenLuyen();
                sinhVien.xuat();
            } else if (luaChon == 2) {
                GiaoVien giaoVien = new GiaoVien();
                giaoVien.nhap();
                giaoVien.xepLoaiThiDua();
                giaoVien.xuat();
            } else {
                System.out.println("Nhap sai");
            }

            System.out.println("\nTiep tuc? 1-co, 0-khong");
            tiepTuc = Integer.parseInt(scanner.nextLine());

        } while (tiepTuc != 0);
    }

}
