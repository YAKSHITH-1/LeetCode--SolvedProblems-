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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null||head.next==null) return head;

        ListNode tail=null, curr=head;
        int size=0;

        while(curr!=null){
            tail=curr;
            curr=curr.next;
            size++;
        }

        int newK=k%size;
        if(newK==0) return head;

        int diff=size-newK;
        int i=0;
        curr=head;

        while(i<diff-1){
            curr=curr.next;
            i++;
        }

        ListNode newHead=curr.next;
        curr.next=null;
        tail.next=head;

        return newHead;
    }
}