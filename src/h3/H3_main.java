package h3;
import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		int [] a = {1,2,3,4,5,6};
		int [] b = {1,3,2,6,5,4};
		System.out.println(compareArraysVal(a,b));
	}
	public static boolean compareArraysVal(int [] a, int [] b) {
		int []c = a;
		int []d = b;
		Arrays.sort(c);
		Arrays.sort(d);
		if (Arrays.equals(c,d)== true) {
			return true;
		}
		return false;
	}

}
