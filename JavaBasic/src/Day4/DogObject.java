package Day4;

public class DogObject {
	
	static String name;
	static Float size;
	static Float eag;
	static String color;
	
	public static  String getInfo()
	{
		return "Tên là: " +name+ " | Cân nặng: " + size +" | Tuổi: "+eag+" | Màu :"+color;
	}

	public static void main(String[] args) {
		DogObject.name = "test 1";
		System.out.println(getInfo());
		// TODO Auto-generated method stub
		DogObject becgie = new DogObject();
		becgie.name ="Béc giê";
		becgie.size =  (float) 20 ;
		becgie.eag = (float) 5;
		becgie.color ="Trắng";
		System.out.println ("Con thứ nhất: " + getInfo());
		
		DogObject phoc = new DogObject();
		phoc.name ="Béc giê";
		phoc.size =  (float) 20 ;
		phoc.eag = (float) 5;
		phoc.color ="Trắng";	
		System.out.println ("Con thứ hai: " + getInfo());
	}

}
