package org.example;

/*
      - Encapsulation is the  hiding  of sensitive data from user to avoid interference with them
             -we archive it by declaring  instance variable as private.
             -then we access them by use of getters and setters.

        Encapsulation
        -> The binding of data (attributes/fields) and the methods that operate on that data
      into a single unit (a class), and keeping them safe from outside interference and misuse. It's
      about "data hiding" or "information hiding."

             benefit
        -Data Security: Protects data from unauthorized access. Data cannot be accessed from outside the class
        -Modularity: Makes classes self-contained and easier to reuse

*/

public class Person {
    private String name;
    private int age, height;

    public Person(String name, int age, int height){
        this.name=name;
        this.age=age;
        this.height=height;

    }

    public void  profile(){
        System.out.println("Am "+name+" of age "+age+" and my height is "+height+ "meters");
    }
    
    public static void main(String[] args) {
        Person person=new Person("Wandera Faustine",23,6);
        person.profile();
    }


    //Getter
    public String getName(){
        return name;
    }

    //Setter
    public void setName(){
        this.name=name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHeight(){
        return height;
    }
    public void setHeight(int height){
        this.height=height;
    }
}