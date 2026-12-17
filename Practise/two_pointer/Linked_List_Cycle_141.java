public class Linked_List_Cycle_141 {
 
  class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
  }
  public boolean hasCycle(ListNode head) {
    if(head==null) return false;
    ListNode slow=head;
    ListNode fast=head.next;
     
    while (fast!=null) {
        if(fast==slow) return true;
        slow=slow.next;
        fast=fast.next==null?null:fast.next.next;
    }
    return false;
  }
}
