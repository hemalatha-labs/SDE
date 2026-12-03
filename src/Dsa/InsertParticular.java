package Dsa;

public class InsertParticular {
	public static void main(String[] args) {
		int[] arr = {10, 20, 30, 40, 50};
		int position = 2;
		int value = 25;
		int[] newArr=new int[arr.length+1];
		for(int i=0;i <position;i++) {
			newArr[i]=arr[i];
			
		}
		newArr[2]=value;
		for(int j=position+1;j<newArr.length;j++) {
			newArr[j]=arr[j-1];
			
		}
		for (int k:newArr) {
			System.out.print(k+" ");
		}
	}

}
