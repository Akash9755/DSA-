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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ArrayList<Integer> ans = new ArrayList<>();
            
        ListNode temp = list1;
        while(temp != null ){
            ans.add(temp.val);
             temp = temp.next;
        }
          temp = list2;
        while(temp != null ){
            ans.add(temp.val);
            temp = temp.next;
        }
        Collections.sort(ans);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for(int anses : ans){
            tail.next = new ListNode(anses);
            tail = tail.next;
        }
        return dummy.next;
    }
}