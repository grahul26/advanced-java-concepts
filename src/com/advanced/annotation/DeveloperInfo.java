package com.advanced.annotation;


class Person {

    public void display() {

        System.out.println("Person Information");

    }

}


@Developer(name = "Rahul")
public class DeveloperInfo extends Person {

    @Override
    public void display() {

        System.out.println("Developer Information");

    }

    @Deprecated
    public void oldMethod() {

        System.out.println("This method is deprecated.");

    }

    @SuppressWarnings("deprecation")
    public void callMethod() {

        oldMethod();

    }

}
