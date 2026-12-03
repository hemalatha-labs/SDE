package Dsa;

import java.util.Arrays;

public class delFirst {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int[] newArr=new int[arr.length-1];
		for (int i=1;i<arr.length;i++) {
			newArr[i-1]=arr[i];
		}
		for (int j:newArr) {
			System.out.print(j+" ");
		}
	}

}
