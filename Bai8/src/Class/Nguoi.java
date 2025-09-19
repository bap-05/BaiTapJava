package Class;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen_122;
	protected String ngaySinh_122;
	protected String queQuan_122;
	public Nguoi() {

	}
	public Nguoi(String hoTen, String ngaySinh, String queQuan) {
		this.hoTen_122 = hoTen;
		this.ngaySinh_122 = ngaySinh;
		this.queQuan_122 = queQuan;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		ngaySinh_122 = sc.nextLine();
		System.out.print("\tNhap que quan: ");
		queQuan_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_122);
		System.out.println("\tNgay sinh: " + ngaySinh_122);
		System.out.println("\tQue quan: " + queQuan_122);
	}
}
