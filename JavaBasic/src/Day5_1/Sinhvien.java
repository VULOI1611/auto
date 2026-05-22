package Day5_1;

public class Sinhvien extends Nguoi {
	public int sotinchi;
	public double diemtongket;
	public double tinhdiem()
	{
		return sotinchi*diemtongket;
	}
	public void dichoi()
	{
		System.out.println("Sinh viên đi chơi sau khi làm xong bài tập và còn tiền");
	}
}
