package h2;

public class SimpleList {

    Node head;

    public SimpleList() {
        this.head = new Node(Integer.MIN_VALUE);
    }

    Node getFirst() {
        return this.head.next;
    }

    Node getLast() {
        Node current = this.head.next;

        if (current == null) {
            return null;
        }
        while (current.next != null) {
            current = current.next;
        }

        return current;
    }

    public void append(int newValue) {
        Node newNode = new Node(newValue);

        Node current = this.head;

        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    Node findFirst(int value) {
        Node current = this.head.next;

        while (current != null && current.value != value) {
            current = current.next;
        }

        return current;
    }

    boolean insertAfter(int preValue, int newValue) {
        Node current = this.head.next;
        boolean success = false;

        while (current != null && current.value != preValue) {
            current = current.next;
        }

        if (current != null) {
            Node newNode = new Node(newValue);
            newNode.next = current.next;
            current.next = newNode;
            success = true;
        }

        return success;
    }

    boolean delete(int value) {
        Node current = this.head;
        boolean success = false;

        while (current.next != null && current.next.value != value) {
            current = current.next;
        }        

        if (current.next != null) {
            current.next = current.next.next;
            success = true;
        }

        return success;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
    
        Node current = this.head.next; 
    
        sb.append("List: [");

        while (current != null) {
            sb.append(current.value);
        
            if (current.next != null) {
                sb.append(" -> ");
            }
        
            current = current.next;
        }

        sb.append("]");
    
        return sb.toString();
    }
}
