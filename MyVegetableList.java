import java.util.*;

/**
 * Власна типізована колекція для овочів, що реалізує інтерфейс List.
 * Внутрішня структура: Динамічний масив.
 * Початковий розмір: 15.
 * Коефіцієнт зростання: 30% (1.3).
 */
public class MyVegetableList implements List<Vegetable> {

    private static final int INITIAL_CAPACITY = 15;
    private static final double GROWTH_FACTOR = 1.3;

    private Object[] elementData;
    private int size;

    /**
     * Конструктор за замовчуванням.
     * Створює порожній список з початковою ємністю 15.
     */
    public MyVegetableList() {
        this.elementData = new Object[INITIAL_CAPACITY];
        this.size = 0;
    }

    /**
     * Конструктор з одним елементом.
     *
     * @param element Елемент, який буде додано при створенні.
     */
    public MyVegetableList(Vegetable element) {
        this();
        add(element);
    }

    /**
     * Конструктор, що приймає стандартну колекцію.
     *
     * @param collection Колекція, елементи якої будуть додані.
     */
    public MyVegetableList(Collection<? extends Vegetable> collection) {
        this();
        addAll(collection);
    }

    /**
     * Збільшує розмір масиву на 30%, якщо поточного місця недостатньо.
     */
    private void ensureCapacity() {
        if (size >= elementData.length) {
            int newCapacity = (int) (elementData.length * GROWTH_FACTOR);
            if (newCapacity <= elementData.length) {
                newCapacity = elementData.length + 1;
            }
            elementData = Arrays.copyOf(elementData, newCapacity);
        }
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    @Override
    public Iterator<Vegetable> iterator() {
        return new Iterator<Vegetable>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return currentIndex < size;
            }

            @Override
            public Vegetable next() {
                if (!hasNext()) throw new NoSuchElementException();
                return (Vegetable) elementData[currentIndex++];
            }
        };
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(elementData, size);
    }

    @Override
    public <T> T[] toArray(T[] a) {
        if (a.length < size)
            return (T[]) Arrays.copyOf(elementData, size, a.getClass());
        System.arraycopy(elementData, 0, a, 0, size);
        if (a.length > size)
            a[size] = null;
        return a;
    }

    @Override
    public boolean add(Vegetable vegetable) {
        ensureCapacity();
        elementData[size++] = vegetable;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        int index = indexOf(o);
        if (index >= 0) {
            remove(index);
            return true;
        }
        return false;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        for (Object e : c)
            if (!contains(e)) return false;
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends Vegetable> c) {
        boolean modified = false;
        for (Vegetable v : c) {
            if (add(v)) modified = true;
        }
        return modified;
    }

    @Override
    public boolean addAll(int index, Collection<? extends Vegetable> c) {
        return addAll(c);
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        boolean modified = false;
        for (Object e : c) {
            while (contains(e)) {
                remove(e);
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        boolean modified = false;
        for (int i = 0; i < size; i++) {
            if (!c.contains(elementData[i])) {
                remove(i);
                i--;
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++)
            elementData[i] = null;
        size = 0;
    }

    @Override
    public Vegetable get(int index) {
        checkIndex(index);
        return (Vegetable) elementData[index];
    }

    @Override
    public Vegetable set(int index, Vegetable element) {
        checkIndex(index);
        Vegetable oldValue = (Vegetable) elementData[index];
        elementData[index] = element;
        return oldValue;
    }

    @Override
    public void add(int index, Vegetable element) {
        ensureCapacity();
        System.arraycopy(elementData, index, elementData, index + 1, size - index);
        elementData[index] = element;
        size++;
    }

    @Override
    public Vegetable remove(int index) {
        checkIndex(index);
        Vegetable oldValue = (Vegetable) elementData[index];
        int numMoved = size - index - 1;
        if (numMoved > 0)
            System.arraycopy(elementData, index + 1, elementData, index, numMoved);
        elementData[--size] = null;
        return oldValue;
    }

    @Override
    public int indexOf(Object o) {
        if (o == null) {
            for (int i = 0; i < size; i++)
                if (elementData[i] == null) return i;
        } else {
            for (int i = 0; i < size; i++)
                if (o.equals(elementData[i])) return i;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        if (o == null) {
            for (int i = size - 1; i >= 0; i--)
                if (elementData[i] == null) return i;
        } else {
            for (int i = size - 1; i >= 0; i--)
                if (o.equals(elementData[i])) return i;
        }
        return -1;
    }

    @Override
    public ListIterator<Vegetable> listIterator() {
        throw new UnsupportedOperationException();
    }

    @Override
    public ListIterator<Vegetable> listIterator(int index) {
        throw new UnsupportedOperationException();
    }

    @Override
    public List<Vegetable> subList(int fromIndex, int toIndex) {
        throw new UnsupportedOperationException();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }
}