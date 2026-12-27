public class insert_head {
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

    public static Node insertHeadLinkedList(Node head, int val) {
        if (head == null) {
            return new Node(val);
        }
        Node newNode = new Node(val);
        newNode.next = head;
        return newNode;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        // int[] arr = {};
        Node head = arrayToLinkedList(arr);
        int val = 0;
        Node newHead = insertHeadLinkedList(head, val);

        Node current = newHead;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
