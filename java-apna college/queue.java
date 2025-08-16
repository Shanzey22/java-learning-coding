




public class queue {

    
    private static int[] arr;

  
    static class Queue{
        static int arr[];
        static int size;
        static int rear=-1;
        static int front=-1;
        private boolean remove;
        int data;
        Node next;
        Node (int data){
        this.data=data;
            next=null;
        }
        static class Queue{
            static Node head=null;
            static Node tail=null;
        }
        Queue(int n){
            arr=new int [size];
            this.size=n;
        }

        public static boolean isEmpty(){
            return rear==-1 && front==-1;
        }

        public static boolean isFull(){
            return (rear+1) % size==front;
        }
        //enqueue

        public static int remove(){
            if(isEmpty()){
                System.out.println("empty queue");
                return -1;
            }
            int result=arr[front];
            //single element condition
            if(rear==front){
                rear=front-1;
            }
            else{
                front=(front+1)%size;
            }
            return result;
        }
        /* 
        public static void add(int data){
            if(rear==size-1){
                System.out.println("full queue");
                return;
            }
            rear++;
            arr[rear]=data;
        }
*/

        //dequeue
        public static int remove(){
            if(isEmpty()){
                System.out.println("empty queue");
                return -1;
            }
            int front =arr[0];
            for(int i=0;i<rear;i++){
                arr[i]=arr[i+1];
            }
            rear--;
            return front;
        }

    }

    //peak
    public static int peek(){
        if(isEmpty()){
            System.out.println("empty queue");
            return-1;
        }
        return arr[0];
    }
    public static void main(String args[]){
Queue q=new Queue();
q.add(1);
q.add(2);
q.add(3);
q.add(4);
q.add(5);
System.out.println(q.remove);
q.add(6);
System.out.println(q.remove);
q.add(7);
//1
while(!Queue.isEmpty()){
    System.out.println(q.peek());                
    q.remove();
}
    }

}


