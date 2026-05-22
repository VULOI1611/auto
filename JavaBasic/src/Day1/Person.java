package Day1;
import java.util.Scanner;
public class Person {
	
	public static void printLagerNumber(double st1, double st2)
	{
		if(st1 > st2)
		{
			System.out.print("Số lớn hơn là: " + st1	 );
		}
		else
			System.out.print("Số lớn hơn là: " + st2	);
	}
	
	public static void array()
	{
		//tạo mảng nặc danh
		int[] mang1 = {1,5,3,4,7};
		System.out.println("Giá trị của mảng 1 là:");
		for(int i=0; i < mang1.length; i++)
		{
			System.out.print(mang1[i] + "   ");
		}
		
		int[] mang2 = new int[10];
		int tongmang2 = 0;
		System.out.println();
		System.out.println("Giá trị của mảng 2 là:");
		for(int i=0; i < mang2.length; i++)
		{
			mang2[i] = i+1;
			System.out.print(mang2[i] + "   ");
			tongmang2 = tongmang2 + mang2[i];
		}
		System.out.println();
		System.out.println("Tổng mảng 2 là : " + tongmang2 );
	}
	
	public static void tinhBieuthuc()
	{
		double kq = (200*34)/5;
		System.out.print("(200*34)/5 = ");
		System.out.print(kq);
	}
	public static void main(String[] args) {
		System.out.println("Your name");
		System.out.println("Your email");
		System.out.println("Your mobile number");
		//gọi lớp scanner để dùng các hàm nhập từ bàn phím
		//Scanner sc = new Scanner(System.in);
		//System.out.println("Nhập số thứ nhất:");
		//double st1 = sc.nextDouble();
		//System.out.println("Nhập số thứ :");
		//double st2 = sc.nextDouble();
		//printLagerNumber(st1, st2);
		array();
		tinhBieuthuc();
	}

}
