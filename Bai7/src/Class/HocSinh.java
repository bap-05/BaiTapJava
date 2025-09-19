package Class;
import java.util.Scanner;
public class HocSinh extends Nguoi {
	private String lop_122;
	private String khoaHoc_122;
	private String kyHoc_122;
	public HocSinh() {

	}
	public HocSinh(String hoTen, String lop, String khoaHoc, String kyHoc) {
		this.hoTen_122 = hoTen;
		this.lop_122 = lop;
		this.khoaHoc_122 = khoaHoc;
		this.kyHoc_122 = kyHoc;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap lop_122: ");
		lop_122 = sc.nextLine();

		System.out.print("\tNhap khoa hoc: ");
		khoaHoc_122 = sc.nextLine();

		System.out.print("\tNhap ky hoc: ");
		kyHoc_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tlop_122: " + lop_122);
		System.out.println("\tKhoa hoc: " + khoaHoc_122);
		System.out.println("\tKy hoc: " + kyHoc_122);
	}
	public String getLop() {
		return lop_122;
	}
}
