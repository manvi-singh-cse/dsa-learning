public class delete_kth_node_DLL {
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

    public static Node deleteKthNode(Node head, int k) {
        int count = 0;
        Node temp = head;

        while (temp != null) {
            count++;
            if (count == k) {
                break;
            }
            temp = temp.next;
        }

        if (temp == null || head == null)
            return head;

        Node back = temp.prev;
        Node front = temp.next;

        if (back == null && front == null) {
            return null;
        } else if (back == null) {
            head = head.next;
            head.prev = null;
            temp.next = null;
            return head;
        } else if (front == null) {
            Node tail = temp.prev;
            tail.next = null;
            temp.prev = null;
            return head;
        }
        back.next = front;
        front.prev = back;
        temp.next = null;
        temp.prev = null;
        return head;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        Node head = arrtoDLL(arr);
        Node current = head;
        int k = 8;

        Node newHead = deleteKthNode(head, k);
        current = newHead;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
