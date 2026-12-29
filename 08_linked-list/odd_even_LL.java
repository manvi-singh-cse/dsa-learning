import java.util.ArrayList;

public class odd_even_LL {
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

    public static Node oddEvenList(Node head) {
        int count = 1;
        Node temp = head;
        ArrayList<Integer> odds = new ArrayList<>();
        ArrayList<Integer> evens = new ArrayList<>();

        while (temp != null) {
            if (count % 2 == 0) {
                evens.add(temp.data);
            }
            if (count % 2 == 1) {
                odds.add(temp.data);
            }
            count++;
            temp = temp.next;
        }
        temp = head;
        for (int val : odds) {
            temp.data = val;
            temp = temp.next;
        }

        for (int val : evens) {
            temp.data = val;
            temp = temp.next;
        }

        return head;
    }

    public static void main(String[] args) {
        int[] num1 = { 1, 2, 5, 3, 4 };
        Node head = arrtoDLL(num1);

        Node newHead = oddEvenList(head);
        Node current = newHead;

        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
}
