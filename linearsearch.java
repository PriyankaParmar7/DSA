public class linearsearch {
    public static int linearsearch(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
             return i;

            } }
            
                return -1;
            
        }
    public static void main(String[] args){
        int[] arr={3,5,7,6,3,4};
        int target=7;
        int index=linearsearch(arr, target);
        System.out.println("index of " + target + " is " + index);

    }       
    
}
