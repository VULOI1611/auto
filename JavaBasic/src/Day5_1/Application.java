package Day5_1;

public class Application {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Giaovien gv1 = new Giaovien();
		gv1.setHoten("Vũ Thị Lợi");
		gv1.setQuequan("Hải Dương");
		gv1.sotietday = 200;
		System.out.println(gv1.input())	;
		System.out.println(gv1.tinhtongsotienday())	;
		gv1.dichoi();
		
		Sinhvien sv1 = new Sinhvien();
		sv1.setHoten("Nguyễn Thị Lợi");
		sv1.setQuequan("Hà Nội");
		sv1.diemtongket = 9.5;
		sv1.sotinchi = 10;
		System.out.println(sv1.input())	;
		System.out.println(sv1.tinhdiem())	;
		sv1.dichoi();
	}

}
