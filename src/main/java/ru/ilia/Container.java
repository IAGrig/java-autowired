package ru.ilia;

public class Container {
    @Autowired
    private Entity entity;
    private Entity noAnnotationEntity;

    public Container() {
    }

    public Entity getEntity() {
        return entity;
    }

    public Entity getNoAnnotationEntity() {
        return noAnnotationEntity;
    }
}
