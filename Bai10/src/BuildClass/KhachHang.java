package BuildClass;
import java.util.Scanner;
public class KhachHang {
	protected String tenChuHo_122;
	protected int soNha_122;
	protected String maCongTo_122;
	public KhachHang() {

	}
	public KhachHang(String tenChuHo, int soNha, String maCongTo) {
		this.tenChuHo_122 = tenChuHo;
		this.soNha_122 = soNha;
		this.maCongTo_122 = maCongTo;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ten chu ho: ");
		tenChuHo_122 = sc.nextLine();
		System.out.print("\tNhap so nha: ");
		soNha_122 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ma cong to: ");
		maCongTo_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tTen chu ho: " + tenChuHo_122);
		System.out.println("\tSo nha: " + soNha_122);
		System.out.println("\tMa cong to: " + maCongTo_122);
	}
}
