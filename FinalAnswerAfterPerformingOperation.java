public class FinalAnswerAfterPerformingOperation {
    public static void main(String[] args){
        String[] operations = {"x++","++x","--x"};
        int count =0;
        for(int i=0; i< operations.length; i++){
            if(String.valueOf(operations[i]).equals("++x") || String.valueOf(operations[i]).equals("x++")){
                count++;
        } else{
                count--;
            }
        }System.out.println(count);
    }
}
