package package_week3;

public class TwoDarray {
    public static void  main(String[] args){
        int[] arr = {1,2,3,4,5,6,7};
        System.out.println("Even: ");
        for (int i= 0; i < arr.length; i++){
            if(arr[i]%2 == 0){
                System.out.println(arr[i]);
            }
        }
    }
}
