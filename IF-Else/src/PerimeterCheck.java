public class PerimeterCheck {
	public static void main(String[] args) {
		int length = 5;
		int breadth = 10;
		int perimeter = 2 * (length + breadth);

		if(perimeter > 30){
			System.out.println("The perimeter is greater than 30.");
		}else{
			System.out.println("The perimeter is not greater than 30.");
		}
	}
}
