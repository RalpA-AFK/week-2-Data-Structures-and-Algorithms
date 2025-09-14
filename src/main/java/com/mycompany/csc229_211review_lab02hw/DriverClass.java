package com.mycompany.csc229_211review_lab02hw;
import java.util.Scanner;
/**
 *
 * @author MoaathAlrajab
 */
public class DriverClass {
	
	public static void main(String[] args) {
		/* ToDo 5: Fix the error: student was not recognizing the integer as short do i put the parenthesis and the
		    problem was fixed I also added gpa to it as that is one of the parameters of the student constructor */
		
		// ToDo 6: Fix the constructor of Student class: already done while i was implementing the code for GPA
		
		// ToDo 7: Add a toString method for Student class: I made a to string that shows all 3 important variables

        // creation of the student object
        Student std1= new Student("James", (short) 20,3);

        Scanner scnr = new Scanner(System.in);
        System.out.println("As an integer enter Student GPA: ");
        // taking user input to change gpa value
        int gpaInput = scnr.nextInt();
        std1.setGpa(gpaInput);




		/* ToDo 8: Set the gpa of the student using the scanner and user input and then print the output. : I simply imported
		*   scanner as it was not done yet and I made the scanner into scnr and used it to define a variable called gpaInput
		* I then used gpaInput with the setGpa method to change the value of int gpa */
		
		System.out.println(std1);
		
		// ToDo 9: add comments and explain your code : 0k
		
		// ToDo 10: submit using a pull request. : im going to make a remote to my repository and upload it as well just to be sure
	}

}