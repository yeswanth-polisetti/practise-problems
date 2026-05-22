package psudo.com;

public class BinarySearch {
	    static int pos = -1;
	    public static boolean search(int a[], int n){
	        int l = 0;
	        int u = a.length-1;
	        while(l<=u){
	            int mid = (l+u)/2;
	            if(a[mid]==n){
	                pos = mid;
	                return true;
	            }
	            else{
	                if(a[mid]<n){
	                    l = mid+1;
	                }
	                else{
	                    u = mid-1;
	                }
	            }
	            
	        }
	        return false;
	    }
	    public static void main(String[] args) {
	        int arr[] = {2,5,7,9,11,14,25,32,45,66,73};
	        int x = 11;
	        if (search(arr,x)){
	            System.out.println("Position is : "+(pos+1));
	        }
	        else{
	            System.out.println("Not Found...");
	        }
	        
	    }
	}