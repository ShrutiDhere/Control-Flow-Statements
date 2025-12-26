//write a program to classify a temperature as Hot,Warm,Cool,or Cold.

package ifelse_statement;

public class question_11 {
     public static void main(String[] args) {
		int temp=8;
		if(temp>=35) {
			System.out.println("Hot Temperature");
		}else if(temp>=25 && temp<=34) {
			System.out.println("Warm Temperature");
		}else if(temp>=15 && temp<=24) {
			System.out.println("Cool Temperature");
		}else if(temp<=15) {
			System.out.println("Cold Temperature");
		}else {
			System.out.println("Invalid Output");
		}
	}
}
