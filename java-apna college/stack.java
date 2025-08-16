/* 
import java.util.ArrayList;

class stack {
 static   ArrayList<Integer>list=new ArrayList<>();
    public static boolean isEmpty(){
        return list.size()==0;
    }

    //push
    public static void push(int data){
        list.add(data);
    }

    //pop
    public static int pop(){
        int top=list.get(list.size()-1);
        list.remove(list.size()-1);
        return top;
    }

    //peek
    public static int peek(){
        if(isEmpty()){
            return -1;
        }
        return list.get(list.size()-1);
    }
}
     class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            next=null;
        }
    }
     class Stack{
        public static Node head;
                public static boolean isEmpty(){
                    return head==null;
        }
        public static void push (int data){
       Node newNode=new Node(data);
       if(isEmpty()){
        head=newNode;
        return;
       }
       newNode.next=head;
       head=newNode;
        }
        public static int pop(){
            if(isEmpty()){
                return -1;
            }
            int top=head.data;
            head=head.next;
            return top;
        }

        public static int peek(){
            if(isEmpty()){
                return -1;
            }
          return head.data;
        }

        public static void main(String args[]){
            Stack s=new Stack();
            s.push(1);
            s.push(2);
            s.push(3);
            s.push(4);

            while(!s.isEmpty()){
                System.out.println(s.peak);
                s.pop();
            }
        }
    private boolean peak;
    }
*/

public class stack{

    public static void pushAtBottom(int data,Stack<Integer> s){
        if(s.isEmpty()){
            s.push(data);
            return;
        }
        int top=s.pop();
        pushAtBottm(data,s);
        s.push(top);
    }
    public static void main(String args[]){
        Stack<Integer> s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);

        while(!s.isEmpty()){
            System.out.println(s.peek());
            s.pop();
        }
    }
}
