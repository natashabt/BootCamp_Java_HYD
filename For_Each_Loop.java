package loopsStatement;

public class For_Each_Loop {

	public static void main(String[] args) {
		
		String[] names = { "Java", "C", "C++", "Python", "Javascript" };
		
		System.out.println("Printing the content of the array names:\n");
		
		for(String name : names) {
			System.out.println(name);
		}

	}

}
