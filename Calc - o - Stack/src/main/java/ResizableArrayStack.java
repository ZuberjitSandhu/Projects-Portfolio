import java.util.Arrays;

public class ResizableArrayStack<T> implements StackInterface<T> {
    private static final int DEFAULT_CAPACITY = 16;
    private Object[] entries;
    private int topIndex;

    public ResizableArrayStack() {
        entries = new Object[DEFAULT_CAPACITY];
        topIndex = -1;
    }

    @Override
    public void push(T newEntry) {
        ensureCapacity();
        entries[++topIndex] = newEntry;
    }

    @SuppressWarnings("unchecked")
    @Override
    public T pop() {
        T top = peek();
        entries[topIndex] = null;
        topIndex--;
        return top;
    }

    @SuppressWarnings("unchecked")
    @Override
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Stack is empty");
        }
        return (T) entries[topIndex];
    }

    @Override
    public boolean isEmpty() {
        return topIndex < 0;
    }

    @Override
    public void clear() {
        Arrays.fill(entries, 0, topIndex + 1, null);
        topIndex = -1;
    }

    private void ensureCapacity() {
        if (topIndex + 1 >= entries.length) {
            entries = Arrays.copyOf(entries, entries.length * 2);
        }
    }
}
