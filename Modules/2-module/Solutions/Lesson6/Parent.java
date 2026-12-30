package Lesson6;

public class Parent {
    int x = 6;
    int innerX = 125;
    static int y = 7;
    static int nestedY = 87;

    class Inner {
        void show() {
            System.out.println("x = " + x);
            class AnotherInner {
                void innerShow() {
                    System.out.println("innerX = " + innerX);
                }
            }

            // Creating an object of the local inner class
            AnotherInner anotherInner = new AnotherInner();
            anotherInner.innerShow();
        }
    }

    static class Nested {
        void show() {
            System.out.println("y = " + y);

            class AnotherNested {
                void nestedShow() {
                    System.out.println("nestedY = " + nestedY);
                }
            }

            // Creating an object of the local inner class
            AnotherNested anotherNested = new AnotherNested();
            anotherNested.nestedShow();
        } // accesses outer static field only
    }

    public static void main(String[] args) {
        // Creating an object of the non-static inner class
        Parent parent = new Parent();
        Parent.Inner inner = parent.new Inner();
        inner.show();

        // Creating an object of the static nested class
        Parent.Nested nested = new Parent.Nested();
        nested.show();
    }
}
