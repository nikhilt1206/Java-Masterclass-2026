package com.Collections.List;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IterationForArrayList {
    public static void main(String[] args){
        //In Generics, we will use all the non-primitive (wrapper classes)
        List<Integer> numberList = new ArrayList<>();
        numberList.add(10);
        numberList.add(20);
        numberList.add(30);
        numberList.add(40);
        System.out.println(numberList.size());
        //1st way - normal for loop
        for(int index=0;index<numberList.size();index++){
            System.out.println(numberList.get(index));
        }
        //2nd way - forEach
        for(Integer intData : numberList){
            System.out.println(intData);
        }
        //using iterator from iterable
        Iterator<Integer> numberListIterator = numberList.iterator();
        while(numberListIterator.hasNext()){
            System.out.println(numberListIterator.next());
        }
        //forEach() method - comes from iterable interface
        //forEach() method - uses lambda expressions - functional programming - used for List, not the iterator
        numberList.forEach(x -> System.out.println(x)); //code becomes concise

        //Method reference - :: - this will refer to a method
        numberList.forEach(System.out::println);

        //forEachRemaining comes from the iterator
        Iterator<Integer> numberListIterator1 = numberList.iterator();
        numberListIterator1.forEachRemaining(x->System.out.println(x));
        numberListIterator1.forEachRemaining(System.out::println);
    }
}
