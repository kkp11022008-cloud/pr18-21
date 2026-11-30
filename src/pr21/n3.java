package pr21;

public class n3 {
    public static <T> T getElement(T[] array, int index) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не должен быть null");
        }
        if (index < 0 || index >= array.length) {
            throw new IndexOutOfBoundsException("Неверно выбран индекс");
        }
        return array[index];
    }
    public static void main(String[] args) {
        String[] words = {"первый", "второй", "третий"};
        Integer[] numbers = {100, 200, 300};
        System.out.println("Элемент массива строк: " + getElement(words, 1));
        System.out.println("Элемент массива чисел: " + getElement(numbers, 2));
    }
}