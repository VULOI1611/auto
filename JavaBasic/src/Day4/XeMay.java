package Day4;

public class XeMay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Xe XeMay = new Xe();
		XeMay.setLoaixe("Honda");
		XeMay.setTenxe("Wave");
		XeMay.setVantocmax((float) 20.9);
		System.out.println(XeMay.getLoaixe() + "\t" + XeMay.getTenxe()+"\t"+ XeMay.getVantocmax());
		
		Xe oto = new Xe();
		oto.setLoaixe("Ô tô");
		oto.setTenxe("Vin");
		oto.setVantocmax((float) 100);
		System.out.print(oto.getLoaixe() + "\t" + oto.getTenxe()+"\t"+ oto.getVantocmax());
	}

}
