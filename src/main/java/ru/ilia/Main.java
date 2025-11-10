package ru.ilia;

public class Main {
    public static void main(String[] args) throws Exception {
        Container container = new Container();

        System.out.println("Entity before wiring: " + container.getEntity());
        System.out.println("NoAnnotationEntity before wiring: " + container.getNoAnnotationEntity());

        Injector.autowire(container);

        System.out.println("Entity after wiring: " + container.getEntity());
        System.out.println("NoAnnotationEntity after wiring: " + container.getNoAnnotationEntity());
    }
}