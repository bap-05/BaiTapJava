package Class;
import java.util.Scanner;
public class CBGV extends Nguoi {
	private double luongCung_122;
	private double thuong_122;
	private double phat_122;
	private double luongThucLinh_122;
	public CBGV() {

	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap luong cung: ");
		luongCung_122 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap thuong: ");
		thuong_122 = sc.nextDouble();
		sc.nextLine();
		System.out.print("\tNhap phat: ");
		phat_122 = sc.nextDouble();
		sc.nextLine();
		luongThucLinh_122 = luongCung_122 + thuong_122 - phat_122;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tLuong cung: " + luongCung_122);
		System.out.println("\tthuong: " + thuong_122);
		System.out.println("\tphat: " + phat_122);
		System.out.println("\tLuong thuc linh: " + luongThucLinh_122);
	}
	public double getLuongThucLinh() {
		return luongThucLinh_122;
	}
}
