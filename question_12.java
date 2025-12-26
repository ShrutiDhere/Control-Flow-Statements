//write a program to check whether a number is Positive,Negative or Zero

package ifelse_statement;

public class question_12 {
     public static void main(String[] args) {
		int n=4;
		if(n==0) {
			System.out.println("The Number " + n + " = Zero");
		}else if(n>=0) {
			System.out.println("The Number " + n + " = Positive");
		}else if(n<=0) {
			System.out.println("The Number " + n + " = negative");
		}else {
			System.out.println("Invalid Output");
		}
	}
}
