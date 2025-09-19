package Class;
import java.util.Scanner;
public class Sach extends TaiLieu {
	private String tacGia_122;
	private int soTrang_122;
	public Sach() {

	}
	public Sach(String maTaiLieu, String tenNXB, int soBanPhatHanh, String tacGia, int soTrang) {
		super(maTaiLieu, tenNXB, soBanPhatHanh);
		this.tacGia_122 = tacGia;
		this.soTrang_122 = soTrang;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap tac gia: ");
		tacGia_122 = sc.nextLine();
		System.out.print("\tNhap so trang: ");
		soTrang_122 = sc.nextInt();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\ttac gia: " + tacGia_122);
		System.out.println("\tSo trang: " + soTrang_122);
	}
}
