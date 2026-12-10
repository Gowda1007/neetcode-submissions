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
        ListNode ptr1 = list1;
        ListNode ptr2 = list2;
        ListNode tail = new ListNode(0);
        ListNode dummy = tail;
        while(ptr1 != null && ptr2 != null){
            if(ptr2.val < ptr1.val){
                tail.next = ptr2;
                ptr2 = ptr2.next;
            }else{
                tail.next = ptr1;
                ptr1 = ptr1.next;
            }
            tail = tail.next;
        }
        if(ptr1 == null){
            tail.next = ptr2;
        }else{
            tail.next = ptr1;
        }
        return dummy.next;
    }
}