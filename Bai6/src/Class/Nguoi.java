package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen_122;
	protected Date ngaySinh_122;
	protected int CMND_122;
	public Nguoi() {

	}
	public Nguoi(String hoTen, Date ngaySinh, int CMND) {
		this.hoTen_122 = hoTen;
		this.ngaySinh_122 = ngaySinh;
		this.CMND_122 = CMND;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_122 = strToDate(strDate);
		System.out.print("\tNhap CMND: ");
		CMND_122 = sc.nextInt();
	}
	private Date strToDate(String strDate) {
		Date date = null;
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");

		try {
			date = sdf.parse(strDate);
		} catch (ParseException e) {
			System.out.println("Loi dinh dang ngay thang!");
		}

		return date;
	}
	public void hienThiThongTin() {
		System.out.println("\tHo ten: " + hoTen_122);
		System.out.println("\tNgay sinh: " + ngaySinh_122);
		System.out.println("\tCMND: " + CMND_122);
	}
	public int getCMND() {
		return CMND_122;
	}
}
