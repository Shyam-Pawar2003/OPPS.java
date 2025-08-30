package Array;

public class Max {
    public static void Maxsubarray(int [] number){
        int currsum = 0;
        int maxsum = Integer.MIN_VALUE;
        for (int i = 0; i < number.length; i++){
            int start;
            start= i;
            for (int j = i; j < number.length; j++){
                int end;
                end= j;
                currsum = 0;
                for (int k =start; k<= end; k++){
                    currsum += number[k];
                }
                System.out.print(currsum +" ,");
                if (maxsum < currsum){
                    maxsum = currsum;
                }
            }
            System.out.println();
        }
        System.out.println("max sum="+ maxsum);


    }

    public static void main(String[] args) {
        int [] number = {1,2,3,4,5,6};
        Maxsubarray(number);
    }
}
