//write a program to print a message based on age group.
//0-12 = child
//13-19 = Teenager
//20-59 = Adult
//60+ Senior citizen

package ifelse_statement;

public class question_10 {
      public static void main(String[] args) {
		int age=14;
		if(age>=0 && age<=12) {
			System.out.println("Child");
		}else if(age>=13 && age<=19) {
			System.out.println("Teenager");
		}else if(age>=20 && age<=59) {
			System.out.println("Adult");
		}else if(age<=60) {
			System.out.println("Senior Citizen");
		}else {
			System.out.println("Invalid output");
		}
		
	}
}
