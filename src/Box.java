public class Box<T> {
    private T value;

    public Box() {
        this.value = null;
    }

    public boolean isEmpty() {
        return value == null;
    }

    public void put(T newValue) {
        if (!isEmpty()) {
            throw new IllegalStateException("Коробка уже заполнена!");
        }
        if (newValue == null) {
            throw new IllegalArgumentException("В коробку нельзя положить null.");
        }
        value = newValue;
    }

    // Получает объект и одновременно освобождает коробку.
    public T get() {
        T result = value;
        value = null;
        return result;
    }

    @Override
    public String toString() {
        return isEmpty() ? "Коробка пуста" : "Коробка содержит: " + value;
    }
}
