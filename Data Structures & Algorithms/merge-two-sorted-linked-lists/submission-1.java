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
    public ListNode mergeTwoLists123(ListNode list1, ListNode list2) {
       ListNode first = list1;
       ListNode second = list2;
       if(list1==null){
        return list2;
       }
       if(list2==null){
        return list1;
       }
       ListNode cur = null;
       if(list1.val<list2.val){
            cur = list1;
            list1 = list1.next;
       } else {
            cur = list2;
            list2 = list2.next;
       }
       ListNode head = cur;
       while(list1 !=null && list2 !=null){
        if(list1.val<list2.val){
            cur.next  = list1;
            list1=list1.next;
        }else{
            cur.next  = list2;
            list2=list2.next;
        }
        cur = cur.next;
       }
       if(list2==null){
          cur.next = list1;
       }
       if(list1==null){
        cur.next = list2;
       }
       return head;   
    }

    public ListNode mergeTwoLists(ListNode list1, ListNode list2){
        if(list1==null){
            return  list2;
        }
        if(list2==null){
            return list1;
        }

        ListNode temp = new ListNode(-1,null);
        ListNode head = temp;
        while(list1!=null&&list2!=null){
            if(list1.val<=list2.val){
                head.next = list1;
                head = head.next;
                list1 = list1.next;
            }else{
                head.next = list2;
                head = head.next;
                list2 = list2.next;
            }
        }
        if(list2==null){
            head.next=list1;
        }else {
            head.next=list2;
        }
        return temp.next;
    }
}