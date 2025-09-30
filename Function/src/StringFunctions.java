
public class StringFunctions {

	public static void main(String[] args) {
		String str="Welcome";
		System.out.println("String length :- "+str.length());
		System.out.println("String to Upper :- "+str.toUpperCase());
		System.out.println("String to LowerCase :- "+str.toLowerCase());
		System.out.println("Character at 3 position :- "+str.charAt(3));
		System.out.println("str concatinated with Rohan :- "+str.concat(" Rohan"));
		System.out.println("Substring                     :- "+str.substring(2,5));
		System.out.println("index of c :- "+str.indexOf("c"));
		System.out.println("Starts With :- "+str.startsWith("W"));
		System.out.println("Ends With :- "+str.endsWith("e"));
	}

}
