package Class;
import java.util.Scanner;
public class SinhVien {
	protected String hoTen_122;
	protected String maSV_122;
	protected String ngaySinh_122;
	protected String lop_122;
	public SinhVien() {
	}
	public SinhVien(String hoTen, String maSV, String ngaySinh, String lop) {
		this.hoTen_122 = hoTen;
		this.maSV_122 = maSV;
		this.ngaySinh_122 = ngaySinh;
		this.lop_122 = lop;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap ma sinh vien: ");
		maSV_122 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_122 = sc.nextLine();
		System.out.print("\tNhap lop: ");
		lop_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_122);
		System.out.println("\tNgay sinh: " + ngaySinh_122);
		System.out.println("\tMa sinh vien: " + maSV_122);
		System.out.println("\tlop: " + lop_122);
	}
}
