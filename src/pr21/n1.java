package pr21;
import java.util.ArrayList;

public class n1 {
    public static <T> ArrayList<T> convertToList(T[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не должен быть null");
        }
        ArrayList<T> list = new ArrayList<>();
        for (int i = 0; i < array.length; i++) {
            list.add(array[i]);
        }
        return list;
    }
    public static void main(String[] args) {
        String[] words = {"one", "two", "three"};
        Integer[] numbers = {10, 20, 30};
        ArrayList<String> wordList = convertToList(words);
        ArrayList<Integer> numberList = convertToList(numbers);
        System.out.println("Список строк: " + wordList);
        System.out.println("Список целых чисел: " + numberList);
    }
}