public class insert_Kth_node_DLL {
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

    public static Node insertAtKthNode(Node head, int k, int val) {
        if (head == null) {
            if (k == 1) {
                return new Node(val, null, null);
            } else {
                return null;
            }
        }

        Node newNode = new Node(val, null, null);

        if (k == 1) {
            newNode.next = head;
            head.prev = newNode;
            return newNode;
        }

        Node temp = head;
        int count = 0;
        while (temp != null) {
            count++;
            if (count == k - 1) {
                newNode.next = temp.next;
                newNode.prev = temp;
                if (temp.next != null) {
                    temp.next.prev = newNode;
                }
                temp.next = newNode;
                break;
            }
            temp = temp.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        Node head = arrtoDLL(arr);
        Node current = head;
        int value = 7;
        int k = 7;

        Node newHead = insertAtKthNode(head, k, value);
        current = newHead;

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
    }
}
