package psudo.com;

import java.util.Arrays;

public class PlusOneArray {
	
	public static void main(String[] args) {
		int a[] = {2,5,9};
		System.out.println(Arrays.toString(plusOne(a)));

	}
	public static int[] plusOne(int a[]) {
		for(int i=a.length-1; i>=0; i--) {
			if(a[i]<9) {
				a[i]++;
				return a;
			}
			a[i] = 0;
		}
		int res[] = new int[a.length+1];
		res[0] = 1;
		return res;
		
	}

}
