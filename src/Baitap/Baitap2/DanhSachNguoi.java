
package Baitap.Baitap2;
    
import java.util.ArrayList;

public class DanhSachNguoi {
    private ArrayList<Nguoi> ds;

    public DanhSachNguoi() {
        ds = new ArrayList<>();
    }

    public void nhap(Nguoi nguoi) {
        nguoi.nhap();
        ds.add(nguoi);
    }

    public void xuat() {
        if (ds.isEmpty()) {
            System.out.println("Danh sach rong");
        } else {
            for (Nguoi n : ds) {
                n.xuat();
                System.out.println("-----------------------");
            }
        }
    }
}

