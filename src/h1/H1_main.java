package h1;

public class H1_main {
	public static void main(String[] args) {
		int []a={1,2,3,4,5};
		int []b={5,4,3,2,1};
		System.out.println(isMirrorArray(a, b));
	}
	public static boolean isMirrorArray(int [] a, int [] b) {
		int correct = 0;
		if (a.length!=b.length) {
			return false;
		}
		for(int i = 0, j = a.length-1; i < a.length; i++ ,j--) {
				if(a[i]==b[j]) { 
				 correct ++;
				}
				else {
					return false;
				}
			if (correct== a.length)
				return true;
			}
			return false;
		}
}
