package com.Collections.List;

import java.util.ArrayList;
import java.util.List;

public class ContactManager {
    private List<Contact> contactList;

    public ContactManager() {
        contactList = new ArrayList<Contact>();
    }

    public void addContact(Contact contactToAdd){
        if(contactList.add(contactToAdd)){
            System.out.println("Contact added Successfully!!");
        }
        else{
            System.err.println("Oops Something went wrong!!");
        }
    }

    public void showAllContacts(){
        for(Contact data : contactList){
            System.out.println(data.getName()+"\t"+data.getContactNumber());
        }
    }

    public void searchContact(String nameOrContactNumber){
        int contactFoundIndex=-1;
        Contact contact;
        for(int index=0;index<contactList.size();index++){
            contact=contactList.get(index);
            if(contact.getName().equalsIgnoreCase(nameOrContactNumber) || (contact.getContactNumber().equalsIgnoreCase(nameOrContactNumber))){
                contactFoundIndex=index;
                break;
            }
        }
        if(contactFoundIndex==-1){
            System.err.println("Contact not found!!");
        }
        else{
            contact = contactList.get(contactFoundIndex);
            System.out.println(contact);
        }
    }

    public void updateContact(String nameOrContactNumber, Contact updatedContactInfo){
        int contactFoundIndex=-1;
        Contact contact;
        for(int index=0;index<contactList.size();index++){
            contact=contactList.get(index);
            if(contact.getName().equalsIgnoreCase(nameOrContactNumber) || (contact.getContactNumber().equalsIgnoreCase(nameOrContactNumber))){
                contactFoundIndex=index;
                break;
            }
        }
        if(contactFoundIndex==-1){
            System.err.println("Contact not found!!");
        }
        else{
            contactList.set(contactFoundIndex,updatedContactInfo);
            System.out.println("Contact added successfully.!!");

        }
    }

    public void removeContact(String nameOrContactNumber){
        int contactFoundIndex=-1;
        Contact contact;
        for(int index=0;index<contactList.size();index++){
            contact=contactList.get(index);
            if(contact.getName().equalsIgnoreCase(nameOrContactNumber) || (contact.getContactNumber().equalsIgnoreCase(nameOrContactNumber))){
                contactFoundIndex=index;
                break;
            }
        }
        if(contactFoundIndex==-1){
            System.err.println("Contact not found!!");
        }
        else{
            contactList.remove(contactFoundIndex);
            System.out.println("Contact Deleted successfully.!!");

        }
    }
}
