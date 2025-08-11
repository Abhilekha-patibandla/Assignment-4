package Assignment_4;
import java.util.*;
public class SortStringArray {

	public static void main(String[] args) {
		String[] arr= {"apple","pen","ball","yak"};
        Arrays.sort(arr);
        System.out.println("sorted string array:");
        for(int i=0;i<arr.length;i++) {
        	System.out.print(arr[i]+" ");
        }
        System.out.println();
	}

}
