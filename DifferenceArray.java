package arrays;
/*Maximum Difference between Two Elements such that Larger
 Element Appears after the Smaller Element*/
public class DifferenceArray {
    public static void main(String[] args) {
        int arr[] = {4, 3, 3, 2, 1};

        int mini =  arr[0];
        int ans = -1;
        for(int i = 1; i < arr.length; i++){
            if(arr[i] <= mini) {
                mini = arr[i];
            }
            else {
                ans  = Math.max(ans, arr[i]- mini);
            }
        }

        System.out.println(ans);
       /* int arr[] = {4, 3, 3, 2, 1};
        int max = -1;
        for(int i=0;i<arr.length;i++){
            for(int j = arr.length-1;j>i;j--){
                if(arr[j] > arr[i]) {
                    int temp = arr[j] - arr[i];
                    max = Math.max(max, temp);
                }
            }
        }
        System.out.println(max);*/
    }
}
