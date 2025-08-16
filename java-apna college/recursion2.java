
import java.util.ArrayList;


public class recursion2 {
    

    /* 
    public static int first=-1;
    public static int last =-1;

    public static void findOccurance(String str,int idx,char element){
        if(idx==str.length()){
            System.out.println(first);
            System.out.println(last);
            return;
        }
        char currChar=str.charAt(idx);
        if(currChar==element){
            if(first ==-1){
                first =idx;
            }
            else{
                last=idx;
            }
        }

        findOccurance(str,idx+1,element);
    }

    public static void main(String args[]){
        String str="abc";
       findOccurance(str,0,'a');
    }
       */

       /* 
       public static boolean isSorted(int arr[] ,int idx){
        if(idx==arr.length-1){
            return true;
        }

        if(arr[idx]>=arr[idx+1]){
            //array is sorted till now
            return false;
        }
        return isSorted(arr,idx+1 );
        }
       }
       public static void main(String args[]){
       int arr[]={1,3,3};
       System.out.println(isSorted(arr,0));
       */

/* 
       public static void moveAllX(String str,int idx,int count,String newString){
        if(idx==str.length()){
for(int i=0;i<count;i++){
    newString+='x';
}
System.out.println(newString);
return;
        }
       }
        char currChar=str.charAt(idx);
        if(currChar=='x'){
            count++;
         moveAllX(str,idx+1,count,newString);
        }else{
            newString+=currChar;
            moveAllX(str,idx+1,count,newString);
        }
       }
       public static void main(String args[]){
        String str="axbcxxs";
        moveAllX
        */


/* 
        public static boolean[] map=new boolean[26];
        public static void removeDuplicates(String str,int idx,String newString){
if(idx==str.length()){
    System.out.println(newString);
    return;
}
char currChar=str.charAt(idx);
if(map[currChar='a']){
    removeDuplicates(str,idx+1,newString);
}else{
    newString+=currChar;
    map[currChar-'a']=true;
    removeDuplicates(str,idx+1,newString);
}
        }

        public static void main(String args[]){
            String str="abbccda";
            removeDuplicates(str,0,"");
            */

            /* 
            public static void subsequences(String str,int idx,String newString){
            if(idx==str.length()){
                if(set.contains(newString)){
                    return;
                }else{
                    System.out.println(newString);
                    set.add(newString);
                    return;
                }
               
            }
            char currChar=str.charAt(idx);

            //to be
            subsequences(str,idx+1,newString+currChar);

            //or not to be
            subsequences(str,idx+1,newString);
        
       }

       public static void main(String args[]){
        String str="abc";
        HashSet<String>set=new HashSet<>();
        subsequences(str,0,"",set);
        */

        /* 
        //print keypad combination
        //23
        public static  String[] keypad={".","abc","def","ghi","mno","pqrs","tu","vwx","yz"};
        public static void printComb(String str, int idx,String combination){
            if(idx==str.length()){
                System.out.print(combination);
                return;
            }
char currChar=str.charAt(idx);
String mapping =keypad[currChar - '0'];
for(int i=0;i<mapping.length();i++){
    printComb(str,idx+1,combination+mapping.charAt(i));
}
        }
        public static void main(String args[]){

            String str="23";
            printComb(str,0,"");
        }
            */

            /* 
            public static void printPerm(String str,String permutation){
                if(str.length()==0){
                    System.out.println(permutation);
                    return;
                }
                for(int i=0;i<str.length();i++){
                    char currChar=str.charAt(i);
                    //"abc -> "ab"
                    String newStr=str.substring(0,i)+str.substring(i+1);
                    printPerm(newStr,permutation+currChar);
                }
            }
            public static void main(String args[]){
                String str="abc";
                printPerm(str,"");
            }
                */

                /* 
                public static int countPaths(int i,int j,int n,int m){
                    if( i== n || j==n){
                        return 0;
                    }
                    if(i == n-1&& j== n-1){
                        return 1;
                    }
                    //move downwards
                    int downPaths=countPaths(i+1,j,n,m);

                    //move right
                    int rightPaths=countPaths(i,j+1,n,m);

                    return downPaths+rightPaths;
                }
                    public static void main(String args[]){
                        int n=4,m=2;
                        countPaths(0,0,n,m);
                        int totalPaths=countPaths(0,0,n,m);
                        System.out.println(totalPaths);
                    }
                        
                }
                    */

                    /* 
               public static int callGuests(int n)  {
                if(n==1){
return 1;}
                
                //single
                int ways1=callGuests(n-1);

                //pair
                int ways2=(n-1)* callGuests(n-2);

                return ways1+ ways2;
               } 
               public static void main(String args[] )  {
                int n=4;
                System.out.println(callGuests(n));
               }
                */

                
               // Print All the subsets of a set of first n natural numbers

               public static void printSubset(ArrayList<Integer> subset){
                for(int i=-0;i<subset.size();i++){
                    System.out.println(subset.get(i)+"");
                }
                System.out.println();
               }
               public static void findSubsets(int n,ArrayList<Integer>subset){

                //add hoga
                subset.add(n);
                findSubsets(n-1,subset);

                //add nahi hoga
                subset.remove(subset.size()-1);
                findSubsets(n,subset);
               }
               public static void main(String args[]){
                int n=3;
                ArrayList<Integer>subset=new ArrayList<>();
                findSubsets(n,subset);
               }   
       }
