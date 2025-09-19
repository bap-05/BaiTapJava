package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
	private String hoTen_122;
	private Date ngaySinh_122;
	private String ngheNghiep_122;
	public Nguoi() {

	}
	public Nguoi(String hoTen, Date ngaySinh, String ngheNghiep) {
		this.hoTen_122 = hoTen;
		this.ngaySinh_122 = ngaySinh;
		this.ngheNghiep_122 = ngheNghiep;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_122 = strToDate(strDate);
		System.out.print("\tNhap nghe nghiep: ");
		ngheNghiep_122 = sc.nextLine();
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
		System.out.println("\tNgay sinh: " + dateToString(ngaySinh_122));
		System.out.println("\tNghe nghiep: " + ngheNghiep_122);
	}
	private String dateToString(Date date) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		String strDate = sdf.format(date);
		return strDate;
	}
	public Date getNgaySinh() {
		return ngaySinh_122;
	}
}
