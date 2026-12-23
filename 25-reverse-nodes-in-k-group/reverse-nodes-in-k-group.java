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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        while(true) {
            ListNode curr = prev;
            for(int i = 0; i < k && curr != null; i++)
                curr = curr.next;
            if(curr == null) break;
            ListNode end = curr.next, start = prev.next;
            curr = start;
            ListNode p = null;

            while(curr != end) {
                ListNode next = curr.next;
                curr.next = p;
                p = curr;
                curr = next;
            }
            prev.next = p;
            start.next = end;
            prev = start;
        }
        return dummy.next;
    }
}

