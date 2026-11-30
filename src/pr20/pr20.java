package pr20;
import java.io.Serializable;

class Animal {
    private String name;
    public Animal(String name) {
        this.name = name;
    }
    @Override
    public String toString() {
        return name;
    }
}
class Dog extends Animal implements Serializable {
    public Dog(String name) {
        super(name);
    }
}
class GenericTriple<T extends Comparable<T>, V extends Animal & Serializable, K> {
    private T first;
    private V second;
    private K third;
    public GenericTriple(T first, V second, K third) {
        this.first = first;
        this.second = second;
        this.third = third;
    }
    public T getFirst() {
        return first;
    }
    public V getSecond() {
        return second;
    }
    public K getThird() {
        return third;
    }
    public void printClassNames() {
        System.out.println("Класс первой переменной: " + first.getClass().getSimpleName());
        System.out.println("Класс второй переменной: " + second.getClass().getSimpleName());
        System.out.println("Класс третьей переменной: " + third.getClass().getSimpleName());
    }
}
public class pr20 {
    public static void main(String[] args) {
        GenericTriple<Integer, Dog, Double> triple =
                new GenericTriple<>(10, new Dog("Рекс"), 3.14);
        triple.printClassNames();
        System.out.println("Первое значение: " + triple.getFirst());
        System.out.println("Второе значение: " + triple.getSecond());
        System.out.println("Третье значение: " + triple.getThird());
    }
}