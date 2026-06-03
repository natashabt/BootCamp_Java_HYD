package loopsStatement;

public class For_Each_Loop_Question {

	public static void main(String[] args) {
		int num[] = {2, 4, 1, 8, 0};
		
		for(int i=0; i < num.length; i++ ) {
			for(int j = i+1; j<num.length; j++) {
				if(num[i] > num[j]) {
					int temp = num[i];
					num[i] = num[j];
					num[j]= temp;
				}
			}
		}
		System.out.println("Ascending order: ");
		for(int number : num) {
			System.out.println(number);
		}
		
		for(int i = 0; i < num.length; i++) {
			for(int j = i + 1; j < num.length; j++) {
				if(num[i] < num[j]) {
					int temp = num[i];
					num[i] = num[j];
					num[j] = temp;
				}
			}
		}
		System.out.println("\nDescending order: ");
		for(int number : num) {
			System.out.println(number);
		}

	}

}
