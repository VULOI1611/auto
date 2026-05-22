package Day4;

public class Taxi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Xe Taxi =new Xe();
		Taxi.setLoaixe("Taxi");
		Taxi.setTenxe("Vin");
		Taxi.setVantocmax((float) 100);
		System.out.print(Taxi.getLoaixe()+"\t"+Taxi.getTenxe()+"\t"+Taxi.getVantocmax());
	}

}
