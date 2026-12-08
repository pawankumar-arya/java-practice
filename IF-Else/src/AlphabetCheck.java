public class AlphabetCheck {
	public static void main(String[] args) {
		char ch = 'A';
		if(Character.isAlphabetic(ch)){
			System.out.println(ch + " is a alphabetic character.");
		}else{
			System.out.println(ch + " is not a alphabetic character.");
		}
	}
}
