package Baitap.Baitap2;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class Nguoi {

    private String hoVaten;
    private Date ngaysinh;
    private String gioitinh;
    private int cmnd;

    public Nguoi() {
    }

    public Nguoi(String hoVaten, Date ngaysinh, String gioitinh, int cmnd) {
        this.hoVaten = hoVaten;
        this.ngaysinh = ngaysinh;
        this.gioitinh = gioitinh;
        this.cmnd = cmnd;
    }

    public String getHoVaten() {
        return hoVaten;
    }

    public void setHoVaten(String hoVaten) {
        this.hoVaten = hoVaten;
    }

    public Date getNgaysinh() {
        return ngaysinh;
    }

    public void setNgaysinh(Date ngaysinh) {
        this.ngaysinh = ngaysinh;
    }

    public String getGioitinh() {
        return gioitinh;
    }

    public void setGioitinh(String gioitinh) {
        this.gioitinh = gioitinh;
    }

    public int getCmnd() {
        return cmnd;
    }

    public void setCmnd(int cmnd) {
        this.cmnd = cmnd;
    }

    public void nhap() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap thong tin: ");
        System.out.print("Nhap ho va ten: ");
        setHoVaten(scanner.nextLine());
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.print("Ngay sinh(dd/MM/yyyy): ");
        try {
            String ngaySinhbd = scanner.nextLine();
            setNgaysinh(sdf.parse(ngaySinhbd));
        } catch (Exception e) {
            System.out.print("Loi");
        }
        System.out.print("Gioi tinh: ");
        setGioitinh(scanner.nextLine());
        System.out.print("CMND: ");
        setCmnd(Integer.parseInt(scanner.nextLine()));
    }

    public void xuat() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Ho va ten: " + getHoVaten() + ", Ngay sinh: " + sdf.format(getNgaysinh()) + ", Gioi tinh:" + getGioitinh() + ",CMND: " + getCmnd());
    }
}
