public class countaccuranceinarr {
    
    public static void main(String[] args){
        int arr[]={3,5,7,3,2,3,4,5,3};
        int target=3;
        int count=0;        
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                count++;
            }
        } 
        System.out.println("Count of " + target + " is: " + count);

    }
}
