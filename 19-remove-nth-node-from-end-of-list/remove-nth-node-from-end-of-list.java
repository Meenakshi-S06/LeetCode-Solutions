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
        ListNode curr = head;
        int cnt = 0;
        while(curr!=null){
            cnt++;
            curr=curr.next;
        }
        int num = cnt-n;
        if(num==0){
            head = head.next;
            return head;
        }
        ListNode curr1= head;
        for(int i=0;i<num-1;i++){
            curr1=curr1.next;
        }
        
        curr1.next = curr1.next.next;
    

        return head;

        
    }
}