package Lesson2;

public class Rectangle {
    private int width;
    private int heigh;
    private int result;


    public Rectangle() {

    }

    public Rectangle(int width, int heigh) {
        setWidth(width);
        setHeigh(heigh);
    }

    public int getHeigh() {
        return heigh;
    }

    public void setHeigh(int heigh) {
        if (heigh > 0) {
            this.heigh = heigh;
        } else {
            System.out.println("Please enter number higher than 0");
        }
    }

    public void getResult() {
        System.out.println("%s * %s = %s".formatted(width, heigh, result));
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Please enter number higher than 0");
        }
    }

    public void calculate() {
        result = width * heigh;
    }

    public static void main(String[] args) {
        Rectangle firstRectangle = new Rectangle();
        firstRectangle.setHeigh(6);
        firstRectangle.setWidth(-1);
        firstRectangle.calculate();
        firstRectangle.getResult();
    }
}
