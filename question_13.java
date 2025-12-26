//write a program to check if person is eligible to vote, and if eligible
//,check it they can contest in elections(age = 25).

package ifelse_statement;

public class question_13 {
    public static void main(String[] args) {
		int Age=26;
		if(Age>=18) {
			System.out.println("Eligible to vote");
		if(Age>=25) {
			System.out.println("Eligible to contest in elections");
		}else {
			System.out.println("Not Eligible to contest in elections");
		}
    }
    else {
			System.out.println("Not Eligible to vote");
		}
}
}
