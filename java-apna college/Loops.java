
import java.util.Scanner;

public class Loops {
    
    public static void main(Strings args[]){
        //counter++=>counter=counter+1
        //for(int counter=0;counter<100;counter=counter+1){
           // System.out.println("Hello world");
       // }

    //   for(int i=0;i<11;i++){
     //   System.out.println(i);
      // }

     // int i=0;
     // while(i<11){
     //   System.out.println(i);
      //  i=i+1;
     // }

     /* 
     int i=0;
     do{
        System.out.println(i);
        i=i+1;
     }while(i<11);
     */

     /* 
     int i=12;
     while(i<11){
        System.out.println("Apna college");
     }

     do { 
       System.out.println("Apna college")  ;
     } while (i<11);
      */

      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();

      /* 
      int sum=0;
      for(int i=0;i<=n;i++){
        sum=sum+i;
      }

      System.out.println(sum);
      */

      for(int i=1;i<11;i++){
        System.out.println(i*n); 
      }
    }
}
