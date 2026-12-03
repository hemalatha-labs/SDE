package Dsa;


public class SearchAnElement {
	public static void main(String[] args) {
		int[] Arr = {10,20,30,40,50};
		int target=30;
		int count=0;
		for (int i: Arr) {
			count=count+1;
			if (i==target) {
			System.out.println(count-1);
			break;
			}
		}
	}

}
