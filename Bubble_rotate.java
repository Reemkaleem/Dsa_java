public class Bubble_rotate {
    public static void bubble_rotate(int [] arr, int order){
        if(arr == null || order < 0){
            throw new IllegalArgumentException("Illegal argument");
        }
        for(int i=0;i<order;i++){
            for(int j=arr.length-1;j>0;j--){
                int temp =arr[j];
                arr[j] = arr[j-1];
                arr[j-1]= temp;
            }
        }
    }
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        int order =2;
        bubble_rotate(arr,order);
        for(int num :arr){
            System.out.print(num +" ");
        }
    }
}