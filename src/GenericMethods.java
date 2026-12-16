import java.util.*;
import java.util.function.*;

public class GenericMethods {
    private final String title;

    public GenericMethods() {
        this.title = "Обобщённые методы";
    }

    // 3.1 Функция: преобразует каждый элемент списка.
    public <T, P> List<P> apply(List<T> source, Function<T, P> action) {
        List<P> result = new ArrayList<>();
        for (T item : source) result.add(action.apply(item));
        return result;
    }

    // 3.2 Фильтр: оставляет элементы, прошедшие условие.
    public <T> List<T> filter(List<T> source, Predicate<T> condition) {
        List<T> result = new ArrayList<>();
        for (T item : source) if (condition.test(item)) result.add(item);
        return result;
    }

    // 3.3 Сокращение: identity задаёт результат для пустого списка.
    // Начальное значение и результат операции должны быть не null.
    public <T> T reduce(List<T> source, T identity, BinaryOperator<T> operation) {
        Objects.requireNonNull(source, "Исходный список не должен быть null.");
        Objects.requireNonNull(identity, "Начальное значение не должно быть null.");
        Objects.requireNonNull(operation, "Операция сокращения не должна быть null.");

        T result = identity;
        for (T item : source) {
            result = Objects.requireNonNull(
                operation.apply(result, item),
                "Операция сокращения не должна возвращать null."
            );
        }
        return result;
    }

    // 3.4 Коллекционирование: P может быть коллекцией, картой или другой структурой.
    public <T, P> P collect(List<T> source, Supplier<P> creator,
                            BiConsumer<P, T> transfer) {
        P result = creator.get();
        for (T item : source) transfer.accept(result, item);
        return result;
    }

    @Override
    public String toString() {
        return "GenericMethods{" + title + "}";
    }
}
