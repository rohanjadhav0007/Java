import java.util.Scanner;
public class NumberPrint {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int i,cnt=0;
		System.out.print("Enter Number between 1 to 9  :- ");
		i=sc.nextInt();
		int res=i;		
		while(cnt<=8) {
			System.out.print(res+" ");
			cnt++;
			res=res*10+i;	
		}

	}

}
