package basicSyntax;

public class Calculation {
	public static void main(String[] args) {
		String TEMPLATE_VARIABLE = "変数%sは%dです"; 

		int x = 5;
		int y = 10;
		int z = x + y;
		
		double a = 5.25;
		double doubleSum = a + 2.5;
		double doubleMultiplication = a * 3.0;
		int b = (int)a;
		b += 10;
			
		System.out.println(String.format(TEMPLATE_VARIABLE, "z", z));
		System.out.println(String.format(TEMPLATE_VARIABLE, "a", a));
		System.out.println(String.format(TEMPLATE_VARIABLE, "b", b));
	}	
}
