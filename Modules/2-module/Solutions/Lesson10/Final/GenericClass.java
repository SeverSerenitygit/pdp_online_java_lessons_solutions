package Lesson10.Final;

import java.util.UUID;

public abstract class GenericClass implements BaseClass{
    protected UUID id;

    public GenericClass() {
        id = UUID.randomUUID();
    }
}
