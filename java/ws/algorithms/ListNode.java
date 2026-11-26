package algorithms;
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }

    public ListNode genList(int[] list) {
        ListNode head = null;
        ListNode p = null;
        for (int i = 0; i < list.length; i++) {
            if (p != null) {
                p.next = new ListNode(list[i]);
                p = p.next;
            } else {
                head = new ListNode(list[i]);
                p = head;
            }
        }

        return head;
    }

    public String printList(ListNode l) {
        String res = "";
        ListNode p = l;
        while (p != null) {
            res += p.val + ", ";
            p = p.next;
        }
        return res.substring(0, res.length()-2);
    }
}
