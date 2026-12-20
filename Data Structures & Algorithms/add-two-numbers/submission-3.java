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

    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode first = l1;
        ListNode second = l2;
        ListNode temp = null;
        ListNode prev1 = null;
        ListNode prev2 = null;
        int carry =0;
        while(first!=null&&second!=null){
            int sum = first.val + second.val + carry;
            int result = sum%10;
            carry = sum/10;
            first.val = result;
            second.val = result;
            prev1  = first;
            prev2 = second;
            first = first.next;
            second = second.next;
            
        }
        if(first==null){
            while(second!=null){
                int sum = second.val + carry;
                int result = sum%10;
                carry = sum/10;
                second.val = result;
                prev2 = second;
                second = second.next;
            }
            if(carry>0){
               prev2.next = new ListNode(carry,null);
            }
            return l2;
        }else{
            while(first!=null){
                int sum = first.val + carry;
                int result = sum%10;
                carry = sum/10;
                first.val = result;
                prev1 = first;
                first = first.next;
            }
            if(carry>0){
               prev1.next = new ListNode(carry,null);
            }
            return l1;
        }
    }

    public ListNode addTwoNumbers123(ListNode l1, ListNode l2) {
       int firstCount = count(l1);
       int secondCount = count(l2);
       ListNode first;
       ListNode second;
       if(firstCount>=secondCount){
            first = l1;
            second = l2;
       }else{
            first = l2;
            second = l1;
       }
       ListNode finalOutput = first;
       int carry = 0;
       ListNode temp = null;
       while (first!=null && second!=null){
            int result = first.val+second.val+carry;
            carry = result/10;
            int sum = result%10;
            first.val=sum;
            temp = first;
            first = first.next;
            second = second.next;
       }
       while(first!=null){
           int result = first.val+carry;
           carry = result/10;
           int sum = result%10;
           first.val=sum;
           temp = first;
           first = first.next;
       }
       if(carry!=0){
        temp.next = new ListNode(carry,null);
       }
       return finalOutput;
    }

    public int count(ListNode root){
        int count =0;
        while(root!=null){
            root = root.next;
            count++;
        }
        return count;
    }
}
