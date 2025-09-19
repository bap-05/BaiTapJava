package Class;
import java.util.Scanner;
public class TapChi extends TaiLieu {
	private int soPhatHanh_122;
	private int thangPhatHanh_122;
	public TapChi() {

	}
	public TapChi(String maTaiLieu, String tenNXB, int soBanPhatHanh, int soPhatHanh, int thangPhatHanh) {
		super(maTaiLieu, tenNXB, soBanPhatHanh);
		this.soPhatHanh_122 = soBanPhatHanh;
		this.thangPhatHanh_122 = thangPhatHanh;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap so phat hanh: ");
		soPhatHanh_122 = sc.nextInt();
		System.out.print("\tNhap thang phat hanh: ");
		thangPhatHanh_122 = sc.nextInt();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo phat hanh: " + soPhatHanh_122);
		System.out.println("\tThang phat hanh: " + thangPhatHanh_122);
	}
}
