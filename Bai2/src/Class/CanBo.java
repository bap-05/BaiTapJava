package Class;
import java.util.Scanner;
public class CanBo {
	private String hoTen_122;
	private String ngaySinh_122;
	private String gioiTinh_122;
	private String diaChi_122;

	public CanBo() {

	}
	public CanBo(String hoTen_122, String ngaySinh_122, String gioiTinh_122, String diaChi_122) {
		this.hoTen_122 = hoTen_122;
		this.ngaySinh_122 = ngaySinh_122;
		this.gioiTinh_122 = gioiTinh_122;
		this.diaChi_122 = diaChi_122;
	}


	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap ngay sinh (dd/MM/yyyy): ");
		ngaySinh_122 = sc.nextLine();
		System.out.print("\tNhap gioi tinh: ");
		gioiTinh_122 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_122);
		System.out.println("\tNgay sinh: " + ngaySinh_122);
		System.out.println("\tGioi tinh: " + gioiTinh_122);
		System.out.println("\tDia chi: " + diaChi_122);
	}
	public String gethoTen_122() {
		return this.hoTen_122;
	}
}
