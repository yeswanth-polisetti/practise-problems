package psudo.com;

public class SumNumStr {

	public static void main(String[] args) {
		String s1 = "hello2hi3";
		int sum = 0;
		for(int i=0; i<s1.length(); i++) {
			if(Character.isDigit(s1.charAt(i))) {
				int n = Integer.parseInt(String.valueOf(s1.charAt(i)));
				sum = sum+n;
			}
		}
		System.out.println(sum);

	}

}
