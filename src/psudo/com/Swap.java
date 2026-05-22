package psudo.com;
import java.util.Arrays;
import java.util.Scanner;
public class Swap {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int a[] = {3,5,2,8,1,7,6};
		System.out.println(Arrays.toString(a));
		int index = 0;
		for(int i=1; i<a.length; i++) {
			if(a[index]<a[i]) {
				int temp = a[index];
				a[index] = a[i];
				a[i] = temp;
				index++;
			}
			else {
				break;
			}
		}
		System.out.println(Arrays.toString(a));
	}

}
