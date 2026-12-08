public class CalPercGrade {
	public static void main(String[] args) {
		int marks = 85;
		double percentage = (double) marks / 100 * 100;
		char grade;
		if (percentage >= 90) {
			grade = 'A';
		} else if (percentage >= 80) {
			grade = 'B';
		} else if (percentage >= 70) {
			grade = 'C';
		} else {
			grade = 'D';
		}
		System.out.println("Percentage: " + percentage);
		System.out.println("Grade: " + grade);
	}
}
