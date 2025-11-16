public class UnderstandingRecursion {
	public static void main(String[] a) {
		UnderstandingRecursion usr = new UnderstandingRecursion();	
		usr.m1();
	}
	void m1() {
		// Termination condition
		System.out.println("m1 called");
		m1();
	}
	void m2() {
		System.out.println("m2 called");
		m1();
	}
}