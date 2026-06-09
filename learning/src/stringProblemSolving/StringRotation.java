package stringProblemSolving;

public class StringRotation {
public static void main(String[] args) {
	String s="Surekha";
	String res="";
	int k=2;
	int n=s.length();
	       res=s.substring(k)+s.substring(0,k);//left rotation
		//res=s.substring(n-k)+s.substring(0,n-k);//right rotation
		System.out.println(res);
	
}
}
