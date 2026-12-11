public class RightAngle {
	public static void main(String[] args) {
		int size = 5; // Size of the right angle triangle pattern
		for (int i = 1; i <= size; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
