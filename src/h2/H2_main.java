package h2;
import java.util.Arrays;
public class H2_main {

	public static void main(String[] args) {
		int [] a = {1,2,3,4,5,6};
		int [] b = {1,2,3,4,5,6};
		System.out.println(compareArrays(a,b));
	}
	public static boolean compareArrays(int [] a, int [] b) {
		if (Arrays.equals(a,b)== true) {
			return true;
		}
		return false;
	}
}
