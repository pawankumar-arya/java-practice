public class reverseAngle {
	public static void main(String[] args) {
		int size = 5; // Size of the reverse right angle triangle pattern

		for (int i = size; i >= 1; i--) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
