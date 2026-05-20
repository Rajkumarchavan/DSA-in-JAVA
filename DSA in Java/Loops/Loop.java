package Loops;
public class Loop {

        public void studentGrade(int marks) {
        String grade;
        if (marks>=90) {
        grade = "A";
        System.out.println("Marks are greater than or equal to 90");
        }
        else if (marks>=70){
            grade ="B";
            System.out.println("Marks are less than or equal to 70");
        }
        else if(marks>=50){
            
            grade="C";
            System.out.println("Marks are less than or equal to 50");
        }
        else if(marks>=35){
            grade="D";
            System.out.println("Marks are less than or equal to 35");
        }
        else{
            grade= "fail";
            System.out.println("Marks are less than 35");
        }
        System.out.println("Grade"+grade);
    }
}