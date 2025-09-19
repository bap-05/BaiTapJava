package Class;
import java.util.Scanner;
public class PhanSo {
	private int tuSo_122;
	private int mauSo_122;
	public PhanSo() {
		tuSo_122 = 0;
		mauSo_122 = 1;
	}
	public PhanSo(int tuSo_122, int mauSo_122) {
		this.tuSo_122 = tuSo_122;
		this.mauSo_122 = mauSo_122;
	}
	public void nhapPS(Scanner sc) {
		int a;
		int b;
		do {
			System.out.print("\tNhap vao tu so: ");
			a = sc.nextInt();
			System.out.print("\tNhap vao mau so: ");
			b = sc.nextInt();
			if (b == 0) {
				System.out.println("Mau so khong duoc bang 0. Hay nhap lai!");
			} else {
				tuSo_122 = a;
				mauSo_122 = b;
			}
		} while (b == 0);
	}
	public void hienThiPS() {
		if (tuSo_122 * mauSo_122 < 0) {
			System.out.println("\t-" + Math.abs(tuSo_122) + "/" + Math.abs(mauSo_122));
		} else {
			System.out.println("\t" + Math.abs(tuSo_122) + "/" + Math.abs(mauSo_122));
		}
	}
	public PhanSo congPS(PhanSo ps2) {
		int a = tuSo_122 * ps2.mauSo_122 + ps2.tuSo_122 * mauSo_122;
		int b = mauSo_122 * ps2.mauSo_122;

		return new PhanSo(a, b);
	}
	public PhanSo truPS(PhanSo ps2) {
		int a = tuSo_122 * ps2.mauSo_122 - ps2.tuSo_122 * mauSo_122;
		int b = mauSo_122 * ps2.mauSo_122;
		return new PhanSo(a, b);
	}
	public PhanSo nhanPS(PhanSo ps2) {
		int a = tuSo_122 * ps2.tuSo_122;
		int b = mauSo_122 * ps2.mauSo_122;
		return new PhanSo(a, b);
	}
	public PhanSo chiaPS(PhanSo ps2) {
		int a = tuSo_122 * ps2.mauSo_122;
		int b = mauSo_122 * ps2.tuSo_122;
		return new PhanSo(a, b);
	}
	private int timUSCLN(int a, int b) {
		int r = a % b;
		while (r != 0) {
			a = b;
			b = r;
			r = a % b;
		}
		return b;
	}
	public boolean kiemTraToiGian() {
		if (timUSCLN(tuSo_122, mauSo_122) == 1) {
			return true;
		}
		return false;
	}
	public void toiGianPS() {
		int x = timUSCLN(tuSo_122, mauSo_122);
		tuSo_122 /= x;
		mauSo_122 /= x;
	}
}
