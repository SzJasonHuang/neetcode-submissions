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
        int size = 0;
        ListNode ptr = head;
        while(ptr != null){
            size++;
            ptr = ptr.next;
        }
        int nodeToRemove = size - n;
        System.out.println(size);
        System.out.println(nodeToRemove); 

        int index = 0;
        ListNode sent = new ListNode();
        sent.next = head;
        ptr = sent;
        while(ptr != null){
            if(index == nodeToRemove){
                ListNode hold = ptr.next.next;
                ListNode delete = ptr.next;
                ptr.next = hold; 


                return sent.next;
            }
            index++;
            ptr = ptr.next;
        }
        return head;
    }
}
