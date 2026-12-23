public class length_of_LL {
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

    public static int lengthOfLinkedList(Node head) {
        int length = 0;
        Node current = head;

        while (current != null) {
            System.out.print(current.data + " ");
            length++;
            current = current.next;
        }

        return length;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        Node head = arrayToLinkedList(arr);
        int length = lengthOfLinkedList(head);
        System.out.println("Length of linked list is " + length);
    }
}
