
public class PreIncrement {

	public static void main(String[] args) {
		// Post Decrement operator(--);
		
//		int i=7;
//		int j=2;
//		int k=4;
//		int res=++i-j+i+i++ +j + ++j -k + ++k;
//		System.out.println(i+" "+j+" "+k+" "+res);
		
//		pre decrement operator(--)		
//		int i=2;
//		int j=9;
//		int k=4;
//		int res=i+j+k+ --i + --j + --k + i++ -j;
//		System.out.println(i+" "+j+" "+k+" "+res);
		
		int i=9;
		int j=1;
		int k=++i + j++ - --i + j-- - i +j + ++i;
		System.out.println(i+" "+j+" "+k+" ");

	}

}
