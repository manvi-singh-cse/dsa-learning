public class sort_zeros_ones_twos {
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

    public static Node sort_0_1_2(Node head) {
        int zeros = 0;
        int ones = 0;
        int twos = 0;

        Node temp = head;
        while (temp != null) {
            if (temp.data == 0) {
                zeros++;
            } else if (temp.data == 1) {
                ones++;
            } else {
                twos++;
            }
            temp = temp.next;
        }

        temp = head;
        while (temp != null) {
            if (zeros > 0) {
                temp.data = 0;
                zeros--;
            } else if (ones > 0) {
                temp.data = 1;
                ones--;
            } else if (twos > 0) {
                temp.data = 2;
                twos--;
            }
            temp = temp.next;
        }

        return head;
    }

    public static void main(String[] args) {
        int[] num1 = { 1, 0, 1, 2, 0, 1, 2 };
        Node head = arrayToLinkedList(num1);

        Node newHead = sort_0_1_2(head);
        Node current = newHead;

        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
}
