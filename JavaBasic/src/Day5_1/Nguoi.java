package Day5_1;
// lớp cha (lớp cơ sở)
public class Nguoi {
	private String hoten;
	private String sdt;
	private String quequan;
	public String getHoten() {
		return hoten;
	}
	public void setHoten(String hoten) {
		this.hoten = hoten;
	}
	public String getSdt() {
		return sdt;
	}
	public void setSdt(String sdt) {
		this.sdt = sdt;
	}
	public String getQuequan() {
		return quequan;
	}
	public void setQuequan(String quequan) {
		this.quequan = quequan;
	}
	
	public void dichoi()
	{
		System.out.println("Đi chơi khi có đủ tiền ");
	}
	public String input()
	{
		return getHoten() + "," + getSdt() + "," + getQuequan();
	}
}
