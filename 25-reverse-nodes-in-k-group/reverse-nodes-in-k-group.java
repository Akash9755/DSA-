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
        int length = 0;
        ListNode temp = head;
        while(temp != null){
            length++;
            temp = temp.next;
        }
        ListNode curr = head;
        ListNode prevGroupTail = null;
        ListNode newHead = null;
        while(length>=k){
            ListNode groupHead = curr;
            ListNode prev  = null;
            for(int i=0; i<k; i++){
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            if(newHead == null){
                newHead = prev;
            }
            if(prevGroupTail != null){
                prevGroupTail.next = prev;
            }
            prevGroupTail = groupHead;
            length -=k;
        }
        if(prevGroupTail != null){
            prevGroupTail.next = curr;
        }
        return newHead;
    }
}