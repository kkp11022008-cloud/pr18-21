package pr21;

public class n2 {
    static class GenericArray<T> {
        private T[] elements;
        public GenericArray(T[] elements) {
            if (elements == null) {
                throw new IllegalArgumentException("Массив не должен быть null");
            }
            this.elements = elements;
        }
        public void printArray() {
            for (int i = 0; i < elements.length; i++) {
                System.out.println(elements[i]);
            }
        }
    }
    public static void main(String[] args) {
        Integer[] intNumbers = {10, 20, 30};
        Long[] longNumbers = {100L, 200L, 300L};
        String[] words = {"один", "два", "три"};
        GenericArray<Integer> integerArray = new GenericArray<>(intNumbers);
        GenericArray<Long> longArray = new GenericArray<>(longNumbers);
        GenericArray<String> stringArray = new GenericArray<>(words);
        System.out.println("Массив Integer:");
        integerArray.printArray();
        System.out.println("Массив Long:");
        longArray.printArray();
        System.out.println("Массив String:");
        stringArray.printArray();
    }
}