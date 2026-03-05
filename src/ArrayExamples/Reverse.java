package ArrayExamples;
//Reversing of Array using Two point Approach
public class Reverse {
    static void main() {
        int []arr={1,2,3,4,5};
        int start = 0;
        int end=arr.length-1;

        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];//{5,2,3,4_}
            arr[end]=temp;

            start++;
            end--;
        }
        for(int i=0;i< arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}
