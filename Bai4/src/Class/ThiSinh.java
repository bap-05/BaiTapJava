package Class;
import java.util.Scanner;
public class ThiSinh {
	private int soBD_122;
	private String hoTen_122;
	private String diaChi_122;
	private String dienUuTien_122;
	public ThiSinh() {
	}
	public ThiSinh(int soBD, String hoTen, String diaChi, String dienUuTien) {
		this.soBD_122 = soBD;
		this.hoTen_122 = hoTen;
		this.diaChi_122 = diaChi;
		this.dienUuTien_122 = dienUuTien;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap so bao danh: ");
		soBD_122 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap dia chi: ");
		diaChi_122 = sc.nextLine();
		System.out.print("\tNhap dien uu tien: ");
		dienUuTien_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		System.out.println("\tSo bao danh: " + soBD_122);
		System.out.println("\tHo ten: " + hoTen_122);
		System.out.println("\tDia chi: " + diaChi_122);
		System.out.println("\tDien uu tien: " + dienUuTien_122);
	}
	public int getSoBD() {
		return soBD_122;
	}
}
