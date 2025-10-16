
public class Pet {
	
	String name;
	int age;
	String type;
	
	Pet(String n){
		
		name = n;
		age = 0;
		type = "不明";
		
	}
	
	Pet(){
		
		name = "未設定";
		age = 0;
		type = "不明";
		System.out.println("ペットを登録しました(未設定)");
		
	}
	
	Pet(String n, int a){
		
		name = n;
		age = a;
		type = "不明";
		
	}
	
	Pet(String n, int a, String t){
		
		name = n;
		age = a;
		type = t;
	}
	
	void showInfo() {
		System.out.println( type + "の" + name + ":" + age + "歳");
	}

}
