public class LarSma{
    public static void main(String[] args){
        int[] arr = {10,5,25,8,15};
        int arr1 = arr[0];
        int arr2 = arr[0];
        for(int i = 1;i<arr.length;i++){
            if(arr[i]>arr1){
                arr1 = arr[i];
                break;
            }
            else if(arr[i]<arr1){
                arr2 = arr[i];
            }
        }
        System.out.println("Largest = "+arr1);
        System.out.println("Smallest = "+arr2);
    }
}
