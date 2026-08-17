package DynamicArray;

public class DynamicArray<T> {

    private Object[] data;
    private int size;      
    private int capacity;  

    public DynamicArray() {
        capacity = 4;
        data = new Object[capacity];
        size = 0;
    }

   
    private void growIfNeeded() {
        if (size == capacity) {
            capacity *= 2;
            Object[] newData = new Object[capacity];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }

    
    public void add(T value) {
        growIfNeeded();
        data[size] = value;
        size++;
    }

   
    public boolean insert(int index, T value) {
        if (index < 0 || index > size) {
            return false; // geçersiz index
        }
        growIfNeeded();
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = value;
        size++;
        return true;
    }

    
    public boolean deleteAt(int index) {
        if (index < 0 || index >= size) {
            return false;
        }
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        size--;
        return true;
    }

    public boolean deleteValue(T value) {
        int index = search(value);
        if (index == -1) return false;
        return deleteAt(index);
    }

    public int search(T value) {
        for (int i = 0; i < size; i++) {
            if (data[i].equals(value)) {
                return i;
            }
        }
        return -1;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
        return (T) data[index];
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        if (size == 0) return "Array is empty.";
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i != size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
