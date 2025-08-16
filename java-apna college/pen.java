public class pen {
    String color;
    String type;
  

        public void write(){
            System.out.println("writing something");
        }

        public void printColor(){
            System.out.println("Writing something");
        }

       
}
class Student{
    String name;
    int age;

    public void printInfo(String name){
        System.out.println(name);
    }
    public void prinInfo(int age){
        System.out.println(age);
    }

    public void printInfo(String name,int age){
        System.out.print(name+" "+age);
    }
}

    /* 

public class OOPS{
     public static void main(String  args[]){
        Student s1=new Student();
        s1.name="shradha";
        s1.age=24;

      s1.printInfo(s1.name,s1.age);


         
        pen pen1=new pen();
        pen1.color="blue";
        pen1.type="gel";

        pen1.write();
        */
     
