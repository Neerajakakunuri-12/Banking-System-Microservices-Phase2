interface A {
    void display1();

    default void display2() {
        System.out.println("Display2 from Interface A");
    }

    static void display3() {
        System.out.println("Static Display3 from A");
    }
}

interface B {
    void display1();


    default void display2() {
        System.out.println("Display2 from Interface B");
    }

    static void display3() {
        System.out.println("Static Display3 from B");
    }
}

public class Test implements A, B {

    @Override
    public void display1() {
        System.out.println("Implemented Display1");
    }

    @Override
    public void display2() {
        A.super.display2();

    }

    public static void main(String[] args) {
        Test obj = new Test();

        obj.display1();
        obj.display2();
        A.display3();
        B.display3();
    }
}