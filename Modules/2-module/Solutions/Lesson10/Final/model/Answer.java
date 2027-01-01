package Lesson10.Final.model;

public record Answer(String text, boolean correct) implements Quiz {
    public void show() {
        System.out.println("""
                Option: %s
                Correct: %s
                """.formatted(text, correct));
    }
}
