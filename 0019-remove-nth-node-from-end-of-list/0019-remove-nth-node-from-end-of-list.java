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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode slow = head;
        ListNode fast = head;
        ListNode temp = head;
        for(int i=1;i<=n+1;i++){
            if(fast==null) return head.next;
            fast=fast.next;
        }
        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        temp = slow;
        temp.next = temp.next.next;
        return head;
    }
}