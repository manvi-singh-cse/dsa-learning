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
        Node zerosHead = new Node(-1);
        Node onesHead = new Node(-1);
        Node twosHead = new Node(-1);

        Node zero = zerosHead;
        Node one = onesHead;
        Node two = twosHead;

        Node temp = head;

        while (temp != null) {
            if (temp.data == 0) {
                zero.next = temp;
                zero = temp;
            } else if (temp.data == 1) {
                one.next = temp;
                one = temp;
            } else {
                two.next = temp;
                two = temp;
            }
            temp = temp.next;
        }

        zero.next = (onesHead.next != null) ? (onesHead.next) : (twosHead.next);
        one.next = twosHead.next;
        two.next = null;
        return (zerosHead.next);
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
