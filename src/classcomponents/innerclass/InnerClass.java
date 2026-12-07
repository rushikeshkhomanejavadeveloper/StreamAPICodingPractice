package classcomponents.innerclass;

public class InnerClass {
    InnerClass()
    {

        System.out.println("Inner Class");
    }
    class Inner{

        Inner(){
            System.out.println("Inner ");

        }

    }

    public static void main(String[] args) {
        InnerClass.Inner inner=new InnerClass().new Inner();
    }
}
