package basicSyntax;

public class Calculation {
	public static void main(String[] args) {

		int x = 5;
		int y = 10;
		int z = x + y;
		
		double a = 5.25;
		a += 2.5;
		a *= 3.0;
		
		int b = (int) a;
		b += 10;
			
		System.out.println(String.format("変数%sの値は%dです", "z", z));
		System.out.println(String.format("変数%sの値は%.2fです", "a", a));
		System.out.println(String.format("変数%sの値は%dです", "b", b));
	}	
}
