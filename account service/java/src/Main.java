//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws ClassNotFoundException {
        try {
            System.out.println("Loading Classes");
            Class<?> c = Class.forName("Student");

            Object myStudent = c.getDeclaredConstructor().newInstance();
        }catch (Exception e){
            e.printStackTrace();
        }

    }


}