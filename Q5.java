class Calculator {
	public static int add(int n1,int n2) {
		return n1+n2;
	}
	public static int multiply(int n1,int n2) {
		return n1*n2;
	}
	public static int square(int n1) {
		return n1*n1;
	}
}

public class Q5 {
	public static void main(String[] args) {
		
		Calculator calc = new Calculator();
		
		int q1 = calc.square(calc.add(calc.multiply(3,4),calc.multiply(5,7)));
		int q2 = calc.add(calc.square(calc.add(4,7)),calc.square(calc.add(8,3)));
		
		System.out.println("(3 * 4 + 5 * 7)^2 = "+q1);
		System.out.println("(4 + 7)^2 + (8 + 3)^2 = "+q2);
	}
}