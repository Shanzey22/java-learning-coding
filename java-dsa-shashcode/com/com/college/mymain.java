package com.college;
class MyMain{
    public static void main(java.lang.String[] args) {
        System.out.println("I am Main"); 

        MyStudent ms=new MyStudent();
        ms.print();

        MyTeacher mt=new MyTeacher();
        mt.print();

        StudentDetails sd=new StudentDetails();
        sd.print();

        TeacherDetails td=new TeacherDetails();
        td.print();
    }
             
    }
