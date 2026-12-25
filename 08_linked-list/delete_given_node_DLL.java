public class delete_given_node_DLL {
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

    public static void deleteNode(Node node) {
        Node temp = node;

        Node back = temp.prev;
        Node front = temp.next;

        if (front == null) {
            back.next = null;
            temp.prev = null;
            return;
        }

        back.next = front;
        front.prev = back;
        temp.next = null;
        temp.prev = null;
        return;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        Node head = arrtoDLL(arr);
        Node current = head;

        deleteNode(head.next.next);

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
