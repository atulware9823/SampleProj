

public class SwapTwoNo {

	public static void swapNo(int a, int b) {
		int c = a;
		a = b;
		b = c;
		System.out.println("a: " + a + " b: " + b);
	}

	public static void withoutThirdVar(int a, int b) {
		a = a + b;
		b = a - b;
		a -= b;
		System.out.println("a: " + a + " b: " + b);
	}

	public static void main(String[] args) {

		swapNo(2, 5);
		withoutThirdVar(3, 5);

	}

}
