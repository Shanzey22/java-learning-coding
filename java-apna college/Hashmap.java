
import java.util.*;
public class Hashmap <K,V>{
    private class Node{
        k key;
        v value;

        public Node (K key,V value){
            this.key=key;
            this.value=value;
        }
    }
    private int n;
    private int N;
    private LinkedList<Node>buckets[];
 

    @SuppressWarnings("unchecked")
    public void HashMap(){
        this.N=4;
        this.buckets=new LinkedList[4];
        for(int i=0;i<4;i++){
            this.buckets[i]=new LinkedList<>();
        }
    }

    private int hashFunction(K key){
int bi=key.hashCode();
return Math.abs(bi) %N;
    }

    private int searchInLL(K key,int bi){
        LinkedList<Node> ll=buckets[bi];
        int di=0;
        for(int i=0;i<ll.size();i++){
            if(ll.get(i).key==key){
                return i;  //di
            }
        }

        return -1;
    }

    private void rehash(){
        LinkedList<Node> oldBucket[]=buckets;
        buckets=new LinkedList[N+2];

        for(int i=0;i<N*2;i++){
            buckets[i]=new LinkedList<>();
        }
        for(int i=0;i<oldBucket.length;i++){
            LinkedList<Node> ll=oldBucket[i];
            for(int j=0;i<ll.size();j++){
                Node node=ll.get(j);
                put(node.key,node.value);
            }
        }
    }
    public void put(K key,V value){
int bi=hashFunction(key);
int di=searchInLL(key,bi);  //di=-1
if(di==-1){
   buckets[bi].add(new Node(key,value))  ; //key doesn't exist
   n++;
}
else{
Node data=buckets[bi].get(di);
data.value=value;
}

double lambda=(double)n/N;
if(lambda>2.0){
    //rehashing+
}
    }

    public boolean containskey(K key){
        return false;
    }

    public V remove(K key){
        return null;
    }

    public V get(K key){
        int bi=hashFunction(key);
        int di=searchInLL(key,bi);

        if(di==-1){
            return null;
        }
        else{
            Node node=buckets[bi].get(di);
            return node.value;
        }
    }

    public ArrayList<K> keySet(){
        return null;
    }

    public boolean isEmpty(){
        return false;
    }

}


public static void main(String args[]){
    HashMap<String,Integer>map=new HashMap<>();
    map.put("India",190);
    map.put("China",200);
    map.put("US",50);
}
