package psudo.com;
import java.util.*;
public class Conversion {
	public static void main(String args[]){
//		String s1 = "100";
//		String s2 = "100";
//		System.out.println(s1+s2);
//		int a1 = Integer.parseInt(s1);
//		int a2 = Integer.parseInt(s1);
//		System.out.println(a1+a2);
		Scanner sc = new Scanner(System.in);
		
		char ch = sc.next().charAt(0);
		System.out.println(Character.isDigit(ch));
		System.out.println("Enter a decimal number");
		double num = sc.nextDouble();
		String num1 = String.valueOf(num);
		int index = num1.indexOf('.');
		System.out.println(index);
		String res = "";
		for(int i=0; i<num1.length(); i++) {
			if(num1.charAt(i)!='.') {
				res = num1.charAt(i)+res;
			}
		}
		System.out.println(res);
		String result = "";
		for(int i=0; i<res.length(); i++) {
			
			if(i==index) {
				result  = result+'.';
			}
			result = result+res.charAt(i);
		}
		System.out.println(result);
	}
	
	
}
