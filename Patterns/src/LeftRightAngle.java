public class LeftRightAngle {
	public static void main(String[] args) {
		int n = 5; // Number of rows

		// Left angle triangle
		System.out.println("Left Angle Triangle:");
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println();
		}

		System.out.println();

		// Right angle triangle
		System.out.println("Right Angle Triangle:");
		for (int i = 1; i <= n; i++) {
			for (int j = 1; j <= n - i; j++) {
				System.out.print("  "); // Print spaces
			}
			for (int k = 1; k <= i; k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}
