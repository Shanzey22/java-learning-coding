import java.util.Scanner;

public class MyTemp
{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        /* 
        System.out.println("What is your name");
        String firstName=sc.next();
        System.out.println("What is your age");
        String ageInput=sc.next();
        int age=sc.nextInt();
        System.out.println("What is your address?");
        sc.nextLine();
        String address=sc.nextLine();
        System.out.println("Hi"+ firstName+"your are" +age+"years");


        //String name=sc.nextLine();
        System.out.println("HI"+firstName+"you are" +age+"years old");
        System.out.println("You live in"+address);

        //int age;
        //integer myAge=new
        //unary

        */
        int op1=10;
        //op1++;
        //op1--;
        int y=--op1;    //9
        int x=++op1;    //10
        System.out.println(op1+""+x+""+y);
        //op=10;
        int z=op1++;    //z=10
        //op=11
        int a=op1--;    //a=11

        /* 
        //op=10
        int ans=op++ + op - --op -op++;
        System.out.println(op+ " "+ans);
        boolean correct=true;
        */

        boolean vall1=true;
        boolean vall2=true;
        boolean vall3=false;
        boolean vall4=false;

        int test=10;
//boolean anss=(++test==11);
//System.out.println(anss);
System.out.println(vall3 && (++test==11));
System.out.println(test);
int  res=(6>5)?(test++):(test--);
System.out.println(test);  //11
System.out.println(res);   //10
        System.out.println(vall1 || (++test ==11));

        System.out.println(vall1 && vall3);
        System.out.println(op1+" "+x+""+y+""+z+""+a);

        int x11=5;
        x11=x11+10;
        x11+=10;
        x11=x11-10;
        x11-=10;

        int x22=(27+40)-x11++ * 5/2+9%100;
        System.out.println(x22);

        sc.close();



    }
}
