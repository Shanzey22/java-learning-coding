import java.util.*;

    public class Condition{

        public static void main(Strings args[]){
            Scanner sc=new Scanner(System.in);

            int button=sc.nextInt();

            if (button==1){
                System.out.println("Hello");
            }else if(button ==2){
                System.out.println("Namaste");
            }
            else if(button==3){
                System.out.println("Bonjour");
            }
            else{
                System.out.println("Invalid Button");
            }
            /* 
int a=sc.nextInt();
int b=sc.nextInt();


if(a==b){
    System.out.println("Equal");
}else{
    if(a>b){
        System.out.println("a is greater");
    }else{
        System.out.println("a is lesser");
    }
}
    */
            /* 
            int x=sc.nextInt();

            if(x%2==0){
                System.out.println("Even");
            }else{
                System.out.println("Odd");
                
            }*/
        }
    }
