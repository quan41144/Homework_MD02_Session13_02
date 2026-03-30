package hwss1302;

public interface Manage<T> {
    void add(T t);
    void update(int index, T t);
    void delete(int index);
    void display();
}
