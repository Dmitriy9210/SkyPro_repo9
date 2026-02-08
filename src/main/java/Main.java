import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        System.out.println("Exersice 1");
        int[] inputArray1 = {500, 300, 9999, 100000, 351};
        float[] outputArray1 = new float[4];
        int sum = 0;
        int max = -1;
        int min = -1;
        for (int input : inputArray1) {
            sum = input + sum;
            if (max < input) {
                max = input;
            } else if (min > input || min < 0) {
                min = input;
            }
        }
        outputArray1[0] = sum;
        outputArray1[1] = max;
        outputArray1[2] = min;
        outputArray1[3] = (float) sum / inputArray1.length;
        System.out.println(Arrays.toString(inputArray1));
        System.out.println(Arrays.toString(outputArray1));
        System.out.println("______________________________");

        System.out.println("Exersice 2");
        int[] inputArray2 = {5000, 3600, 999, 9300, 3511};
        float[] outputArray2 = new float[inputArray2.length];
        int i = 0;
        for (int input : inputArray2) {
            outputArray2[i] = (float) (input - input * 0.13);
            i++;
        }
        System.out.println(Arrays.toString(inputArray2));
        System.out.println(Arrays.toString(outputArray2));
        System.out.println("______________________________");

        System.out.println("Exersice 3");
        int[] inputArray3 = {5500, 3600, 9339, 9300, 101};
        boolean[] outputArray3 = new boolean[inputArray2.length];
        i = 0;
        for (int input : inputArray3) {
            boolean bonus = input > 5000;
            outputArray3[i] = bonus;
            i++;
        }
        System.out.println(Arrays.toString(inputArray3));
        System.out.println(Arrays.toString(outputArray3));
        System.out.println("______________________________");

        System.out.println("Exersice 4");
        int[] inputArray4 = {5500, 3600, -9339, 9300, 101};
        boolean[] outputArray4 = new boolean[1];
        for (int input : inputArray4) {
            if (input > 0) {
                outputArray4[0] = true;
            } else {
                outputArray4[0] = false;
                break;
            }
        }
        System.out.println(Arrays.toString(inputArray4));
        System.out.println(Arrays.toString(outputArray4));
        System.out.println("______________________________");

        System.out.println("Exersice 5");
        int[] inputArray5 = {5500, 3600, -9339, 9300, -101};
        int[] outputArray5 = new int[1];
        i = 0;
        for (int input : inputArray5) {
            if (input > 0) {
                i++;
            }
        }
        outputArray5[0] = i;
        System.out.println(Arrays.toString(inputArray5));
        System.out.println(Arrays.toString(outputArray5));
        System.out.println("______________________________");
    }
}
