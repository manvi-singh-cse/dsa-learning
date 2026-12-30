public class add_two_numbers {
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

    public static int addNumsBrute(Node L1, Node L2) {
        int num = 0;
        Node current = L1;

        while (current != null) {
            num = num * 10 + current.data;
            current = current.next;
        }
        return num;
    }

    public static Node addNums(Node L1, Node L2) {
        if (L1 == null && L2 == null) {
            return null;
        }

        int carry = 0;
        Node ans = new Node(-1);
        Node current = ans;
        while (L1 != null || L2 != null) {
            int sum = carry;
            if (L1 != null)
                sum = sum + L1.data;
            if (L2 != null)
                sum = sum + L2.data;

            Node newNode = new Node((sum % 10));
            current.next = newNode;
            current = current.next;

            carry = sum / 10;
            if (L1 != null)
                L1 = L1.next;
            if (L2 != null)
                L2 = L2.next;
        }

        if (carry != 0) {
            Node newNode = new Node(carry);
            current.next = newNode;
            current = current.next;
        }
        return ans.next;
    }

    public static void main(String[] args) {
        int[] num1 = { 1, 2 };
        Node head1 = arrayToLinkedList(num1);
        int[] num2 = { 1, 7 };
        Node head2 = arrayToLinkedList(num2);
        Node newHead = addNums(head1, head2);
        Node current = newHead;

        while (current != null) {
            System.out.print(current.data + "->");
            current = current.next;
        }
    }
}
