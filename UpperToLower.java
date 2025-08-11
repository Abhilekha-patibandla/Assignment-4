package Assignment_4;

public class UpperToLower {

	public static void main(String[] args) {
		String str="AbhiLekha";
		String res=" ";
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(Character.isUpperCase(ch)) {
			  res+=Character.toLowerCase(ch);
			}
			else{
				res+=Character.toUpperCase(ch);
			}
		}
		System.out.println(res);
	}

}
