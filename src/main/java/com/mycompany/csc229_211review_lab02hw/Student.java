package com.mycompany.csc229_211review_lab02hw;

/**
 *
 * @author MoaathAlrajab
 */
public class Student extends Person {
    //variable for gpa
    private int gpa;

    // constructor for student class
    public Student(String name, short age,int gpa) {
        super (name, age);
        this.setName(name);
        this.setAge(age);
        this.gpa = gpa;

    }
    // setter and getter for gpa
    public void setGpa(int gpa) {
        this.gpa = gpa;
    }
    public int getGpa(){
        return gpa;
    }
// the below is the methods from the parent file that need to be added to the child
    public String getAddress() {
        return null;
    }

    public void setAddress(String address) {
    }
    // toString to print out the values of student
    @Override
    public String toString() {
        return "student{name = '" + getName() + '\'' + ", age = " + getAge() +", gpa = " + getGpa() + '}';
    }

    /* ToDo 1: Make this class a child of Person : To do so i simply made student extend person and
        implemented the two abstract methods in person in the student class */
	
	// ToDo 2: Fix the resulting errors : No major errors showed up i simply had to finish writing code for existing variables
	
	// ToDo 3: Add a field for GPA and create setter and getter : I added Gpa to the constructor as well as making the setter and getter
	
	// ToDo 4: Add comments to your code : ok

}