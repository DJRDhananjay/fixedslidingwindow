import java.util.*;
public class Main
{
	public static void main(String[] args) {
	int arr[]={1,2,3,7,9,1,6,2,4};
	int k=3;
	int windowsum=0;
	int maxsum=0;
	for(int i=0;i<k;i++){
	    windowsum+=arr[i];}
	    maxsum=windowsum;
	
	for(int i=k;i<arr.length;i++){
	    windowsum=windowsum+arr[i]-arr[i-k];
	    
	maxsum=Math.max(maxsum,windowsum);
	}
	System.out.print(maxsum);
		}
}
