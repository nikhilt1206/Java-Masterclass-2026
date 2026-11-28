package com.Collections.List;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ListDemo {
    public static void main(String[] args){
        //introduced in Java 1.5 - Iterable interface
        //What is purpose of Iterable interface?
        //3 Methods will be present - iterator(), forEach(), spliterator()
        //Parent Reference and Child Object - add() method of the ArrayList class will be called - method overriding
        List al = new ArrayList();
        //order in which data is stored is maintained
        //Heterogeneous data can be stored
        al.add(10); //0
        al.add(20); //1
        al.add(30); //2
        al.add(10); //3
        al.add("Nikhil");
        al.add(null);
        al.add(10.4);
        al.add(true);
        System.out.println(al);
        System.out.println(al.size());
        System.out.println(al.get(0));
        //int x = al.get(0); - type mismatch conversion
        //10 will be returned which is not an integer value, it's object
        //explicitly has to do type casting
        int x = (Integer)al.get(0);
        System.out.println("x: "+x);
        //Inorder to make sure we need not have to do explicit type casting + type safe - we have to use Generics
    }
}
