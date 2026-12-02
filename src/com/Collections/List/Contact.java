package com.Collections.List;
//POJO Class - to do the mapping for converting x format (json, xml) to Java Object
public class Contact {
    private String name;
    private String contactNumber;

    public Contact(String name, String contactNumber) {
        setName(name);
        setContactNumber(contactNumber);
        //this.name = name;
        //this.contactNumber = contactNumber;
    }

    public String getName() {
        return name;
    }

    private boolean validateName(String name){
        if(name==null || name.isEmpty()){
            throw new IllegalArgumentException("Contact name cannot be null or Empty!!");
        }
        else{
            return true;
        }
    }

    public void setName(String name) {
        if(validateName(name)){
            this.name = name;
        }
    }

    public String getContactNumber() {
        return contactNumber;
    }

    private boolean validateContactNumber(String contactNumber){
        if(contactNumber==null || contactNumber.isEmpty() ||contactNumber.length()!=10 ||
                !contactNumber.matches("\\d{10}")){
            throw new IllegalArgumentException("Contact number cannot be null or Empty and should be of 10 digits!!");
        }
        else{
            return true;
        }
    }

    public void setContactNumber(String contactNumber) {
        if(validateContactNumber(contactNumber)){
            this.contactNumber = contactNumber;
        }
    }

    @Override
    public String toString() {
        return "Contact{" +
                "name='" + name + '\'' +
                ", contactNumber='" + contactNumber + '\'' +
                '}';
    }
}
