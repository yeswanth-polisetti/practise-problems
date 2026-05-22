package psudo.com;

import java.util.Scanner;

public class SequenceLetters {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a word");
		String s = sc.nextLine();
		char a[] = s.toCharArray();
		
		for(int i=0; i<a.length; i++) {
			int c = 1;
			if(a[i] == '*')continue;
			
			for(int j=i+1; j<a.length; j++) {
				
				
				if(a[i]==a[j]) {
					c++;
					a[j] = '*';
				}
				
			}
			if(a[i]==' ') {
				System.out.println("<Space>"+ " = "+ c);
			}
			else {
				System.out.println(a[i]+ " = "+ c);
			}
		}

	}

}
