/*
Write a Java program to print the following pattern:

1
0 1
1 0 1
0 1 0 1
1 0 1 0 1
0 1 0 1 0 1

*/
public class JAVA_TEST_0003 {
	 public static void main(String[] args) {
	        binaryPattern(6);
	    }

	    public static void binaryPattern(int rows) {
	        StringBuilder output = new StringBuilder();

	        for (int i = 1; i <= rows; i++) {
	            for (int j = 1; j <= i; j++) {
	                
	                if ((i + j) % 2 == 0) {
	                    output.append("1 ");
	                } else {
	                    output.append("0 ");
	                }
	            }
	            output.append("\n");
	        }

	        System.out.print(output.toString());
	    }
}
