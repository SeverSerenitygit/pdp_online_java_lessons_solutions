package Lesson10.Final.model;

import java.util.UUID;

public abstract class GenericClass implements BaseClass {
    /**
     * unique identifier given to each object in User, Teacher, Question, Answer
     */
    protected UUID id;

    public GenericClass() {
        id = UUID.randomUUID();
    }
}
