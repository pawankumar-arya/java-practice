public class Fibonacci {
	public static void main(String[] args) {
		int n = 5 ;
		int fTerm = 0 ;
		int sTerm = 1 ;
		for(int i=1; i<=n; i++) {
			int nextTerm = fTerm + sTerm ;
			System.out.println(nextTerm);
			fTerm = sTerm ;
			sTerm = nextTerm ;
		}
	}
}
