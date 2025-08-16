public class Strings {
    
    public static void main(String args[]){

        //compare
        String sentence="TonyStark";
        String name=sentence.substring(4);
        System.out.println(name);

        //Strings are Immutable
        /*String sentence="My name is Tony";
       String name=sentence.substring(11,sentence.length());
       System.out.println(name);
       */

        //1 s1>s2:+ve value
        //2 s1==s2:0
        //3 s1<s2:-ve value

        //aahello aabello
        /* 
        if(name1.compareTo(name2)==0){
            System.out.println("Strings are equal");
        }else{
            System.out.println("Strings are not equal");
        }
            */

            /* 
        if(name1==name2){
        System.out.println("Strings are equal");
    }
    else {
        System.out.println("Strings are not equal");
    }

    if(new String("Tony")==new String("Tony")){
        System.out.println("Strings are Equal");
    }else{
        System.out.println("Strings are NOT Equal");
    }
    */
/* 
      //concatenation
      String firstName="tony";
      String lastName="Stark";
      String fullName=firstName+ "@" +lastName;
      System.out.println(fullName.length());   
      
      //charAt
      for(int i=0;i<fullName.length();i++){
        System.out.println(fullName.charAt(i));
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        System.out.println("Your name is : "+name);
        */

        /* 
        //String Declaration
        String name="Tony";
        String fullName="Tony Stark";
        String sentence="My name is Tony Stark";
        */
    }
}
