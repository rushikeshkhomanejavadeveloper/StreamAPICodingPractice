package expetions;

public class ExceptionHandling {
    public static void main(String[] args) {
        try {
            String name=null;
            System.out.println(name.length());
        }catch (Exception ex){
            System.out.println(ex.getMessage());
        }




    }
}
