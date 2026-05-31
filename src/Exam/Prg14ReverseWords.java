package Exam;

public class Prg14ReverseWords {

	public static void main(String[] args) {

		String str ="Java Code";
		String reversed = "";
		String[] Words = str.split(" ");
		
		
		for(int i = 0 ; i< Words.length ; i++)
		{
		System.out.print(Words[i]+" ");
	    }
		
		System.out.println();
		
		for(int i=Words.length-1;i>=0;i--) {
            reversed = reversed + Words[i] + " ";
			
		}
        System.out.println("Reversed words: "+reversed);
	}

}
