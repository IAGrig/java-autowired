package ru.ilia;

import java.lang.reflect.Field;

public class Injector {

    public static void autowire(Object object) throws Exception {
        Field[] fields = object.getClass().getDeclaredFields();

        for (Field field : fields) {
            if (field.isAnnotationPresent(Autowired.class)) {
                boolean accessible = field.isAccessible();
                field.setAccessible(true);

                Object fieldInstance = field.getType().getDeclaredConstructor().newInstance();

                field.set(object, fieldInstance);
                field.setAccessible(accessible);
            }
        }
    }
}