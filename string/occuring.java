import java.util.Arrays;

class Test{
    public static char MaxOccuringCharactor(String str) {
        int n =str.length();
        int MaxFrequency=1;
        char result=str.charAt(0);
        char[] arr=str.toCharArray();
        Arrays.sort (arr);
        int i=0, j=0;
        while (j<n) {
            if (arr[i] == arr[j]){
                j++;

            }
            else{
                int freq=j-i;
                if(freq >MaxFrequency){
                    MaxFrequency=freq;
                    result=arr[i];
                } 
                 i=j;
            }
        }
        int freq = j-i;
        if (freq >MaxFrequency){
            MaxFrequency=freq;
            result=arr[i];


        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(MaxOccuringCharactor("banana"));
    }
}