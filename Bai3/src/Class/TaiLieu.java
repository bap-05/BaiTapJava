package Class;
import java.util.Scanner;
public class TaiLieu {
	private String maTaiLieu_122;
	private String tenNXB_122;
	private int soBanPhatHanh_122;
	public TaiLieu() {

	}
	public TaiLieu(String maTaiLieu, String tenNXB, int soBanPhatHanh) {
		this.maTaiLieu_122 = maTaiLieu;
		this.tenNXB_122 = tenNXB;
		this.soBanPhatHanh_122 = soBanPhatHanh;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ma tai lieu: ");
		maTaiLieu_122 = sc.nextLine();
		System.out.print("\tNhap ten nha xuat ban: ");
		tenNXB_122 = sc.nextLine();
		System.out.print("\tNhap so ban phat hanh: ");
		soBanPhatHanh_122 = sc.nextInt();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tMa tai lieu: " + maTaiLieu_122);
		System.out.println("\tTen nha xuat ban: " + tenNXB_122);
		System.out.println("\tSo ban phat hanh: " + soBanPhatHanh_122);
	}
	public String getmaTaiLieu_122() {
		return maTaiLieu_122;
	}
}
