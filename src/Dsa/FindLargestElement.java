package Dsa;

public class FindLargestElement {
	public static void main(String[] args) {
		int[] Arr = {10,20,30,40,50};
		int z=0;
		for(int i: Arr) {
			if (z<i) {
				z=i;
			}
		}
		System.out.println(z);
	}

}
