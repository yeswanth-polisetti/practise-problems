package psudo.com;
import java.util.*;
public class RevDoubleWithOutPoint {

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter descimal value...");
        double n = sc.nextDouble();
        String s = String.valueOf(n); 
        int index = 0;
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='.'){
                index = i;
            }
        }
        boolean t = true;
        String rev = "";
        for(int i=s.length()-1; i>=0; i--){
            if(t == true && s.charAt(i)=='0'){
                t = false;
                continue;
            }
            if(s.charAt(i)!='.'){
                rev = rev+s.charAt(i);
            }
        }
        String res = "";
        for(int i=0; i<rev.length(); i++){
            if(index==i){
                res = res+'.';
            }
            res = res+rev.charAt(i);
        }
        System.out.println(res);
        
        
//        method 2 :
        double d = sc.nextDouble();
        String s1 = Double.toString(d);
        int count = s1.indexOf('.');
        String reverse = "";
        for(int i=s1.length()-1; i>=0; i--) {
        	if(s1.charAt(i)!='.') { 
        		rev += s1.charAt(i);
        		
        	}
        }
        String result = "";
        for(int i=0; i<reverse.length(); i++) {
        	if(i==count) {
        		result = result+'.';
        	}
        	result += reverse.charAt(i);
        }
        double d2 = Double.parseDouble(reverse);
        		
	}

}
