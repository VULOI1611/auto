package Day4;

public class Motobike {
	//đối tượng 
	static String hangxe;
	static String mauxe;
	static String bienso;
	static String ngaydangky;
	//phương thức 
	public static String getCar()
	{	
		return "Hãng xe: " + hangxe + " \t Màu xe: " + mauxe + " \t Biển số: " + bienso + " \t Ngày đăng ký: " + ngaydangky;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Motobike oto = new Motobike();
		oto.hangxe = "Honda";
		oto.mauxe = "Đen";
		oto.bienso = "34B4 - 41519";
		oto.ngaydangky = "14/05/2025";
		System.out.println("Thông tin xe ô tô thứ nhất là: " + getCar());
	}

}
