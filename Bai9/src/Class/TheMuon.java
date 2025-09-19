package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class TheMuon extends SinhVien {
	private int soMuon_122;
	private Date ngayMuon_122;
	private Date hanTra_122;
	private String soHieu_122;
	public TheMuon() {
	}
	public TheMuon(int soMuon, Date ngayMuon, String soHieu) {
		this.soMuon_122 = soMuon;
		this.ngayMuon_122 = ngayMuon;
		this.soHieu_122 = soHieu;
	}
	public void nhapThongTin(Scanner sc) {
		super.nhapThongTin(sc);
		System.out.print("\tNhap so muon: ");
		soMuon_122 = sc.nextInt();
		sc.nextLine();
		System.out.print("\tNhap ngay muon: ");
		String strngayMuon_122 = sc.nextLine();
		ngayMuon_122 = strToDate(strngayMuon_122);
		String strNgayTra = "31-12-2020";
		hanTra_122 = strToDate(strNgayTra);
		System.out.println("\tNhap so hieu: ");
		soHieu_122 = sc.nextLine();
	}
	private Date strToDate(String strngayMuon_122) {
		Date date = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		try {
			date = sdf.parse(strngayMuon_122);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}
		return date;
	}
	public void hienThiThongTin() {
		super.hienThiThongTin();
		System.out.println("\tSo phieu muon: " + soMuon_122);
		System.out.println("\tNgay muon: " + ngayMuon_122);
		System.out.println("\tHan tra: " + hanTra_122);
		System.out.println("\tSo hieu: " + soHieu_122);
	}
	public Date getHanTra() {
		return hanTra_122;
	}
}
