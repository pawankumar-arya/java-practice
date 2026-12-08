public class YoungOfThree {
	public static void main(String[] args) {
		int num1 = 10;
		int num2 = 20;
		int num3 = 15;
		int youngest;

		if (num1 < num2 && num1 < num3) {
			youngest = num1;
		} else if (num2 < num1 && num2 < num3) {
			youngest = num2;
		} else {
			youngest = num3;
		}

		System.out.println("The youngest number is: " + youngest);
	}
}
