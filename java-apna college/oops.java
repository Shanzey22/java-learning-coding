
/* 
public class pen {
    String color;
    String type;   //ballpoint ;gel

    public void write(){
        System.out.println("writing something");
    }
}
*/

/* 
interface Animal{
    int eyes=2;
    void walk();
    
}

interface Herbivore{

}

class Horse implements Animal,Herbivore{
    public void walk(){
    System.out.println("walks on 4 legs");
}
}
/* 
abstract class Animal{
   abstract  void walk();
public void eat(){
    System.out.println("Animal eat");
}
    
}
class Horse extends Animal{
    public void walk(){
        System.out.println("Walks on 4 legs");
    }
}
class Chicken extends Animal{
    public void walk(){
        System.out.println("Walks on 2 legs");
    }
}


public class oops{
    public static void main(String args[]){
        Horse horse=new Horse();
        horse.walk();
    }
}
/* 
public class oops{
    String color;
    String type;   //ballpoint ;gel

    public void write(){
        System.out.println("writing something");
    }
}
    
public class oop{
    public static void main(String[] args) {

        Horse horse=new Horse();
        oop oops1=new oop();
        oops1.color="blue";
        oops1.type="gel";

        oops1.write();
        
    }
}
    */


    class Student{
        String name;
        static String school;
    }

    public static void changeSchool(){
        school="newschool";
    }
    public class oops{
        public static void main(String args[]){
            Student.school="ABC";
            Student student1=new Student();
            student1.name="tony";
            System.out.println(student1.school);
        }
    }