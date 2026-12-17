public class Intersection_of_2_LinkedList_160 {
    class ListNode {
      int val;
      ListNode next;
      ListNode(int x) {
          val = x;
          next = null;
      }
    }
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
       ListNode a=headA;
       ListNode b=headB;
       while(a!=b){
            a=a==null?headB:a.next;
            b=b==null?headA:b.next;
       } 
       return a;
    }
}
