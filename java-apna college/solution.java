
/* *
public class solution {
    public ListNode removeNthFrontEnd(ListNode head,int n){
        if(head.next==null){
            return null;
        }

        //size
        int size=0;
        ListNode curr=head;
        while(curr!=null){
            curr=curr.next;
            size++; 
        }
int indexToSearch=size-n;
ListNode prev=head;
int i=1;
while(i<indexToSearch){
    prev=prev.next;
    i++;
}
prev.next=prev.next.next;
return head;
        }
    }
*/

/* 
class solution{
    public ListNode reverse(ListNode head){
        ListNode prev=null;
        ListNode curr=head;

        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }

    public ListNode findMiddle(ListNode head){

    }
    public boolean isPalindrome(ListNode head){
        if(head ==null|| head.next==null){
            return true;
        }
        ListNode middle=findmiddle(head)
    }
}
    */

    public class Solution{
        public boolean hasCycle(ListNode head){
            if(head ==null){
                return false;
            }
            ListNode hare=head;
            ListNode turtle=head;

            while (hare!=null && hare.next!=null){
                hare=hare.next.next;
                turtle=turtle.next;
              
                if(hare ==turtle){
                    return true;
                }
            }

            return false;
        }
    }