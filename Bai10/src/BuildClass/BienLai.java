package BuildClass;
import java.util.Scanner;
public class BienLai extends KhachHang {
	private int chiSoMoi_122;
	private int chiSoCu_122;
	private double tien_122;
	public BienLai() {
	}
	public BienLai(int chiSoMoi, int chiSoCu, double tien) {
		this.chiSoMoi_122 = chiSoMoi;
		this.chiSoCu_122 = chiSoCu;
		this.tien_122 = tien;
	}
	public BienLai(String tenChuHo, int chiSoMoi, int chiSoCu, double tien) {
		this.tenChuHo_122 = tenChuHo;
		this.chiSoMoi_122 = chiSoMoi;
		this.chiSoCu_122 = chiSoCu;
		this.tien_122 = tien;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap chi so moi: ");
		chiSoMoi_122 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap chi so cu: ");
		chiSoCu_122 = sc.nextInt();
		sc.nextLine();
		tien_122 = (chiSoMoi_122 - chiSoCu_122) * 750;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tChi so moi: " + chiSoMoi_122);
		System.out.println("\tChi so cu: " + chiSoCu_122);
		System.out.println("\ttien: : " + tien_122);
	}
}
