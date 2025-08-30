package Array;

public class LinearSearch {
    public static int linearSearch(int[] no,int key){
        for(int i =0; i< no.length; i++){
            if(no[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] no = {2,4,6,8,10,12,14,16};
        int key = 3;
        int index = linearSearch(no,key);
        if (index == -1){
            System.out.println("Not Found");
        }else {
            System.out.println("key is at index"+ index);
        }
    }
}
