
public class PostDecrement {

	public static void main(String[] args) {
		// Post Decrement operator(--);
		
		int i=10;
		int j=8;
		int k=j+i-- + j++ +i-- +i++ -j--;
		System.out.println(i+" "+j+" "+k+" ");

	}

}
