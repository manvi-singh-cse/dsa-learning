public class delete_tail_DLL {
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

    public static Node deleteTail(Node head) {
        if (head == null || head.next == null)
            return null;

        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        Node tail = temp.prev;
        tail.next = null;
        temp.prev = null;
        return head;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4 };
        Node head = arrtoDLL(arr);
        Node current = head;

        Node newHead = deleteTail(head);
        current = newHead;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
