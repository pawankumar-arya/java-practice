public class checkEqualNum {
	public static void main(String[] args) {
    int num1 = 10;
    int num2 = 20;
    int num3 = 10;

    if (num1 == num2 && num1 == num3) {
      System.out.println("All three numbers are equal.");
    } else if (num1 == num2 || num1 == num3 || num2 == num3) {
      System.out.println("Two numbers are equal.");
    } else {
      System.out.println("All three numbers are different.");
    }
  }
}
