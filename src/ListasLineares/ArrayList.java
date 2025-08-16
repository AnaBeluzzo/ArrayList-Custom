package ListasLineares;

public class ArrayList<E> {
    private Object[] data;
    private int capacity;
    private int size;

    public ArrayList() {
        this(10);
    }
    public ArrayList(int capacity) {
        if (capacity >0) {
            this.data = new Object[capacity];
            this.capacity = capacity;
            this.size = 0;
            this.data = new Object[capacity];
        }
        else {
            throw new IllegalArgumentException("A capacidade inicial não pode ser negativa: " + capacity);
        }

    }
    public void add(E e){
        ensureCapacity();
        data[size++] = e;
    }
    public void ensureCapacity(){
        if (size == capacity) {
            capacity *= 2;
            Object[] newData = new Object[capacity];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }
    public E remove(int index){
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Indice " + index + "Fora do limite. Tamanho atual " + size);
        }

        E removed = (E) data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[size - 1] = null;
        return removed;

    }
}
