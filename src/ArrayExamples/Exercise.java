package ArrayExamples;

public class Exercise {
    static void main() {
        int[]arr={2,4,6,8,10};
        int [] prefix =new int[arr.length];

        //first element remains same
        prefix[0]=arr[0];

        //Build prefixArray
      for(int i=1;i<arr.length;i++){
          prefix[i]=prefix[i-1]+arr[i];
      }

      //print result
        for(int i=0;i<arr.length;i++){
            System.out.print(prefix[i] +" ");
        }
        //-----------------------prefix Sum over------------//
         int L=1;
         int R=3;

         int sum;
         sum=prefix[R]-prefix[L-1];
        System.out.println("Sum of range between 1 to 3:" +sum);
    }
}
