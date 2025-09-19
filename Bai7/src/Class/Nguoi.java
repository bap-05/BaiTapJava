package Class;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;
public class Nguoi {
	protected String hoTen_122;
	protected Date ngaySinh_122;
	protected String queQuan_122;
	public Nguoi() {
	}
	public Nguoi(String hoTen, Date ngaySinh, String queQuan) {
		this.hoTen_122 = hoTen;
		this.ngaySinh_122 = ngaySinh;
		this.queQuan_122 = queQuan;
	}
	public void nhapThongTin(Scanner sc) {
		System.out.print("\tNhap ho ten: ");
		hoTen_122 = sc.nextLine();
		System.out.print("\tNhap ngay sinh: ");
		String strDate = sc.nextLine();
		ngaySinh_122 = strToDate(strDate);
		System.out.print("\tNhap que quan: ");
		queQuan_122 = sc.nextLine();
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
		System.out.println("\tQue quan: " + queQuan_122);
	}
	public String getQueQuan() {
		return queQuan_122;
	}
	public Date getNgaySinh() {
		return ngaySinh_122;
	}
}
