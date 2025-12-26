//write a program to check whether a number is even,and if even, check
//whether it is greater than 50.

package ifelse_statement;

public class question_14 {
    public static void main(String[] args) {
		int num=62;
		if(num%2==0) {
			System.out.println("Number " + num + " = It is Even Number");
		if(num>=50) {
			System.out.println("Number " + num + " = greater than 50" );
		}else {
			System.out.println("Number " + num + " = Smaller than 50");
		}
	}else {
		System.out.println("Number " + num + " = It is Odd Number");
	}
}
}
