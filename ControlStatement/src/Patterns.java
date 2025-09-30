
public class Patterns {

	public static void main(String[] args) {
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=5;j++) {
//			System.out.print("* ");
//		}
//		System.out.println();
		
//		char ch='A';
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=5;j++) {
//			System.out.print(ch+" ");
//			ch++;
//		}
//		System.out.println();
		
//		char ch='A';
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=i;j++) {
//			System.out.print(ch+" ");
//			ch++;
//		}
//		System.out.println();
		
		
//		for(int i=1;i<=5;i++) {
//			char ch='A';
//			for(int j=1;j<=i;j++) {
//			System.out.print(ch+" ");
//			ch++;
//		}
//		System.out.println();
		
//		int ch=1;
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=i;j++) {
//			System.out.print(ch+" ");
//		}
//		System.out.println();
//		ch++;
		
		
//		for(int i=1;i<=5;i++) {
//			for(int j=i;j<=5;j++) {
//			System.out.print("  ");
//		}
//		for(int j=1;j<=i;j++) {
//		System.out.print("* ");
//	}
//		System.out.println();
//	}
		
//		for(int i=1;i<=5;i++) {
//			char ch='A';
//			for(int j=1;j<=i;j++) {
//			System.out.print(ch+" ");
//			ch++;
//		}
//		System.out.println();
		
//		int ch=1;
//		for(int i=1;i<=5;i++) {
//			for(int j=1;j<=i;j++) {
//			System.out.print(ch+" ");
//			}
//		System.out.println();
//		ch++;
//}
		
		boolean val=true;
		for(int i=1;i<=5;i++) {
			for(int j=1;j<=5;j++) {
				System.out.print(val?"1 ":"0 ");
				val=!val;
			}
			System.out.println();
		}
		}
	}
