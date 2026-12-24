public class LinkedStack<T> implements StackInterface<T> {
    private Node<T> topNode;

    private static final class Node<T> {
        private final T data;
        private Node<T> next;

        private Node(T data) {
            this(data, null);
        }

        private Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    @Override
    public void push(T newEntry) {
        topNode = new Node<>(newEntry, topNode);
    }

    @Override
    public T pop() {
        T top = peek();
        topNode = topNode.next;
        return top;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return topNode.data;
    }

    @Override
    public boolean isEmpty() {
        return topNode == null;
    }

    @Override
    public void clear() {
        topNode = null;
    }
}
