package classcomponents;



public class Student {

    static int a=10;
    int b=10;
    public Student(){
        System.out.println("constructor");
    }
    {
        System.out.println("instance block");
    }
    public static void main(String[] args)
    {
        Student s=new Student();
        System.out.println(s.b);
        System.out.println(Student.a);
        System.out.println(s.toString());

    }

}
