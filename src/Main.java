import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        sumArray();
        sumFirstAndLastElements();
        clearArray();
        fillArray();
        fillArrayAsc();
        trickyFillArrayDesc();
        fillArrayAscStep();
        fillArrayAscStart5Step();
        sumTwoArrays();
        manualPrintArray();

        System.out.println(sumArr(new int[]{1, 2, 5, 7, 3, 4}));
    }

    // Это более правильное решение задачи написания метода по суммированию массива
    // Это метод, который на вход принял, на выходе выдал какой-то результат
    public static int sumArr(int[] array) {
        int result = 0;
        for (int i = 0; i < array.length; i++) {
            result += array[i];
        }
        return result;
    }

    public static void manualPrintArray() {
        int[] arr = {1, 4, 5, 3, 2, 3, 7, 5, 2};
        System.out.print("[ ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.print("]");
        System.out.println(); // перевод строки либо выше написать перенос каретки ("]\n")
    }


    public static void sumTwoArrays() {
        int[] arr1 = {1, 4, 7, 2, 8};
        int[] arr2 = {1, 2, 2, 2, 4};
        int[] res = new int[arr1.length]; // создали новый массив, который заполнен стандартно нулями
        for (int i = 0; i < res.length; i++) {
            res[i] = arr1[i] + arr2[i];
        }
        System.out.println(Arrays.toString(res));
    }

    public static void fillArrayAscStart5Step() {
        // 5 7 9 11 13 15 ...
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = 5 + i * 2;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void fillArrayAscStep() {
        // c шагом 4
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i * 4;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void trickyFillArrayDesc() {
        // 987654321 ...
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arr.length - 1 - i;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void fillArrayAsc() {
        // 123456789 ...
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void fillArray() {
        int[] arr = new int[10];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = 5;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void clearArray() {
        int[] arr = {3, 4, 8, 2, 1};
        System.out.println(Arrays.toString(arr));
        for (int i = 0; i < arr.length; i++) {
            arr[i] = 0;
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void sumFirstAndLastElements() {
        int[] arr = {1, 6, 7, 2};
        int result = arr[0] + arr[arr.length - 1];
        System.out.println(result);
    }

    public static void sumArray() {
        int[] arr = {1, 6, 7, 2, 9, 3, 1};
        int result = 0;
        for (int i = 0; i < arr.length; i++) {
            result += arr[i];
        }
        System.out.println(result);
    }

}