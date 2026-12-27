public class delete_kth_node {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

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

    public static Node deleteKthNodeOfLinkedList(Node head, int k) {
        if (head == null) {
            return null;
        }
        if (k == 1) {
            Node temp = head.next;
            return temp;
        }
        int count = 0;
        Node temp = head;
        while (temp.next != null) {
            count++;
            if (count == k - 1) {
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        // int[] arr = {};
        Node head = arrayToLinkedList(arr);
        int k = 16;
        Node newHead = deleteKthNodeOfLinkedList(head, k);

        if (newHead == null) {
            System.out.print("Linked list is either empty or has only 1 element ");
        }
        Node current = newHead;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}