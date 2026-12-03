package Dsa;
import java.lang.reflect.Array;
import java.util.Arrays;
public class UpdateAnArr {
	public static void main(String[] args) {
		int[] Arr = {10,20,30,40,50};
		Arr[2]=100;
		System.out.println(Arrays.toString(Arr));
	}
}