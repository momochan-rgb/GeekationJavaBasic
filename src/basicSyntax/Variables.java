package basicSyntax;

public class Variables {
	public static void main(String[] args) {
		int num1 = 2;
		double num2 = 1.1;
		String hed = "私の好きな";
		String joshi = "は";
		String foot = "です。";
		
		System.out.println(num1);
		System.out.println(num2);
		System.out.println(hed + "整数" + joshi + num1 + foot);
		System.out.println(hed + "少数" + joshi + num2 + foot);
	}
}
