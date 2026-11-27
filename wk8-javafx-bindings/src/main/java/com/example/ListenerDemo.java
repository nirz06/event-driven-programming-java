package com.example;

public class ListenerDemo {
    public static void main(String[] args) {
        Person person = new Person();

        person.nameProperty().addListener(observable ->
                System.out.println("Invalidation: name became invalid"));

        person.nameProperty().addListener((observable, oldValue, newValue) ->
                System.out.println("Change: " + oldValue + " -> " + newValue));

        person.setName("Alice");
        person.setName("Bob");
        person.setName("Bob");
    }
}
