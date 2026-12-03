package Dsa;

public class RandomDel {

	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int position = 2;
		int[] newArr=new int[arr.length-1];
		for (int i=0;i<position;i++) {
			newArr[i]=arr[i];
		}
		for (int j=position;j<newArr.length;j++) {
			newArr[j]=arr[j+1];
		}
		for (int k:newArr) {
			System.out.print(k+" ");
		}

	}

}
