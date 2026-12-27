public class insert_kth_node {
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

    public static Node insertAtKLinkedList(Node head, int k, int val) {
        if (head == null) {
            if (k == 1) {
                return new Node(val);
            } else {
                return null;
            }
        }

        Node newNode = new Node(val);

        if (k == 1) {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            if (count == k - 1) {
                newNode.next = temp.next;
                temp.next = newNode;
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
        int k = 7;
        int val = 10;
        Node newHead = insertAtKLinkedList(head, k, val);

        Node current = newHead;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
