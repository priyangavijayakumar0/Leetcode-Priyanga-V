// Last updated: 12/16/2026, 11:19:50 AM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode() {}
7 *     ListNode(int val) { this.val = val; }
8 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
9 * }
10 */
11class Solution {
12    public boolean isPalindrome(ListNode head) {
13        ListNode slow = head;
14       ListNode fast = head;
15
16while(fast.next != null && fast.next.next != null) {
17    slow = slow.next;
18    fast = fast.next.next;
19}
20        ListNode prev=null;
21        ListNode curr=slow.next;
22        while (curr!=null){
23        ListNode next =curr.next;
24        curr.next=prev;
25        prev=curr;
26        curr=next;  
27        }
28        while(head!=null&& prev!=null){
29        if(head.val!=prev.val){
30            return false;
31        }
32        head=head.next;
33        prev=prev.next;
34        }
35        return true;
36    }
37}