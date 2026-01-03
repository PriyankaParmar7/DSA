public class thirdmaxinarr {
    public static void main(String[] args){
        int[] arr={-3,-5,-7,-2,-8,-2,4};
        int max=Integer.MIN_VALUE;
        int secondmax=Integer.MIN_VALUE;
        int thirdmax=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                thirdmax=secondmax;
                secondmax=max;
                max=arr[i];
            }
            else if(arr[i]>secondmax && arr[i]!=max){
                thirdmax=secondmax;
                secondmax=arr[i];
            }
            else if(arr[i]>thirdmax && arr[i]!=secondmax && arr[i]!=max){
                thirdmax=arr[i];
            }
        }
        System.out.println("Maximum is: " + max);
        System.out.println("Second Maximum is: " + secondmax);
        System.out.println("Third Maximum is: " + thirdmax);
    }
}