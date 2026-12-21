import java.sql.Date;

public class Main{
    public static void main(String[] args){
        System.out.println("This is java program");
        System.out.println("output from java program");
        System.out.println("Current date is: " + new Date(System.currentTimeMillis()));
        System.out.println("Hello Krishna");
        System.out.println("Added one more file");
        System.out.println("Hello Mohan");
        Student student = new Student();
        student.sayHello();
    }
}