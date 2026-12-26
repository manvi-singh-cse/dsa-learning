public class insert_tail_DLL {
    static class Node {
        int data;
        Node next;
        Node prev;

        Node(int data, Node next, Node prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }

    public static Node arrtoDLL(int[] arr) {
        if (arr.length == 0)
            return null;

        Node head = new Node(arr[0], null, null);
        Node prev = head;

        for (int i = 1; i < arr.length; i++) {
            prev.next = new Node(arr[i], null, prev);
            prev = prev.next;
        }
        return head;
    }

    public static Node insertTail(Node head, int value) {
        if (head == null)
            return new Node(value, null, null);

        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        Node temp = new Node(value, null, current);
        current.next = temp;
        return head;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        Node head = arrtoDLL(arr);
        Node current = head;
        int value = 7;

        Node newHead = insertTail(head, value);
        current = newHead;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
