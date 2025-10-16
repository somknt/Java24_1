
public class PetApp {

	public static void main(String[] args) {
		
		Pet p1 = new Pet("ポチ");
		Pet p2 = new Pet("ミケ");
		Pet p3 = new Pet();
		Pet p4 = new Pet("ハナ",3);
		Pet p5 = new Pet("モモ",2,"うさぎ");
		
		
		p1.showInfo();
		p2.showInfo();
		p3.showInfo();
		p4.showInfo();
		p5.showInfo();

	}

}
