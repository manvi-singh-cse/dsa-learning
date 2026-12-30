public class odd_even_LL {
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

    public static Node oddEvenList(Node head) {
        Node odd = head;
        Node even = head.next;
        Node evenHead = head.next;

        while (even != null && even.next != null) {
            odd.next = odd.next.next;
            even.next = even.next.next;

            odd = odd.next;
            even = even.next;
        }

        odd.next = evenHead;
        return head;
    }

    public static void main(String[] args) {
        int[] num1 = { 1, 2, 5, 3, 4 };
        Node head = arrayToLinkedList(num1);

        Node newHead = oddEvenList(head);
        Node current = newHead;

        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
}
