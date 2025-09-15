package Baitap.Baitap2;

import java.util.Date;
import java.util.Scanner;

public class GiaoVien extends Nguoi {

    private String maGiaoVien;

    public GiaoVien(String maGiaoVien) {
        this.maGiaoVien = maGiaoVien;
    }

    public GiaoVien(String maGiaoVien, String hoVaten, Date ngaysinh, String gioitinh, int cmnd) {
        super(hoVaten, ngaysinh, gioitinh, cmnd);
        this.maGiaoVien = maGiaoVien;
    }

    public GiaoVien() {
    }

    public String getMaGiaoVien() {
        return maGiaoVien;
    }

    public void setMaGiaoVien(String maGiaoVien) {
        this.maGiaoVien = maGiaoVien;
    }

    public void nhap() {
        super.nhap();
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ma sinh vien: ");
        setMaGiaoVien(scanner.nextLine());
    }

    public void xuat() {
        super.xuat();
        System.out.println(", maGiaoVien=" + getMaGiaoVien());
    }

    public void xepLoaiThiDua() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Chon xep loai thi dua: \n1-loai A, 2-loai B, 3-loai C");
        int danhGia = Integer.parseInt(scanner.nextLine());
        switch (danhGia) {
            case 1:
                System.out.println("Thi dua loai A");
                break;
            case 2:
                System.out.println("Thi dua loai B");
                break;
            case 3:
                System.out.println("Thi dua loai C");
                break;
            default:
                System.out.println("Chon sai");
        }
    }
}
