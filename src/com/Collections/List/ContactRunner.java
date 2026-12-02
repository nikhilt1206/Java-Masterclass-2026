package com.Collections.List;

import java.util.ArrayList;

public class ContactRunner {
    public static void main(String[] args){
        Contact contactOne = new Contact("Nikhil","9786234543");
        Contact contactTwo = new Contact("Rola","9786234323");
        Contact contactThree = new Contact("Simmi","9736234523");
        //We need more than one contact
        ArrayList<Contact> al = new ArrayList<>();
        al.add(contactOne);
        al.add(contactTwo);
        al.add(contactThree);
        al.add(new Contact("Hemant","9876123478"));
        al.forEach(System.out::println);

        //Update contact in the ArrayList - search if the contact is present or not ?
        int contactIndex=-1;
        for(int index=0;index<al.size();index++){
            Contact result = al.get(index);
            if(result.getName().equalsIgnoreCase("Rola")){
                contactIndex=index;
                break;
            }
        }
        System.out.println("Contact Found at : "+contactIndex);
        if(contactIndex!=-1){ //if contact is found and we want to update it
            al.set(contactIndex,new Contact("Rola","9454730223"));
        }
        al.forEach(System.out::println);

        //Remove contact from the ArrayList
        int contactToRemoveIndex=-1;
        for(int index=0;index<al.size();index++){
            Contact result = al.get(index);
            if(result.getName().equalsIgnoreCase("Rola")){
                contactToRemoveIndex=index;
                break;
            }
        }
        System.out.println("Contact Found at : "+contactToRemoveIndex);
        if(contactToRemoveIndex!=-1){ //if contact is found and we want to update it
            al.remove(contactToRemoveIndex);
        }
        al.forEach(System.out::println);
    }
}
