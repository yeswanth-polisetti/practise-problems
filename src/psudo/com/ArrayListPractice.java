package psudo.com;

import java.util.*;

public class ArrayListPractice {

	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the value of m : ");
		int m = sc.nextInt();
		System.out.println("Enter the value of n : ");
		int n = sc.nextInt();
		for(int i=m; i<=n; i++) {
			int a = i;
			int count = 0;
			for(int j=1; j<=a; j++) {
				if(a%j==0) {
					count++;
				}
			}
			if(count==2) {
				al.add(a);
			}
		}
		System.out.println(al);
	}

}
