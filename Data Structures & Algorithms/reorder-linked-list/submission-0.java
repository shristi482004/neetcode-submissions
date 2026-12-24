/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverse(ListNode head) {
        ListNode prev=null;
        ListNode curr=head;
        ListNode foll=head.next;
        while(curr!=null && curr.next!=null)
        {
            curr.next=prev;
            prev=curr;
            curr=foll;
            foll=curr.next;
        }
        curr.next=prev;
        return curr;
    }
    public ListNode findMiddle(ListNode head)
    {
        ListNode slow=head;
        ListNode fast=head;
        while(fast.next!=null && fast.next.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public void reorderList(ListNode head) {
        ListNode middle=findMiddle(head);
        ListNode end=reverse(middle);
        ListNode dummy=new ListNode(0);
        ListNode ans=dummy;
        ListNode h1=head;
        ListNode h2=end;
        int it=0;
        while(h1!=null && h2!=null)
        {
            if(it%2==0)
            {
                ans.next=h1;
                h1=h1.next;
            }
            else
            {
                ans.next=h2;
                h2=h2.next;
            }
            it++;
            ans=ans.next;
        }
        if(h1==null)
        ans.next=h2;
        else if(h2==null)
        ans.next=h1;
        
        ans=ans.next;
        ans.next=null;
        head=dummy.next;
    }
}
