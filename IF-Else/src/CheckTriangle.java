public class CheckTriangle {
	public static void main(String[]args){
		int l=1 , b=2 , h=3;
		if(l==b && l==h){
			System.out.println("Equilateral triangle");
		}else if(l==b || l==h || b==h){
			System.out.println("Isosceles triangle");
		}else{
			System.out.println("Scalene triangle");
		}
	}
}
