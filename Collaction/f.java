import java.util.LinkedList;

class f {
    public static void main(String[] args) {

        LinkedList<Integer> list = new LinkedList<>();

        int i = 10;

        while (i <= 100) {
            list.add(i);
            i++;
        }

        int index = 0;
        int evenCount = 0;
        int oddCount = 0;
        int evenSum = 0;
        int oddSum = 0;

        while (index < list.size()) {

            int number = list.get(index);

            if (number % 2 == 0) {

                evenCount++;
                evenSum += number;

            } else {

                oddCount++;
                oddSum += number;
            }

            index++;
        }

        System.out.println("Total Even Numbers = " + evenCount);
        System.out.println("Total Odd Numbers = " + oddCount);
        System.out.println("Even Numbers Sum = " + evenSum);
        System.out.println("Odd Numbers Sum = " + oddSum);
    }
}