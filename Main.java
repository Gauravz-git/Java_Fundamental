/*

Student Class
-Create a Student class with private fields: name, rollNumber, marks
-Provide getters and setters
-Add validation: marks should be between 0 and 100 

*/

class Student {

    private String Name;
    private int rollNumber;
    private int marks;

    //getter and setter for (Name)
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    //getter and setter for (rollNumber)
    public int getrollNumber() {
        return rollNumber;
    }

    public void setrollNumber(int rollno) {
        this.rollNumber = rollno;
    }

    //getter and setter for (marks)
    public int getmarks() {
        return marks;
    }

    public void setmarks(int Marks) {
        if (Marks >= 0 && Marks <= 100) {
            this.marks = Marks;
        } else {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
        }
    }
}


//Method Call
public class Main {
    public static void main(String[] args) {
        Student obj1 = new Student();
        obj1.setName("Gaurav");
        obj1.setrollNumber(21);
        obj1.setmarks(101);

        System.out.println(obj1.getName());
        System.out.println(obj1.getrollNumber());
        System.out.println(obj1.getmarks());
    }
}


