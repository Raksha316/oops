package com.rakshaa;
class G{
	
	int a = 10;
}

class H extends G{
	
	int B = 20;
}

public class inhertence4 {
	public static void main(String[] args) {
		
		G aa = new H();
		System.out.println(aa.a);
		
	}

}
