public class checkifsorted {
    public static boolean checkifsorted(int[] arr){
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>arr[i+1]){
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args){
        int arr[]={2,4,6,8,9,10};
        boolean result=checkifsorted(arr);
        System.out.println("Is the array sorted? " + result);
    }
    
}
