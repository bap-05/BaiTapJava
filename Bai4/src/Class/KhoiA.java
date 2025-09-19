package Class;
import java.util.Scanner;
public class KhoiA extends ThiSinh {
	private String mon1_122;
	private String mon2_122;
	private String mon3_122;
	public KhoiA() {

	}
	public KhoiA(String mon1, String mon2, String mon3) {
		this.mon1_122 = mon1;
		this.mon2_122 = mon2;
		this.mon3_122 = mon3;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap mon 1: ");
		mon1_122 = sc.nextLine();
		System.out.print("\tNhap mon 2: ");
		mon2_122 = sc.nextLine();
		System.out.print("\tNhap mon 3: ");
		mon3_122 = sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tTo hop mon thi: " + mon1_122 + " - " + mon2_122 + " - " + mon3_122);
	}
}
