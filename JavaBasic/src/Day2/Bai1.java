package Day2;

import java.util.Scanner;

public class Bai1 {
	
	public static void insochan()
	{
		System.out.println("Các số chẵn: ");
		for(int i=0; i<=100; i = i+2)
		{
			System.out.print(i + "    ");
		}
	}
	

	public static void	insochanle()
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Nhập số cần kiểm tra: ");
		int n = sc.nextInt();
		String isEvent;
		
		//Cách 1
		if(n%2 != 0)
		{
			System.out.println("Số vừa nhập là số lẻ ");
		}
		else
		{
			System.out.println("Số vừa nhập là số chẵn");
		}
		//Cách 2 if else rút gọn
		isEvent = (n%2 != 0	) ? "Số vừa nhập là số lẻ ":"Số vừa nhập là số chẵn";
		System.out.println(isEvent);
	}
	
	public static void sochiahetcho5()
	{
		System.out.println("Các số chia hết cho 5 là: ");
		for(int i=0; i<=100; i = i+1)
		{
			if(i%5 == 0)
			{
				System.out.print(i + "    ");
			}
		}
	}
	public static double timsolonhon(double x, double y)
	{
		if(x<y)
		{
			return y;
		}
		else
			return x;
	}
	public static void dothangkinhnghiem()
	{
		
		for(int i=0; i<=48; i++)
		{
			System.out.print(i + " tháng -> ");
			if( i >= 0 & i <= 6)
			{
				System.out.println("Lever của tester là: fresher" );
			}
			else
			{
				if(i >= 6 & i <= 24)
				{
					System.out.println("Lever của tester là: junior" );
				}
				else
				{
					if(i<=48 & i>=24)
					{
						System.out.println("Lever của tester là: senior" );
					}
					else
						System.out.println("Lever của tester là: special list" );
				}
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//insochanle();
		//insochan();
		//System.out.println();
		//sochiahetcho5();
		//System.out.println();
		//System.out.println("Số lớn hơn là :" + timsolonhon(23.4 , 43.9));
		dothangkinhnghiem();
	}

}
