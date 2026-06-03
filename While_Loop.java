package loopsStatement;

public class While_Loop {

	public static void main(String[] args) {
		int count = 0;
		while(count < 5) {// while this condition is true, loop is executed.
			System.out.println(count);
			count++;
		}// output is 01234
		
		//depending on the condition, code in while might not be executed at all.
				
		count = 5;
		while(count < 5) {// condition is false. so, code in while is not executed.
			System.out.println(count);
			count++;
		}// nothing is printed to output.

	}

}
