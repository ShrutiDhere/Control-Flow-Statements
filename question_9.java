//write a program to check the type of triangle(Equilateral,Isosceles
// or scalene).

package ifelse_statement;

public class question_9 {
      public static void main(String[] args) {
		int side1=4;
		int side2=4;
		int side3=4;
	if(side1==side2 && side2==side3) {
	     System.out.println("Equilateral Traingle");//all 3 sides equal 
	}else if(side1==side2 || side2==side3 || side3==side1) {
	     System.out.println("Iscoceles Traingle");//any 2 sides equal
	}else if(side1!=side2 && side2!=side3 && side3!=side1) {
	     System.out.println("scalene Traingle");//all sides are different
	}else {
			System.out.println("Invalid Output");
		}
	}
}
