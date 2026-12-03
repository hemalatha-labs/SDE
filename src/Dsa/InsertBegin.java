package Dsa;

public class InsertBegin {
	public static void main(String[] args) {
		int[] arr = {20, 30, 40, 50};
		int newVal=10;
		int[] NewArr= new int[arr.length+1];
		NewArr[0]=newVal;
		for(int i = 1;i<NewArr.length;i++) {
			NewArr[i]=arr[i-1];
		}
		for(int j: NewArr) {
			System.out.print(j+" ");
		}
	}
}