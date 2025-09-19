package Class;
import java.util.Scanner;
public class KhachTro extends Nguoi {
	private int soNgayTro_122;
	private String loaiPhong_122;
	private double giaPhong_122;
	public KhachTro() {

	}
	public KhachTro(String hoTen, int CMND, int soNgayTro, String loaiPhong, double giaPhong) {
		this.hoTen_122= hoTen;
		this.CMND_122 = CMND;
		this.soNgayTro_122 = soNgayTro;
		this.loaiPhong_122 = loaiPhong;
		this.giaPhong_122 = giaPhong;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);

		System.out.print("\tNhap so ngay tro: ");
		soNgayTro_122 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap loai phong: ");
		loaiPhong_122 = sc.nextLine();
		System.out.print("\tNhap gia phong: ");
		giaPhong_122 = sc.nextDouble();
		sc.nextLine();
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo ngay tro: " + soNgayTro_122);
		System.out.println("\tLoai phong: " + loaiPhong_122);
		System.out.println("\tGia phong: " + giaPhong_122);
	}
	public int getSoNgayTro() {
		return soNgayTro_122;
	}
	public double getGiaPhong() {
		return giaPhong_122;
	}
}
