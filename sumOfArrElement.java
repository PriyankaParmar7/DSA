public class sumOfArrElement {
    public static void main(String[] args) {
        int[] arr = {12,8,9,0,7,5,4,-6};
        System.out.println("Sum of Array Elements: " + sumOfArray(arr));
    }
    public static int sumOfArray(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }
}