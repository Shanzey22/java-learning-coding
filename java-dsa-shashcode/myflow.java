class myflow{
    public static void main(String[] args){
        int marks=89;
        if(marks>=90){
            System.out.println("You are topper as you have seured"+marks);
        }

        else if(marks>35 && marks<90)
        {
            System.out.println("You marks is:"+marks);
        }
        else if(marks==0){
            System.out.println("Bhai kuch toh pad lo"+marks);
        }
      else{
            System.out.println("You have scored only"+marks+",");
        }
    }
}