//write a program to find grade of a student based on marks.
//90-100 = Grade A
//75-89  =  Grade B
//50-74  = Grade C
//35-49  = Grade D
//Below 35= Fail

package ifelse_statement;
public class question_7 {
       public static void main(String[] args) {
		int marks = 93;
		if(marks>=90 && marks<=100) {
			System.out.println("Grade A");
		}
		else if(marks>=75 && marks<=89) {
			System.out.println("Grade B");
		}
		else if(marks>=50 && marks<=74) {
			System.out.println("Grade C");
		}
		else if(marks>=35 && marks<=49) {
			System.out.println("Grade D");
		}
		else if(marks<35) {
			System.out.println("Fail");
		}
		else {
			System.out.println("Invalid Output");
		}
	}
}
