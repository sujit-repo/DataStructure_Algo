public class Palindrome_linked_list_234 {
    class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
    }

    public boolean isPalindrome(ListNode head) {
        ListNode fast=head;
        ListNode slow=head;
        while(fast!=null && fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
        }    
        ListNode reverseHead = reverse(slow);
        return compare(head, reverseHead);
    }

    private ListNode reverse(ListNode head){
        if(head==null) return null;
        ListNode prev=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }

    private boolean compare(ListNode headA, ListNode headB){
        ListNode a=headA;
        ListNode b=headB;
        while(b!=null){
            if(a.val!=b.val) return false;
            a=a.next;
            b=b.next;
        }
        return true;
    }
}
