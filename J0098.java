/**
 * Student
 */
class Student{
    private String name;
    private double marks ;

    public void setName(String nameOfStudent){
        name = nameOfStudent;
    }

    public void setMarks(double marksOfStudent){
        if (marksOfStudent < 0 || marksOfStudent > 100) {
            System.out.println("Invalid marks.");
        } else {
            marks = marksOfStudent;
        }
    }

    public void show(){
        System.out.println("Name : " + name);
        System.out.println("Marks is : " + marks);
    }

}
public class J0098 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();
        Student s3 = new Student();


        s1.setName("Riya");
        s1.setMarks(85);
        s1.show();

        s2.setName("Priya");
        s2.setMarks(-10);
        s2.show();

        s3.setName("kriya");
        s3.setMarks(150);
        s3.show();

        
    }
}