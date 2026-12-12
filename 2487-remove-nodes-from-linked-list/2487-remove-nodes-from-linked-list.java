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
    public ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public ListNode removeNodes(ListNode head) {
        head = reverse(head);
        int max = Integer.MIN_VALUE;
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null){
            if(curr.val<max){
                prev.next = curr.next;
            }
            else{
                max = curr.val;
                prev = curr;
            }
            curr = curr.next;
        }
        return reverse(head);
    }
}