package Lesson9.FirstTask;

public class Cloth {
    String color;
    Size size;

    public Cloth() {

    }

    public Cloth(String color, Size size) {
        this.color = color;
        this.size = size;
    }

    public static void main(String[] args) {
        var cloth1 = new Cloth("Red", Size.S);

        var cloth2 = new Cloth("Blue", Size.M);

        var cloth3 = new Cloth("Black", Size.XL);

        System.out.println("Color: "+ cloth1.color + ", Size: " + cloth1.size);
        System.out.println("Color: " + cloth2.color + ", Size: " + cloth2.size);
        System.out.println("Color: " + cloth3.color + ", Size: " + cloth3.size);
    }
}
