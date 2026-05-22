package psudo.com;

public class SecontLargest {

	public static void main(String[] args) {
		int a[] = {4,9,2,7,1,6,5};
		int l1 = 0;
		int l2 = 0;
		for(int i=0; i<a.length; i++) {
			if(l1<a[i]) {
				l2 = l1;
				l1 = a[i];
			}
			else if(a[i]>l2 && a[i]!=l1) {
				l2 = a[i];
			}
		}
		System.out.println("First largest number is : "+l1);
		System.out.println("Second largest number is : "+l2);
	}

}
