package Dsa;

import java.util.Arrays;

public class InsertEnd {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40};
		int value = 50;
		int[] newArr=new int[arr.length+1];
		for (int i=0;i<arr.length;i++) {
			newArr[i]=arr[i];
		}
		newArr[arr.length]=value;
		System.out.print(Arrays.toString(newArr)+" ");
	}

}
