
public class Sample {
	public void show() {
		System.out.println("I an in Function");
	}
	void add() {
		int a=30,b=40;
		int res=a+b;
		System.out.println("Addition is :- "+res);
	}
	void fibbonacci() {
		int f0=0,f1=1,f2,cnt=3;
		System.out.print(f0+" "+f1+" ");
		for(;cnt<=10;cnt++) {
			f2=f0+f1;
			System.out.print(f2+" ");
			f0=f1;
			f1=f2;
		}
	}

	public static void main(String[] args) {
		Sample obj=new Sample();
//		obj.show();
//		obj.add();
		obj.fibbonacci();
		
	}

}
