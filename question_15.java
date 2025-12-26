//write a program to check if a year is a Leap year , and if leap,check
//if it is a century year

package ifelse_statement;

public class question_15 {
       public static void main(String[] args) {
		int Year=2100;
		if(Year%4==0) {
			System.out.println("The Year " + Year + " = is Leap Year ");
		if(Year%400==0) {
			System.out.println("The Year " + Year + " = is Century Year ");
		}else {
			System.out.println("The Year " + Year + " = is  Not Century Year");
		}
	}else {
		System.out.println("The Year " + Year + " = is Not Leap Year");
	}
}
}
