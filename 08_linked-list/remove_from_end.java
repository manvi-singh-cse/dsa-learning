class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class remove_from_end {
    public static Node arrayToLinkedList(int[] arr) {
        if (arr.length == 0)
            return null;

        Node head = new Node(arr[0]);
        Node current = head;

        for (int i = 1; i < arr.length; i++) {
            current.next = new Node(arr[i]);
            current = current.next;
        }

        return head;
    }

    public static Node removeNthFromEnd(Node head, int n) {
        Node dummy = new Node(0);
        dummy.next = head;
        Node ptr1 = dummy;
        Node ptr2 = dummy;

        if (head.next == null) {
            return null;
        }

        for (int i = 0; i < n; i++) {
            ptr2 = ptr2.next;
        }

        while (ptr2.next != null) {
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }

        ptr1.next = ptr1.next.next;
        return dummy.next;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        Node head = arrayToLinkedList(arr);
        int n = 3;
        Node current = removeNthFromEnd(head, n);
        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
}
