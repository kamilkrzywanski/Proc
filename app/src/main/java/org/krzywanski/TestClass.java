package org.krzywanski;

import pl.example.annotation.Hello;

@Hello("Maven 💣")
public class TestClass {
    public static void main(String[] args) {
        System.out.println("Runtime");
    }
}
